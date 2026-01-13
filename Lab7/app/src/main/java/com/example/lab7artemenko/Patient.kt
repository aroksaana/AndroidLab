package com.example.lab7artemenko

data class Patient(
    var id: Long = 0,
    var firstName: String,
    var lastName: String,
    var email: String,
    var diagnosis: String,
    var appointmentDate: String,
    var testResults: String
)
