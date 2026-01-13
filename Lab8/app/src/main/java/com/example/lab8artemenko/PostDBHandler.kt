package com.example.lab8artemenko

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class PostDBHandler(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_VERSION = 1
        private const val DATABASE_NAME = "PostsDB"
        private const val TABLE_POSTS = "posts"
        private const val KEY_ID = "id"
        private const val KEY_TEXT = "text"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTable =
            "CREATE TABLE $TABLE_POSTS ($KEY_ID INTEGER PRIMARY KEY,$KEY_TEXT TEXT)"
        db.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_POSTS")
        onCreate(db)
    }

    fun addPost(text: String) {
        val values = ContentValues()
        values.put(KEY_TEXT, text)
        val db = this.writableDatabase
        db.insert(TABLE_POSTS, null, values)
        db.close()
    }

    fun getAllPosts(): ArrayList<String> {
        val postsList = ArrayList<String>()
        val selectQuery = "SELECT * FROM $TABLE_POSTS"
        val db = this.readableDatabase
        val cursor: Cursor? = db.rawQuery(selectQuery, null)
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                do {
                    val text = cursor.getString(cursor.getColumnIndex(KEY_TEXT))
                    postsList.add(text)
                } while (cursor.moveToNext())
            }
            cursor.close()
        }
        return postsList
    }
}
