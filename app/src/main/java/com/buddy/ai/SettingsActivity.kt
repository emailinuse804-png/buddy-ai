package com.buddy.ai

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.buddy.ai.databinding.ActivitySettingsBinding

class SettingsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySettingsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val prefs = getSharedPreferences("buddy_prefs", MODE_PRIVATE)

        // Load current settings
        binding.apiKeyInput.setText(prefs.getString("api_key", ""))
        binding.apiUrlInput.setText(prefs.getString("api_url", "https://api.openai.com/v1/chat/completions"))
        binding.modelInput.setText(prefs.getString("model", "gpt-4o-mini"))
        binding.ttsSwitch.isChecked = prefs.getBoolean("tts_enabled", true)

        binding.saveButton.setOnClickListener {
            prefs.edit().apply {
                putString("api_key", binding.apiKeyInput.text.toString().trim())
                putString("api_url", binding.apiUrlInput.text.toString().trim())
                putString("model", binding.modelInput.text.toString().trim())
                putBoolean("tts_enabled", binding.ttsSwitch.isChecked)
                apply()
            }
            Toast.makeText(this, "Settings saved! ✅", Toast.LENGTH_SHORT).show()
            finish()
        }

        binding.backButton.setOnClickListener {
            finish()
        }
    }
}
