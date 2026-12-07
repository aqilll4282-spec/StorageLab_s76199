
package com.example.storagelab_s76199

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.storagelab_s76199.databinding.ActivityTask10Binding
import kotlinx.coroutines.launch

class Task10Activity : AppCompatActivity() {

    private lateinit var b: ActivityTask10Binding
    private lateinit var studentDao: StudentDao

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        b = ActivityTask10Binding.inflate(layoutInflater)
        setContentView(b.root)

        val database = StudentDatabase.getDatabase(this)
        studentDao = database.studentDao()

        b.btnInsert.setOnClickListener {
            val name = b.etName.text.toString()
            val age = b.etAge.text.toString().toIntOrNull()

            if (name.isBlank() || age == null) {
                b.tvOutput.text = "Please enter a valid name and age."
                return@setOnClickListener
            }

            lifecycleScope.launch {
                studentDao.insertStudent(
                    Student(name = name, age = age)
                )

                b.tvOutput.text = "Student inserted successfully!"
            }
        }

        b.btnView.setOnClickListener {
            lifecycleScope.launch {
                val students = studentDao.getAllStudents()

                val result = StringBuilder()

                for (student in students) {
                    result.append("ID: ${student.id}\n")
                    result.append("Name: ${student.name}\n")
                    result.append("Age: ${student.age}\n\n")
                }

                b.tvOutput.text = if (result.isEmpty()) {
                    "No students found."
                } else {
                    result.toString()
                }
            }
        }

        b.btnUpdate.setOnClickListener {
            val id = b.etId.text.toString().toIntOrNull()
            val name = b.etName.text.toString()
            val age = b.etAge.text.toString().toIntOrNull()

            if (id == null || name.isBlank() || age == null) {
                b.tvOutput.text = "Enter a valid ID, name and age."
                return@setOnClickListener
            }

            lifecycleScope.launch {
                val student = Student(
                    id = id,
                    name = name,
                    age = age
                )

                studentDao.updateStudent(student)
                b.tvOutput.text = "Update operation completed."
            }
        }

        b.btnDelete.setOnClickListener {
            val id = b.etId.text.toString().toIntOrNull()

            if (id == null) {
                b.tvOutput.text = "Please enter a valid student ID."
                return@setOnClickListener
            }

            lifecycleScope.launch {
                val students = studentDao.getAllStudents()
                val student = students.find { it.id == id }

                if (student != null) {
                    studentDao.deleteStudent(student)
                    b.tvOutput.text = "Student deleted successfully!"
                } else {
                    b.tvOutput.text = "Student not found."
                }
            }
        }
    }
}
