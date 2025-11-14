package com.example.studentmPractice.data.repository

import com.example.studentmPractice.data.model.Student
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class StudentRepository {
    private val _student = MutableStateFlow<List<Student>>(emptyList())
    val students: StateFlow<List<Student>> = _student.asStateFlow()

    private var nextId = 1

    init{
        //Datos de ejemplo
        addStudent(Student(0, "Juanchito", "Gonzaga García", "1", "A", 85.5))
        addStudent(Student(0, "Panchito", "Pérez Flores", "1", "A", 85.5))
        addStudent(Student(0, "Alexito", "Durán García", "4", "B", 85.5))
        addStudent(Student(0, "Fernandito", "Pérez Luna", "1", "C", 85.5))
        addStudent(Student(0, "Moicito", "Guzmán García", "1", "C", 85.5))


    }
}
