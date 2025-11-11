package com.Cesartova

import android.app.Application
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.Cesartova.data.AppDatabase
import com.Cesartova.data.Person
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val personDao = AppDatabase.getDatabase(application).personDao()

    init {
        viewModelScope.launch {
            personDao.getLastPerson().collectLatest { person: Person? ->
                person?.let {
                    Log.d("RoomTest", "Datos recuperados: ${it.name}, ${it.lastName}, ${it.age}")
                    this@MainViewModel.name = it.name
                    this@MainViewModel.lastName = it.lastName
                    this@MainViewModel.age = it.age
                }
            }
        }
    }

    var name by mutableStateOf("")
        private set
    var lastName by mutableStateOf("")
        private set
    var age by mutableStateOf("")
        private set

    fun onNameChange(newName: String) {
        name = newName
    }
    fun onLastNameChange(newLastName: String) {
        lastName = newLastName
    }
    fun onAgeChange(newAge: String) {
        age = newAge
    }

    fun saveData() {
        if (name.isBlank() || lastName.isBlank() || age.isBlank()) {
            resultState = "Por favor, llena todos los campos"
            return
        }

        viewModelScope.launch(Dispatchers.IO) {
            val newPerson = Person(
                name = name,
                lastName = lastName,
                age = age
            )

            personDao.insertPerson(newPerson)
            Log.d("RoomTest", "Datos guardados: ${newPerson.name}, ${newPerson.lastName}, ${newPerson.age}")

            withContext(Dispatchers.Main) {
                name = ""
                lastName = ""
                age = ""
            }
        }
    }

    fun fetchData() {
        viewModelScope.launch {
            personDao.getLastPerson().collectLatest { person: Person? ->
                person?.let {
                    Log.d("RoomTest", "Datos obtenidos: ${it.name}, ${it.lastName}, ${it.age}")
                    this@MainViewModel.name = it.name
                    this@MainViewModel.lastName = it.lastName
                    this@MainViewModel.age = it.age
                    resultState = "Últimos datos cargados de Room"
                } ?: run {
                    Log.d("RoomTest", "No hay datos en Room")
                    resultState = "No hay datos en Room"
                }
            }
        }
    }

    var resultState by mutableStateOf(" ")
}