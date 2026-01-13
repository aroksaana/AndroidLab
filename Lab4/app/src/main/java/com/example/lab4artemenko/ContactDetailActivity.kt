package com.example.lab4artemenko



import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ContactDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contact_detail)

        val contactName = intent.getStringExtra("contactName")
        val contactPhoneNumber = intent.getStringExtra("contactPhoneNumber")

        val nameTextView: TextView = findViewById(R.id.nameTextView)
        val phoneNumberTextView: TextView = findViewById(R.id.phoneNumberTextView)

        nameTextView.text = contactName
        phoneNumberTextView.text = contactPhoneNumber
    }
}
