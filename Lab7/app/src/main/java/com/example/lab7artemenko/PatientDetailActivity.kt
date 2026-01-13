package com.example.lab7artemenko

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class PatientDetailActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private lateinit var textViewFirstName: TextView
    private lateinit var textViewLastName: TextView
    private lateinit var textViewEmail: TextView
    private lateinit var textViewDiagnosis: TextView
    private lateinit var textViewAppointmentDate: TextView
    private lateinit var textViewTestResults: TextView
    private lateinit var buttonEdit: Button
    private lateinit var buttonDelete: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_patient_detail)

        dbHelper = DatabaseHelper(this)
        textViewFirstName = findViewById(R.id.textViewFirstName)
        textViewLastName = findViewById(R.id.textViewLastName)
        textViewEmail = findViewById(R.id.textViewEmail)
        textViewDiagnosis = findViewById(R.id.textViewDiagnosis)
        textViewAppointmentDate = findViewById(R.id.textViewAppointmentDate)
        textViewTestResults = findViewById(R.id.textViewTestResults)
        buttonEdit = findViewById(R.id.buttonEdit)
        buttonDelete = findViewById(R.id.buttonDelete)

        val patientId = intent.getLongExtra("patientId", -1)
        if (patientId != -1L) {
            val patient = dbHelper.getPatientById(patientId)
            patient?.let {
                textViewFirstName.text = it.firstName
                textViewLastName.text = it.lastName
                textViewEmail.text = it.email
                textViewDiagnosis.text = it.diagnosis
                textViewAppointmentDate.text = it.appointmentDate
                textViewTestResults.text = it.testResults
            }

            buttonEdit.setOnClickListener {
                val intent = Intent(this, AddEditPatientActivity::class.java)
                intent.putExtra("patientId", patientId)
                startActivity(intent)
            }

            buttonDelete.setOnClickListener {
                dbHelper.deletePatient(patientId)
                Toast.makeText(this, "Patient deleted", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}
