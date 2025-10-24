package com.example.myapplication4a

import android.os.Bundle
import android.widget.Button
import android.widget.Space
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.modifier.modifierLocalOf
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import com.example.myapplication4a.ui.theme.MyApplication4aTheme
import com.example.myapplication4a.viewModel.CounterViewModel
import kotlinx.coroutines.supervisorScope

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val counterViewModel: CounterViewModel by viewModels()
        enableEdgeToEdge()
        setContent {
            MyApplication4aTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Content(innerPadding, counterViewModel)
                }
            }
        }
    }
}

@Composable
fun Content(paddingValues: PaddingValues, counterViewModel: CounterViewModel){
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize()
            .wrapContentSize(Alignment.Center)
    ){
        Text("Counter ${counterViewModel.counter.value}")
        Spacer(modifier = Modifier .height(15.dp))
        Button(
            onClick = {
                counterViewModel.increment()
            }
        ) {
            Text("Increment")
        }

        Button(
            onClick = {
                counterViewModel.decrement()
            }
        ) {
            Text("Decrement")
            }
        }
}
