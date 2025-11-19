package com.runanywhere.startup_hackathon20

import android.app.Activity
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Context.CLIPBOARD_SERVICE
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.android.material.textfield.TextInputEditText
import com.runanywhere.sdk.public.RunAnywhere
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var selectedTextInput: TextInputEditText
    private lateinit var progressBar: ProgressBar
    private lateinit var tuneButton: Button
    private lateinit var errorDisplay: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize views
        selectedTextInput = findViewById(R.id.selectedText)
        progressBar = findViewById(R.id.progressBar)
        tuneButton = findViewById(R.id.tuneButton)
        errorDisplay = findViewById(R.id.errorDisplay)

        // Get the selected text from the intent
        val selectedText = intent.getCharSequenceExtra(Intent.EXTRA_PROCESS_TEXT)?.toString() ?: ""
        selectedTextInput.setText(selectedText)

        // Set up button click listener
        tuneButton.setOnClickListener {
            processText()
        }
    }

    private fun processText() {
        val inputText = selectedTextInput.text?.toString() ?: ""

        // Check for empty input
        if (inputText.trim().isEmpty()) {
            Toast.makeText(this, "Please enter some text to tune", Toast.LENGTH_SHORT).show()
            return
        }

        // Show progress, hide error, disable button
        progressBar.visibility = View.VISIBLE
        errorDisplay.visibility = View.GONE
        tuneButton.isEnabled = false

        // Launch coroutine for AI processing
        lifecycleScope.launch {
            try {
                // Call AI rewrite function
                val rewrittenText = runQwenRewrite(inputText)

                // Hide progress
                progressBar.visibility = View.GONE
                tuneButton.isEnabled = true

                // Check if the text is read-only or writeable
                val isReadOnly = intent.getBooleanExtra(Intent.EXTRA_PROCESS_TEXT_READONLY, false)

                if (isReadOnly) {
                    // Copy to clipboard
                    copyToClipboard(rewrittenText)
                    Toast.makeText(
                        this@MainActivity,
                        "Tuned text copied to clipboard!",
                        Toast.LENGTH_SHORT
                    ).show()
                    finish()
                } else {
                    // Return the rewritten text to replace the original
                    val resultIntent = Intent().apply {
                        putExtra(Intent.EXTRA_PROCESS_TEXT, rewrittenText)
                    }
                    setResult(Activity.RESULT_OK, resultIntent)
                    finish()
                }

            } catch (e: Exception) {
                // Hide progress, show error
                progressBar.visibility = View.GONE
                tuneButton.isEnabled = true
                errorDisplay.visibility = View.VISIBLE
                errorDisplay.text =
                    "Error: ${e.message ?: "Failed to process text. Make sure a model is loaded."}"

                // Log error
                e.printStackTrace()
            }
        }
    }

    /**
     * AI function that uses the RunAnywhere SDK with Qwen to rewrite text
     */
    private suspend fun runQwenRewrite(inputText: String): String = withContext(Dispatchers.IO) {
        val systemPrompt =
            """You are a professional text polisher. Rewrite the user's input to be clear, professional, and grammatically correct. Maintain the original meaning. Output ONLY the rewritten text, with no preambles or explanations."""

        val fullPrompt = """$systemPrompt

User's text: $inputText

Rewritten text:"""

        // Use RunAnywhere SDK to generate the rewritten text
        val rewrittenText = RunAnywhere.generate(fullPrompt)

        return@withContext rewrittenText.trim()
    }

    /**
     * Copy text to clipboard
     */
    private fun copyToClipboard(text: String) {
        val clipboard = getSystemService(CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText("Tuned Text", text)
        clipboard.setPrimaryClip(clip)
    }
}
