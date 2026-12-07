
package com.example.storagelab_s76199

import android.content.Context
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.storagelab_s76199.databinding.ActivityTask4Binding

class Task4Activity : AppCompatActivity() {

    private lateinit var b: ActivityTask4Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        b = ActivityTask4Binding.inflate(layoutInflater)
        setContentView(b.root)

        // CREATE SHARED PREFERENCES
        val prefs = getSharedPreferences(
            "MyPreferences",
            Context.MODE_PRIVATE
        )

        // SAVE PREFERENCES
        b.btnSave.setOnClickListener {
            val username = b.etUsername.text.toString()
            val age = b.etAge.text.toString().toIntOrNull() ?: 0

            prefs.edit().apply {
                putString("username", username)
                putInt("age", age)
                apply()
            }

            b.tvOutput.text = "Preferences saved!"
        }

        // LOAD PREFERENCES
        b.btnLoad.setOnClickListener {
            val username = prefs.getString("username", "Not found")
            val age = prefs.getInt("age", 0)

            b.tvOutput.text =
                "Username: $username\nAge: $age"
        }

        // CLEAR PREFERENCES
        b.btnClear.setOnClickListener {
            prefs.edit().clear().apply()

            b.etUsername.text.clear()
            b.etAge.text.clear()
            b.tvOutput.text = "Preferences cleared!"
        }
    }
}
