package com.example.storagelab_s76199

import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.storagelab_s76199.databinding.ActivityTask8Binding

class Task8Activity : AppCompatActivity() {

    private lateinit var b: ActivityTask8Binding
    private lateinit var database: SQLiteDatabase
    private var cursor: Cursor? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        b = ActivityTask8Binding.inflate(layoutInflater)
        setContentView(b.root)

        val dbHelper = DatabaseHelper(this)
        database = dbHelper.readableDatabase

        cursor = database.rawQuery(
            "SELECT * FROM students",
            null
        )

        b.btnFirst.setOnClickListener {
            val c = cursor

            if (c != null && c.moveToFirst()) {
                displayStudent(c)
            } else {
                b.tvOutput.text = "No students found."
            }
        }

        b.btnNext.setOnClickListener {
            val c = cursor

            if (c != null && c.moveToNext()) {
                displayStudent(c)
            } else {
                b.tvOutput.text = "No more students."
            }
        }

        b.btnViewAll.setOnClickListener {
            viewAllStudents()
        }
    }

    private fun displayStudent(c: Cursor) {
        val id = c.getInt(c.getColumnIndexOrThrow("id"))
        val name = c.getString(c.getColumnIndexOrThrow("name"))
        val age = c.getInt(c.getColumnIndexOrThrow("age"))

        b.tvOutput.text =
            "ID: $id\nName: $name\nAge: $age"
    }

    private fun viewAllStudents() {
        val c = database.rawQuery(
            "SELECT * FROM students",
            null
        )

        val result = StringBuilder()

        while (c.moveToNext()) {
            val id = c.getInt(c.getColumnIndexOrThrow("id"))
            val name = c.getString(c.getColumnIndexOrThrow("name"))
            val age = c.getInt(c.getColumnIndexOrThrow("age"))

            result.append("ID: $id\n")
            result.append("Name: $name\n")
            result.append("Age: $age\n\n")
        }

        c.close()

        b.tvOutput.text = if (result.isEmpty()) {
            "No students found."
        } else {
            result.toString()
        }
    }

    override fun onDestroy() {
        cursor?.close()
        database.close()
        super.onDestroy()
    }
}
