package com.example.lab7artemenko

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private lateinit var listViewPatients: ListView
    private lateinit var buttonAddPatient: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dbHelper = DatabaseHelper(this)
        listViewPatients = findViewById(R.id.listViewPatients)
        buttonAddPatient = findViewById(R.id.buttonAddPatient)

        buttonAddPatient.setOnClickListener {
            val intent = Intent(this, AddEditPatientActivity::class.java)
            startActivity(intent)
        }

        listViewPatients.setOnItemClickListener { _, _, position, id ->
            val intent = Intent(this, PatientDetailActivity::class.java)
            intent.putExtra("patientId", id)
            startActivity(intent)
        }

        loadPatients()
    }

    override fun onResume() {
        super.onResume()
        loadPatients()
    }

    private fun loadPatients() {
        val patients = dbHelper.getAllPatients()
        val adapter = PatientAdapter(this, patients)
        listViewPatients.adapter = adapter
    }
}
