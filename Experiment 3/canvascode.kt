package com.example.canvas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Dark Theme wrapper for that "Pro" look
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = Color(0xFF6200EE),
                    secondary = Color(0xFF03DAC5)
                )
            ) {
                DrawingAppPro()
            }
        }
    }
}

// --- DATA CLASSES ---
enum class DrawTool { PEN, HIGHLIGHTER, ERASER }

data class DrawnPath(
    val path: Path,
    val color: Color,
    val width: Float,
    val alpha: Float,
    val isEraser: Boolean = false
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DrawingAppPro() {
    // --- STATE ---
    val paths = remember { mutableStateListOf<DrawnPath>() }
    var currentTool by remember { mutableStateOf(DrawTool.PEN) }
    var currentColor by remember { mutableStateOf(Color.Black) }
    var currentStrokeWidth by remember { mutableFloatStateOf(10f) }

    // Temporary path for the line currently being drawn
    var currentPath by remember { mutableStateOf(Path()) }
    var currentPathAction by remember { mutableStateOf<DrawnPath?>(null) }

    // Toolbar visibility
    var showColorPicker by remember { mutableStateOf(false) }
    var showSizeSlider by remember { mutableStateOf(false) }

    // Colors Palette (Modern "Pro" Colors)
    val palette = listOf(
        Color.Black, Color(0xFFE91E63), Color(0xFF673AB7), Color(0xFF2196F3),
        Color(0xFF009688), Color(0xFF8BC34A), Color(0xFFFFC107), Color(0xFFFF5722)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Canvas Pro", fontWeight = androidx.compose.ui.text.font.FontWeight.Bold) },
                actions = {
                    // Undo Button
                    IconButton(onClick = { if (paths.isNotEmpty()) paths.removeLast() }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Undo")
                    }
                    // Clear Button
                    IconButton(onClick = { paths.clear() }) {
                        Icon(Icons.Default.Delete, contentDescription = "Clear", tint = Color.Red)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFF5F5F5)
                )
            )
        },
        bottomBar = {
            // --- BOTTOM TOOLBAR ---
            Column(modifier = Modifier.background(Color(0xFFF5F5F5)).shadow(8.dp)) {

                // 1. Dynamic Controls (Color/Size) - Only show when active
                if (showColorPicker && currentTool != DrawTool.ERASER) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp)
                            .horizontalScroll(androidx.compose.foundation.rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        palette.forEach { color ->
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(color)
                                    .border(
                                        width = if (currentColor == color) 3.dp else 0.dp,
                                        color = Color.Gray,
                                        shape = CircleShape
                                    )
                                    .clickable { currentColor = color }
                            )
                        }
                    }
                }

                if (showSizeSlider) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Size", fontSize = 12.sp, color = Color.Gray)
                        Slider(
                            value = currentStrokeWidth,
                            onValueChange = { currentStrokeWidth = it },
                            valueRange = 5f..60f,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                Divider()

                // 2. Main Tools Row
                NavigationBar(containerColor = Color.White) {
                    // Pen Tool
                    NavigationBarItem(
                        selected = currentTool == DrawTool.PEN,
                        onClick = {
                            currentTool = DrawTool.PEN
                            showColorPicker = true
                            showSizeSlider = true
                        },
                        icon = { Icon(Icons.Default.Edit, contentDescription = "Pen") },
                        label = { Text("Pen") }
                    )

                    // Highlighter Tool
                    NavigationBarItem(
                        selected = currentTool == DrawTool.HIGHLIGHTER,
                        onClick = {
                            currentTool = DrawTool.HIGHLIGHTER
                            showColorPicker = true
                            showSizeSlider = true
                        },
                        icon = { Icon(Icons.Default.Create, contentDescription = "Marker") },
                        label = { Text("Marker") }
                    )

                    // Eraser Tool
                    NavigationBarItem(
                        selected = currentTool == DrawTool.ERASER,
                        onClick = {
                            currentTool = DrawTool.ERASER
                            showColorPicker = false
                            showSizeSlider = true
                        },
                        icon = {
                            // Custom Circle Icon for Eraser
                            Box(modifier = Modifier.size(24.dp).border(2.dp, Color.Gray, CircleShape))
                        },
                        label = { Text("Eraser") }
                    )
                }
            }
        }
    ) { innerPadding ->

        // --- DRAWING CANVAS ---
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color.White)
        ) {
            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .pointerInput(Unit) {
                        detectDragGestures(
                            onDragStart = { offset ->
                                currentPath = Path().apply { moveTo(offset.x, offset.y) }
                                // Determine style based on tool
                                val alpha = if (currentTool == DrawTool.HIGHLIGHTER) 0.4f else 1.0f
                                val color = if (currentTool == DrawTool.ERASER) Color.White else currentColor
                                val isEraser = currentTool == DrawTool.ERASER

                                currentPathAction = DrawnPath(currentPath, color, currentStrokeWidth, alpha, isEraser)
                            },
                            onDrag = { change, _ ->
                                currentPath.lineTo(change.position.x, change.position.y)
                            },
                            onDragEnd = {
                                currentPathAction?.let { paths.add(it) }
                                currentPathAction = null
                            }
                        )
                    }
            ) {
                // 1. Draw Saved Paths
                paths.forEach { pathData ->
                    drawPath(
                        path = pathData.path,
                        color = pathData.color,
                        alpha = pathData.alpha,
                        style = Stroke(
                            width = pathData.width,
                            cap = StrokeCap.Round,
                            join = StrokeJoin.Round
                        )
                    )
                }

                // 2. Draw Current Path (Active Drag)
                currentPathAction?.let { pathData ->
                    drawPath(
                        path = pathData.path,
                        color = pathData.color,
                        alpha = pathData.alpha,
                        style = Stroke(
                            width = pathData.width,
                            cap = StrokeCap.Round,
                            join = StrokeJoin.Round
                        )
                    )
                }
            }
        }
    }
}