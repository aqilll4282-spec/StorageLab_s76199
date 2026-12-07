
package com.example.storagelab_s76199

import android.content.ContentValues
import android.database.sqlite.SQLiteDatabase
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.storagelab_s76199.databinding.ActivityTask6Binding

class Task6Activity : AppCompatActivity() {

    private lateinit var b: ActivityTask6Binding
    private lateinit var database: SQLiteDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        b = ActivityTask6Binding.inflate(layoutInflater)
        setContentView(b.root)

        b.btnCreate.setOnClickListener {
            createDatabase()
        }

        b.btnInsert.setOnClickListener {
            insertStudent()
        }

        b.btnView.setOnClickListener {
            viewStudents()
        }
    }

    private fun createDatabase() {
        database = openOrCreateDatabase(
            "StudentDB",
            MODE_PRIVATE,
            null
        )

        database.execSQL(
            "CREATE TABLE IF NOT EXISTS students (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "name TEXT, " +
                    "age INTEGER)"
        )

        b.tvOutput.text = "Database and students table created!"
    }

    private fun insertStudent() {
        val name = b.etName.text.toString()
        val age = b.etAge.text.toString().toIntOrNull()

        if (name.isBlank() || age == null) {
            b.tvOutput.text = "Please enter a valid name and age."
            return
        }

        val values = ContentValues().apply {
            put("name", name)
            put("age", age)
        }

        val result = database.insert("students", null, values)

        b.tvOutput.text = if (result != -1L) {
            "Student inserted successfully!"
        } else {
            "Failed to insert student."
        }
    }

    private fun viewStudents() {
        val cursor = database.rawQuery(
            "SELECT * FROM students",
            null
        )

        val result = StringBuilder()

        while (cursor.moveToNext()) {
            val id = cursor.getInt(0)
            val name = cursor.getString(1)
            val age = cursor.getInt(2)

            result.append("ID: $id\n")
            result.append("Name: $name\n")
            result.append("Age: $age\n\n")
        }

        cursor.close()

        b.tvOutput.text = if (result.isEmpty()) {
            "No students found."
        } else {
            result.toString()
        }
    }
}
