package com.example.cellularresuegame

import android.os.Bundle
import androidx.activity.ComponentActivity // This fixes the crash!
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.*
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    background = Color.Black,
                    surface = Color.Black,
                    onBackground = Color.White,
                    primary = Color(0xFF00E5FF)
                )
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CellularGameScreen()
                }
            }
        }
    }
}

@Composable
fun CellularGameScreen() {
    // --- GAME STATE ---
    var currentI by remember { mutableIntStateOf(Random.nextInt(1, 3)) }
    var currentJ by remember { mutableIntStateOf(Random.nextInt(1, 3)) }
    var inputN by remember { mutableStateOf("") }
    var feedbackText by remember { mutableStateOf("") }
    var feedbackColor by remember { mutableStateOf(Color.White) }
    var isRevealed by remember { mutableStateOf(false) }

    val correctN = (currentI * currentI) + (currentI * currentJ) + (currentJ * currentJ)

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(20.dp))
        Text("EXP 2: CELLULAR REUSE", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFF00E5FF))
        Spacer(modifier = Modifier.height(30.dp))

        // Question
        Text("i = $currentI , j = $currentJ", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color.White)
        Text("Calculate Cluster Size N", fontSize = 16.sp, color = Color.LightGray)

        Spacer(modifier = Modifier.height(20.dp))

        // Input
        OutlinedTextField(
            value = inputN,
            onValueChange = { inputN = it },
            label = { Text("Enter N") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = Color(0xFF00E5FF),
                unfocusedBorderColor = Color.Gray
            )
        )

        // Button
        Button(
            onClick = {
                val userAns = inputN.toIntOrNull()
                if (userAns == correctN) {
                    feedbackText = "CORRECT! N = $correctN"
                    feedbackColor = Color.Green
                    isRevealed = true
                } else {
                    feedbackText = "WRONG! Formula: i² + ij + j²"
                    feedbackColor = Color.Red
                    isRevealed = false
                }
            },
            modifier = Modifier.padding(top = 20.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF333333))
        ) {
            Text("CHECK ANSWER", color = Color.White)
        }

        // Next Level
        if (isRevealed) {
            Button(
                onClick = {
                    currentI = Random.nextInt(1, 3)
                    currentJ = Random.nextInt(1, 3)
                    inputN = ""
                    feedbackText = ""
                    isRevealed = false
                },
                modifier = Modifier.padding(top = 10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00E5FF))
            ) {
                Text("NEXT LEVEL", color = Color.Black)
            }
        }

        Text(feedbackText, fontSize = 20.sp, color = feedbackColor, modifier = Modifier.padding(top = 20.dp))

        // Grid Drawing
        Box(modifier = Modifier.size(300.dp).padding(top = 20.dp), contentAlignment = Alignment.Center) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val cx = size.width / 2
                val cy = size.height / 2
                val hexSize = 30f

                for (q in -4..4) {
                    for (r in -4..4) {
                        if (abs(q) + abs(r) + abs(q + r) <= 6) {
                            val x = cx + (hexSize * sqrt(3f) * (q + r / 2f))
                            val y = cy + (hexSize * 3f / 2f * r)

                            var color = Color.Transparent
                            var stroke = Color.DarkGray

                            if (q == 0 && r == 0) { color = Color.Red; stroke = Color.Red }

                            if (isRevealed) {
                                val dist = abs(q) + abs(r) + abs(q+r)
                                // Simplified visual logic for feedback
                                if ((correctN < 10 && dist == 2) || (correctN >= 10 && dist == 3)) {
                                    color = Color.Blue
                                }
                            }
                            drawHex(this, x, y, hexSize, color, stroke)
                        }
                    }
                }
            }
        }
    }
}

fun drawHex(scope: androidx.compose.ui.graphics.drawscope.DrawScope, x: Float, y: Float, size: Float, color: Color, stroke: Color) {
    val path = Path()
    for (i in 0..5) {
        val angle = (60 * i - 30) * (PI / 180)
        val px = x + size * cos(angle).toFloat()
        val py = y + size * sin(angle).toFloat()
        if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
    }
    path.close()
    scope.drawPath(path, color)
    scope.drawPath(path, stroke, style = Stroke(3f))
}