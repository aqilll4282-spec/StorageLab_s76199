
package com.example.storagelab_s76199

import android.content.ContentValues
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Toast
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.storagelab_s76199.databinding.ActivityTask3Binding

class Task3Activity : AppCompatActivity() {

    private lateinit var b: ActivityTask3Binding
    private var selectedImageUri: Uri? = null

    // PHOTO PICKER
    private val photoPicker =
        registerForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
            if (uri != null) {
                selectedImageUri = uri
                b.ivPhoto.setImageURI(uri)
                show("Photo selected: $uri")
            } else {
                show("No photo selected")
            }
        }

    // STORAGE ACCESS FRAMEWORK
    private val documentPicker =
        registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
            if (uri != null) {
                contentResolver.takePersistableUriPermission(
                    uri,
                    android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
                show("Document selected: $uri")
            } else {
                show("No document selected")
            }
        }

    private fun show(msg: String) {
        b.tvOutput.append("\n$msg")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        b = ActivityTask3Binding.inflate(layoutInflater)
        setContentView(b.root)

        // OPEN PHOTO PICKER
        b.btnPhotoPicker.setOnClickListener {
            photoPicker.launch(
                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
            )
        }

        // OPEN DOCUMENT PICKER
        b.btnOpenDocument.setOnClickListener {
            documentPicker.launch(arrayOf("*/*"))
        }

        // SAVE IMAGE USING MEDIASTORE
        b.btnSaveImage.setOnClickListener {
            saveImage()
        }
    }

    private fun saveImage() {
        val uri = selectedImageUri

        if (uri == null) {
            show("Please select a photo first")
            return
        }

        try {
            val values = ContentValues().apply {
                put(MediaStore.Images.Media.DISPLAY_NAME, "SharedImage.jpg")
                put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
                put(
                    MediaStore.Images.Media.RELATIVE_PATH,
                    "Pictures/StorageLab"
                )
            }

            val imageUri = contentResolver.insert(
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                values
            )

            if (imageUri != null) {
                contentResolver.openOutputStream(imageUri)?.use { output ->
                    contentResolver.openInputStream(uri)?.use { input ->
                        input.copyTo(output)
                    }
                }

                show("Image saved to Pictures/StorageLab")
            } else {
                show("Unable to save image")
            }

        } catch (e: Exception) {
            show("Error: ${e.message}")
        }
    }
}
