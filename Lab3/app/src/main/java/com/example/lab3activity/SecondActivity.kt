package com.example.lab3activity

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        // Отримуємо дані з Intent
        val name = intent.getStringExtra("name")
        val surname = intent.getStringExtra("surname")
        val email = intent.getStringExtra("email")

        // Знаходимо TextView для вітання та детальної інформації
        val greetingTextView: TextView = findViewById(R.id.greetingTextView)
        val detailTextView: TextView = findViewById(R.id.detailTextView)

        // Встановлюємо текст вітання з ім'ям користувача
        greetingTextView.text = "Вітаємо, $name!"

        // Встановлюємо детальну інформацію про користувача
        val detailText = "Ім'я: $name\nПрізвище: $surname\nЕлектронна пошта: $email"
        detailTextView.text = detailText
    }

    override fun onStart() {
        super.onStart()
        Log.d("SecondActivity", "onStart")
        Toast.makeText(this, "onStart", Toast.LENGTH_SHORT).show()
    }

    // Додайте інші методи життєвого циклу тут, якщо потрібно
}
