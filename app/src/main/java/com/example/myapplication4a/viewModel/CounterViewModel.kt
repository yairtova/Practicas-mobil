package com.example.myapplication4a.viewModel

import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableIntStateOf
import androidx.lifecycle.ViewModel

class CounterViewModel: ViewModel() {
    private val _counter: MutableState<Int> = mutableIntStateOf(0)
    val counter: MutableState<Int> = _counter

    fun increment(){
        _counter.value++
    }

    fun decrement(){
        if (_counter.value <= 0){
            return
        }
        _counter.value--
        }
}