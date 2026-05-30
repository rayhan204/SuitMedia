package com.example.testsuitmedia

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.example.testsuitmedia.databinding.ActivityMainBinding
import com.example.testsuitmedia.ui.SecondActivity

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnCheck.setOnClickListener {
            val sentence = binding.etSentence.text?.toString()?.trim().orEmpty()

            if (sentence.isEmpty()) {
                showDialog("Please input a sentence")
                return@setOnClickListener
            }

            if (isPalindrome(sentence)) {
                showDialog("isPalindrome")
            } else {
                showDialog("not palindrome")
            }
        }

        binding.btnNext.setOnClickListener {
            val name = binding.etName.text?.toString()?.trim().orEmpty()

            if (name.isEmpty()) {
                showDialog("Please input your name")
                return@setOnClickListener
            }

            val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("USERNAME", name)
            startActivity(intent)
        }
    }

    private fun isPalindrome(text: String): Boolean {
        val cleanText = text
            .replace(Regex("[^A-Za-z0-9]"), "")
            .lowercase()

        if (cleanText.isEmpty()) return false

        return cleanText == cleanText.reversed()
    }

    private fun showDialog(message: String) {
        MaterialAlertDialogBuilder(this)
            .setTitle("Result")
            .setMessage(message)
            .setPositiveButton("OK", null)
            .show()
    }
}