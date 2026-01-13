package com.example.lab7artemenko

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "hospital.db"
        private const val DATABASE_VERSION = 1

        private const val TABLE_PATIENTS = "patients"
        private const val COLUMN_ID = "id"
        private const val COLUMN_FIRST_NAME = "first_name"
        private const val COLUMN_LAST_NAME = "last_name"
        private const val COLUMN_EMAIL = "email"
        private const val COLUMN_DIAGNOSIS = "diagnosis"
        private const val COLUMN_APPOINTMENT_DATE = "appointment_date"
        private const val COLUMN_TEST_RESULTS = "test_results"
    }

    override fun onCreate(db: SQLiteDatabase?) {
        val createTable = ("CREATE TABLE $TABLE_PATIENTS ("
                + "$COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "$COLUMN_FIRST_NAME TEXT,"
                + "$COLUMN_LAST_NAME TEXT,"
                + "$COLUMN_EMAIL TEXT,"
                + "$COLUMN_DIAGNOSIS TEXT,"
                + "$COLUMN_APPOINTMENT_DATE TEXT,"
                + "$COLUMN_TEST_RESULTS TEXT)")
        db?.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS $TABLE_PATIENTS")
        onCreate(db)
    }

    fun addPatient(patient: Patient): Long {
        val db = this.writableDatabase
        val contentValues = ContentValues().apply {
            put(COLUMN_FIRST_NAME, patient.firstName)
            put(COLUMN_LAST_NAME, patient.lastName)
            put(COLUMN_EMAIL, patient.email)
            put(COLUMN_DIAGNOSIS, patient.diagnosis)
            put(COLUMN_APPOINTMENT_DATE, patient.appointmentDate)
            put(COLUMN_TEST_RESULTS, patient.testResults)
        }
        val success = db.insert(TABLE_PATIENTS, null, contentValues)
        db.close()
        return success
    }

    fun getAllPatients(sortOrder: String = "$COLUMN_FIRST_NAME ASC"): List<Patient> {
        val patientList = mutableListOf<Patient>()
        val selectQuery = "SELECT * FROM $TABLE_PATIENTS ORDER BY $sortOrder"
        val db = this.readableDatabase
        val cursor = db.rawQuery(selectQuery, null)
        if (cursor.moveToFirst()) {
            do {
                val patient = Patient(
                    id = cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                    firstName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_FIRST_NAME)),
                    lastName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_LAST_NAME)),
                    email = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EMAIL)),
                    diagnosis = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DIAGNOSIS)),
                    appointmentDate = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_APPOINTMENT_DATE)),
                    testResults = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TEST_RESULTS))
                )
                patientList.add(patient)
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return patientList
    }

    fun getPatientById(id: Long): Patient? {
        val db = this.readableDatabase
        val cursor = db.query(
            TABLE_PATIENTS,
            arrayOf(COLUMN_ID, COLUMN_FIRST_NAME, COLUMN_LAST_NAME, COLUMN_EMAIL, COLUMN_DIAGNOSIS, COLUMN_APPOINTMENT_DATE, COLUMN_TEST_RESULTS),
            "$COLUMN_ID = ?",
            arrayOf(id.toString()),
            null, null, null, null
        )
        cursor?.moveToFirst()
        val patient = cursor?.let {
            Patient(
                id = it.getLong(it.getColumnIndexOrThrow(COLUMN_ID)),
                firstName = it.getString(it.getColumnIndexOrThrow(COLUMN_FIRST_NAME)),
                lastName = it.getString(it.getColumnIndexOrThrow(COLUMN_LAST_NAME)),
                email = it.getString(it.getColumnIndexOrThrow(COLUMN_EMAIL)),
                diagnosis = it.getString(it.getColumnIndexOrThrow(COLUMN_DIAGNOSIS)),
                appointmentDate = it.getString(it.getColumnIndexOrThrow(COLUMN_APPOINTMENT_DATE)),
                testResults = it.getString(it.getColumnIndexOrThrow(COLUMN_TEST_RESULTS))
            )
        }
        cursor?.close()
        db.close()
        return patient
    }

    fun updatePatient(patient: Patient): Int {
        val db = this.writableDatabase
        val contentValues = ContentValues().apply {
            put(COLUMN_FIRST_NAME, patient.firstName)
            put(COLUMN_LAST_NAME, patient.lastName)
            put(COLUMN_EMAIL, patient.email)
            put(COLUMN_DIAGNOSIS, patient.diagnosis)
            put(COLUMN_APPOINTMENT_DATE, patient.appointmentDate)
            put(COLUMN_TEST_RESULTS, patient.testResults)
        }
        val success = db.update(TABLE_PATIENTS, contentValues, "$COLUMN_ID = ?", arrayOf(patient.id.toString()))
        db.close()
        return success
    }

    fun deletePatient(id: Long): Int {
        val db = this.writableDatabase
        val success = db.delete(TABLE_PATIENTS, "$COLUMN_ID = ?", arrayOf(id.toString()))
        db.close()
        return success
    }
}
