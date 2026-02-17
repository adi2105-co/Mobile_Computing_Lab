package com.example.emicalc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.pow

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EMICalculatorScreen()
        }
    }
}

@Composable
fun EMICalculatorScreen() {
    var principal by remember { mutableStateOf("") }
    var rate by remember { mutableStateOf("") }
    var years by remember { mutableStateOf("") }
    var emiResult by remember { mutableStateOf("0.00") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = "Loan EMI Calculator", fontSize = 24.sp, style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = principal,
            onValueChange = { principal = it },
            label = { Text("Loan Amount (P)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = rate,
            onValueChange = { rate = it },
            label = { Text("Annual Interest Rate (%)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = years,
            onValueChange = { years = it },
            label = { Text("Tenure (Years)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                val p = principal.toDoubleOrNull() ?: 0.0
                val annualRate = rate.toDoubleOrNull() ?: 0.0
                val nYears = years.toDoubleOrNull() ?: 0.0

                if (p > 0 && annualRate > 0 && nYears > 0) {
                    val r = annualRate / (12 * 100)
                    val n = nYears * 12
                    val emi = (p * r * (1 + r).pow(n)) / ((1 + r).pow(n) - 1)
                    emiResult = String.format("%.2f", emi)
                }
            },
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            Text("Calculate EMI")
        }

        Card(
            modifier = Modifier.fillMaxWidth().padding(top = 20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Monthly Installment")
                Text("₹$emiResult", fontSize = 32.sp, style = MaterialTheme.typography.headlineLarge)
            }
        }
    }
}