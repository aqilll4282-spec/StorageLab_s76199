
package com.example.storagelab_s76199

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.storagelab_s76199.databinding.ActivityTask5Binding
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import android.content.Context

private val Context.dataStore by preferencesDataStore(name = "user_settings")

class Task5Activity : AppCompatActivity() {

    private lateinit var b: ActivityTask5Binding

    companion object {
        val USERNAME_KEY = stringPreferencesKey("username")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        b = ActivityTask5Binding.inflate(layoutInflater)
        setContentView(b.root)

        // SAVE DATA
        b.btnSave.setOnClickListener {
            val username = b.etUsername.text.toString()

            lifecycleScope.launch {
                dataStore.edit { preferences ->
                    preferences[USERNAME_KEY] = username
                }

                b.tvOutput.text = "Username saved!"
            }
        }

        // LOAD DATA
        b.btnLoad.setOnClickListener {
            lifecycleScope.launch {
                val preferences = dataStore.data.first()
                val username = preferences[USERNAME_KEY] ?: "Not found"

                b.tvOutput.text = "Username: $username"
            }
        }

        // CLEAR DATA
        b.btnClear.setOnClickListener {
            lifecycleScope.launch {
                dataStore.edit { preferences ->
                    preferences.clear()
                }

                b.etUsername.text.clear()
                b.tvOutput.text = "Data cleared!"
            }
        }
    }
}
