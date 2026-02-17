package com.example.bluetoothshare // MAKE SURE THIS MATCHES YOUR PACKAGE

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.StrictMode
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.io.File

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // --- THE HACK ---
        // This line bypasses the complex XML "FileProvider" security
        // allowing us to share "file://" links directly for the lab.
        val builder = StrictMode.VmPolicy.Builder()
        StrictMode.setVmPolicy(builder.build())

        setContent {
            BluetoothApp()
        }
    }
}

@Composable
fun BluetoothApp() {
    // UI State
    var textToSend by remember { mutableStateOf("") }
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // --- HEADER ---
        Icon(
            imageVector = Icons.Default.Share,
            contentDescription = "Bluetooth",
            tint = Color(0xFF2196F3), // Bluetooth Blue
            modifier = Modifier.size(64.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Bluetooth File Sender",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF2196F3)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // --- INPUT FIELD ---
        OutlinedTextField(
            value = textToSend,
            onValueChange = { textToSend = it },
            label = { Text("Enter Message to Send") },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF2196F3),
                focusedLabelColor = Color(0xFF2196F3)
            )
        )

        Spacer(modifier = Modifier.height(24.dp))

        // --- SEND BUTTON ---
        Button(
            onClick = {
                if (textToSend.isNotEmpty()) {
                    try {
                        // 1. Create a temporary file
                        val fileName = "MyMessage.txt"
                        val file = File(context.externalCacheDir, fileName)

                        // 2. Write the text into the file
                        file.writeText(textToSend)

                        // 3. Create the Share Intent
                        val intent = Intent(Intent.ACTION_SEND)
                        intent.type = "text/plain"
                        // This forces the file URI to be readable
                        intent.putExtra(Intent.EXTRA_STREAM, Uri.fromFile(file))

                        // 4. Force open the chooser (Bluetooth will be an option)
                        context.startActivity(Intent.createChooser(intent, "Share via Bluetooth"))

                    } catch (e: Exception) {
                        Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(context, "Please enter some text first", Toast.LENGTH_SHORT).show()
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2196F3)),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text("SEND FILE VIA BLUETOOTH", fontSize = 16.sp)
        }
    }
}