package com.example.lab8artemenko

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var dbHandler: PostDBHandler
    private lateinit var adapter: ArrayAdapter<String>
    private lateinit var listView: ListView
    private lateinit var editText: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dbHandler = PostDBHandler(this)
        listView = findViewById(R.id.listView)
        editText = findViewById(R.id.editText)
        loadPosts()

        findViewById<android.widget.Button>(R.id.btnAdd).setOnClickListener {
            val postText = editText.text.toString()
            if (postText.isNotBlank()) {
                dbHandler.addPost(postText)
                loadPosts()
                editText.text.clear()
            }
        }
    }

    private fun loadPosts() {
        val posts = dbHandler.getAllPosts()
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, posts)
        listView.adapter = adapter
    }
}
