
package com.example.storagelab_s76199

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.storagelab_s76199.databinding.ActivityTask7Binding

class Task7Activity : AppCompatActivity() {

    private lateinit var b: ActivityTask7Binding
    private lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        b = ActivityTask7Binding.inflate(layoutInflater)
        setContentView(b.root)

        dbHelper = DatabaseHelper(this)

        b.btnInsert.setOnClickListener {
            val name = b.etName.text.toString()
            val age = b.etAge.text.toString().toIntOrNull()

            if (name.isBlank() || age == null) {
                b.tvOutput.text = "Please enter a valid name and age."
                return@setOnClickListener
            }

            val success = dbHelper.insertStudent(name, age)

            b.tvOutput.text = if (success) {
                "Student inserted successfully!"
            } else {
                "Failed to insert student."
            }
        }

        b.btnView.setOnClickListener {
            b.tvOutput.text = dbHelper.getAllStudents()
        }

        b.btnUpdate.setOnClickListener {
            val id = b.etId.text.toString().toIntOrNull()
            val name = b.etName.text.toString()
            val age = b.etAge.text.toString().toIntOrNull()

            if (id == null || name.isBlank() || age == null) {
                b.tvOutput.text = "Enter a valid ID, name and age."
                return@setOnClickListener
            }

            val success = dbHelper.updateStudent(id, name, age)

            b.tvOutput.text = if (success) {
                "Student updated successfully!"
            } else {
                "Student not found."
            }
        }

        b.btnDelete.setOnClickListener {
            val id = b.etId.text.toString().toIntOrNull()

            if (id == null) {
                b.tvOutput.text = "Please enter a valid student ID."
                return@setOnClickListener
            }

            val success = dbHelper.deleteStudent(id)

            b.tvOutput.text = if (success) {
                "Student deleted successfully!"
            } else {
                "Student not found."
            }
        }
    }
}
