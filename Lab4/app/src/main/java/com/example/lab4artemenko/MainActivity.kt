package com.example.lab4artemenko

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity(), ContactAdapter.OnContactClickListener {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ContactAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val contacts = listOf(
            Contact("Oksana Artemenko", "1234567890"),
            Contact("Andriy Monatik", "0987654321"),
            Contact("Joey Jordison", "1112223333")
        )

        adapter = ContactAdapter(contacts, this)
        recyclerView.adapter = adapter
    }

    override fun onContactClick(position: Int) {
        val clickedContact = adapter.getContact(position)
        val intent = Intent(this, ContactDetailActivity::class.java).apply {
            putExtra("contactName", clickedContact.name)
            putExtra("contactPhoneNumber", clickedContact.phoneNumber)
        }
        startActivity(intent)
    }
}