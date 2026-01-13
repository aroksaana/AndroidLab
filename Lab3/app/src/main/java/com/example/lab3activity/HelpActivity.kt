package com.example.lab3activity

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class HelpActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_help)
    }

    override fun onStart() {
        super.onStart()
        Log.d("HelpActivity", "onStart")
        Toast.makeText(this, "onStart", Toast.LENGTH_SHORT).show()

        // Додано інформацію про автора
        val author = "Автор додатку: Оксана Артеменко"
        Log.d("HelpActivity", author)
        Toast.makeText(this, author, Toast.LENGTH_SHORT).show()
    }

    // Додайте інші методи життєвого циклу тут, якщо потрібно
}
