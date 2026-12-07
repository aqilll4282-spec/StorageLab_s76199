
package com.example.storagelab_s76199

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "StudentDB7", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE students (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "name TEXT, " +
                    "age INTEGER)"
        )
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {
        db.execSQL("DROP TABLE IF EXISTS students")
        onCreate(db)
    }

    fun insertStudent(name: String, age: Int): Boolean {
        val db = writableDatabase

        val values = ContentValues().apply {
            put("name", name)
            put("age", age)
        }

        val result = db.insert("students", null, values)

        return result != -1L
    }

    fun getAllStudents(): String {
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM students", null)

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

        return if (result.isEmpty()) {
            "No students found."
        } else {
            result.toString()
        }
    }

    fun updateStudent(id: Int, name: String, age: Int): Boolean {
        val db = writableDatabase

        val values = ContentValues().apply {
            put("name", name)
            put("age", age)
        }

        val result = db.update(
            "students",
            values,
            "id = ?",
            arrayOf(id.toString())
        )

        return result > 0
    }

    fun deleteStudent(id: Int): Boolean {
        val db = writableDatabase

        val result = db.delete(
            "students",
            "id = ?",
            arrayOf(id.toString())
        )

        return result > 0
    }
}
