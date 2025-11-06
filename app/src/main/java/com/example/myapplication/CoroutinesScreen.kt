package com.example.myapplication

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun CoroutinesScreen() {
    var result1 by remember { mutableStateOf("Idle") }
    var loading1 by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Coroutines View")
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            loading1 = true
            result1 = "Loading..."
            scope.launch {
                val jobResult = withContext(Dispatchers.IO) {
                    delay(2000)
                    "Coroutine 1 Result"
                }
                result1 = jobResult
                loading1 = false
            }
        }) {
            Text(text = "Run Coroutine 1")
        }
        if (loading1) {
            CircularProgressIndicator()
        }
        Text(text = result1)
        Spacer(modifier = Modifier.height(16.dp))

        var result2 by remember { mutableStateOf("Idle") }
        var loading2 by remember { mutableStateOf(false) }
        Button(onClick = {
            loading2 = true
            result2 = "Loading..."
            scope.launch {
                val jobResult = withContext(Dispatchers.IO) {
                    delay(3000)
                    "Coroutine 2 Result"
                }
                result2 = jobResult
                loading2 = false
            }
        }) {
            Text(text = "Run Coroutine 2")
        }
        if (loading2) {
            CircularProgressIndicator()
        }
        Text(text = result2)
        Spacer(modifier = Modifier.height(16.dp))

        var result3 by remember { mutableStateOf("Idle") }
        var loading3 by remember { mutableStateOf(false) }
        Button(onClick = {
            loading3 = true
            result3 = "Loading..."
            scope.launch {
                val jobResult = withContext(Dispatchers.IO) {
                    delay(1500)
                    "Coroutine 3 Result"
                }
                result3 = jobResult
                loading3 = false
            }
        }) {
            Text(text = "Run Coroutine 3")
        }
        if (loading3) {
            CircularProgressIndicator()
        }
        Text(text = result3)
    }
}