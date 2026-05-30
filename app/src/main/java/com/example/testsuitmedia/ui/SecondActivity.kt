package com.example.testsuitmedia.ui

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.testsuitmedia.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySecondBinding

    private val chooseUserLauncher =
        registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->

            if (result.resultCode == Activity.RESULT_OK) {

                val selectedUser =
                    result.data?.getStringExtra("selected_user")
                        ?: return@registerForActivityResult

                binding.tvSelectedUser.text = selectedUser
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val name = intent.getStringExtra("USERNAME") ?: ""

        binding.tvUserName.text = name

        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.btnChooseUser.setOnClickListener {

            chooseUserLauncher.launch(
                Intent(this, ThirdActivity::class.java)
            )
        }
    }
}