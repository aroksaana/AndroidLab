package com.example.lab7artemenko

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddEditPatientActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private lateinit var editTextFirstName: EditText
    private lateinit var editTextLastName: EditText
    private lateinit var editTextEmail: EditText
    private lateinit var editTextDiagnosis: EditText
    private lateinit var editTextAppointmentDate: EditText
    private lateinit var editTextTestResults: EditText
    private lateinit var buttonSave: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit_patient)

        dbHelper = DatabaseHelper(this)
        editTextFirstName = findViewById(R.id.editTextFirstName)
        editTextLastName = findViewById(R.id.editTextLastName)
        editTextEmail = findViewById(R.id.editTextEmail)
        editTextDiagnosis = findViewById(R.id.editTextDiagnosis)
        editTextAppointmentDate = findViewById(R.id.editTextAppointmentDate)
        editTextTestResults = findViewById(R.id.editTextTestResults)
        buttonSave = findViewById(R.id.buttonSave)

        val patientId = intent.getLongExtra("patientId", -1)
        if (patientId != -1L) {
            val patient = dbHelper.getPatientById(patientId)
            patient?.let {
                editTextFirstName.setText(it.firstName)
                editTextLastName.setText(it.lastName)
                editTextEmail.setText(it.email)
                editTextDiagnosis.setText(it.diagnosis)
                editTextAppointmentDate.setText(it.appointmentDate)
                editTextTestResults.setText(it.testResults)
            }
        }

        buttonSave.setOnClickListener {
            val firstName = editTextFirstName.text.toString()
            val lastName = editTextLastName.text.toString()
            val email = editTextEmail.text.toString()
            val diagnosis = editTextDiagnosis.text.toString()
            val appointmentDate = editTextAppointmentDate.text.toString()
            val testResults = editTextTestResults.text.toString()

            if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty() || diagnosis.isEmpty() || appointmentDate.isEmpty() || testResults.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            } else {
                val patient = Patient(
                    id = patientId,
                    firstName = firstName,
                    lastName = lastName,
                    email = email,
                    diagnosis = diagnosis,
                    appointmentDate = appointmentDate,
                    testResults = testResults
                )

                if (patientId == -1L) {
                    dbHelper.addPatient(patient)
                    Toast.makeText(this, "Patient added", Toast.LENGTH_SHORT).show()
                } else {
                    dbHelper.updatePatient(patient)
                    Toast.makeText(this, "Patient updated", Toast.LENGTH_SHORT).show()
                }
                finish()
            }
        }
    }
}
