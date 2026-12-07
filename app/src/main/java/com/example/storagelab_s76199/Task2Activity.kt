
package com.example.storagelab_s76199

import android.os.Bundle
import android.os.Environment
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.storagelab_s76199.databinding.ActivityTask2Binding
import java.io.File
import java.io.FileNotFoundException

class Task2Activity : AppCompatActivity() {

    private lateinit var b: ActivityTask2Binding

    private fun show(msg: String) {
        b.tvOutput.append(msg + "\n")
        Log.d("LAB", msg)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        b = ActivityTask2Binding.inflate(layoutInflater)
        setContentView(b.root)

        // WRITE FILE
        b.btnWrite.setOnClickListener {
            val text = b.etInput.text.toString()

            openFileOutput("note.txt", MODE_PRIVATE).use {
                it.write(text.toByteArray())
            }

            show("Written: $text")
        }

        // READ FILE
        b.btnRead.setOnClickListener {
            try {
                val text = openFileInput("note.txt")
                    .bufferedReader()
                    .use { it.readText() }

                show("Read: $text")

            } catch (e: FileNotFoundException) {
                show("note.txt does not exist yet")
            }
        }

        // STORAGE INFORMATION
        b.btnInfo.setOnClickListener {
            val f = File(filesDir, "note.txt")

            show("filesDir = ${filesDir.absolutePath}")
            show("cacheDir = ${cacheDir.absolutePath}")
            show("File exists = ${f.exists()}")
            show("File size = ${f.length()} bytes")
        }

        // CACHE STORAGE
        b.btnCache.setOnClickListener {
            File(cacheDir, "temp.txt")
                .writeText("Temporary data")

            show("Written to cacheDir")
        }

        // EXTERNAL APP-SPECIFIC STORAGE
        b.btnExternal.setOnClickListener {
            if (Environment.getExternalStorageState() ==
                Environment.MEDIA_MOUNTED
            ) {
                val dir = getExternalFilesDir(null)

                if (dir != null) {
                    File(dir, "ext.txt")
                        .writeText("External app-specific data")

                    show("Written to: ${dir.absolutePath}")
                }
            } else {
                show("External storage is not available")
            }
        }
    }
}
