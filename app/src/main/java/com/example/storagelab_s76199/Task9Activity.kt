
package com.example.storagelab_s76199

import android.database.sqlite.SQLiteDatabase
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.storagelab_s76199.databinding.ActivityTask9Binding

class Task9Activity : AppCompatActivity() {

    private lateinit var b: ActivityTask9Binding
    private lateinit var database: SQLiteDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        b = ActivityTask9Binding.inflate(layoutInflater)
        setContentView(b.root)

        database = openOrCreateDatabase(
            "StudentDB9",
            MODE_PRIVATE,
            null
        )

        b.btnImport.setOnClickListener {
            importSQLFile()
        }

        b.btnView.setOnClickListener {
            viewStudents()
        }
    }

    private fun importSQLFile() {
        try {
            val sql = assets.open("students.sql")
                .bufferedReader()
                .use { it.readText() }

            val statements = sql.split(";")

            for (statement in statements) {
                if (statement.trim().isNotEmpty()) {
                    database.execSQL(statement)
                }
            }

            b.tvOutput.text = "SQL file imported successfully!"

        } catch (e: Exception) {
            b.tvOutput.text = "Import error: ${e.message}"
        }
    }

    private fun viewStudents() {
        try {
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

        } catch (e: Exception) {
            b.tvOutput.text = "Error: ${e.message}"
        }
    }

    override fun onDestroy() {
        database.close()
        super.onDestroy()
    }
}
