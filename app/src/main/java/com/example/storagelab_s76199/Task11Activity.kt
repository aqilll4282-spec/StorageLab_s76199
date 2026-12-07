package com.example.storagelab_s76199

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.storagelab_s76199.databinding.ActivityTask11Binding
import kotlinx.coroutines.launch

class Task11Activity : AppCompatActivity() {

    private lateinit var b: ActivityTask11Binding
    private lateinit var db: NotesDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        b = ActivityTask11Binding.inflate(layoutInflater)
        setContentView(b.root)

        db = NotesDatabase.getDatabase(this)

        // ADD NOTE
        b.btnAdd.setOnClickListener {
            val title = b.etTitle.text.toString()
            val content = b.etContent.text.toString()

            if (title.isBlank() || content.isBlank()) {
                b.tvOutput.text = "Please enter title and content."
            } else {
                lifecycleScope.launch {
                    db.noteDao().insertNote(
                        Note(title = title, content = content)
                    )

                    b.tvOutput.text = "Note added successfully!"

                    b.etId.text.clear()
                    b.etTitle.text.clear()
                    b.etContent.text.clear()
                }
            }
        }

        // VIEW NOTES
        b.btnView.setOnClickListener {
            lifecycleScope.launch {
                val notes = db.noteDao().getAllNotes()

                if (notes.isEmpty()) {
                    b.tvOutput.text = "No notes found."
                } else {
                    val result = StringBuilder()

                    for (note in notes) {
                        result.append("ID: ${note.id}\n")
                        result.append("Title: ${note.title}\n")
                        result.append("Content: ${note.content}\n\n")
                    }

                    b.tvOutput.text = result.toString()
                }
            }
        }

        // UPDATE NOTE
        b.btnUpdate.setOnClickListener {
            val id = b.etId.text.toString().toIntOrNull()
            val title = b.etTitle.text.toString()
            val content = b.etContent.text.toString()

            if (id == null || title.isBlank() || content.isBlank()) {
                b.tvOutput.text = "Enter a valid ID, title and content."
            } else {
                lifecycleScope.launch {
                    val note = db.noteDao()
                        .getAllNotes()
                        .find { it.id == id }

                    if (note != null) {
                        db.noteDao().updateNote(
                            Note(id = id, title = title, content = content)
                        )
                        b.tvOutput.text = "Note updated successfully!"
                    } else {
                        b.tvOutput.text = "Note ID not found."
                    }
                }
            }
        }

        // DELETE NOTE
        b.btnDelete.setOnClickListener {
            val id = b.etId.text.toString().toIntOrNull()

            if (id == null) {
                b.tvOutput.text = "Please enter a valid Note ID."
            } else {
                lifecycleScope.launch {
                    val note = db.noteDao()
                        .getAllNotes()
                        .find { it.id == id }

                    if (note != null) {
                        db.noteDao().deleteNote(note)
                        b.tvOutput.text = "Note deleted successfully!"
                    } else {
                        b.tvOutput.text = "Note ID not found."
                    }
                }
            }
        }
    }
}