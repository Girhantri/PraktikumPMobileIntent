package com.example.posttest3

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.posttest3.databinding.ActivityTerimaDataBinding

class terimaData : AppCompatActivity() {
    private lateinit var binding: ActivityTerimaDataBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityTerimaDataBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.hide()
        val nama = intent.getStringExtra("nama")
        val username = intent.getStringExtra("username")
        val umur = intent.getStringExtra("umur")
        val email = intent.getStringExtra("email")
        val gender = intent.getStringExtra("gender")


        binding.textHasil.text = """
            Nama Lengkap: $nama
            Username: $username
            Umur: $umur
            Email: $email
            Jenis Kelamin: $gender
        """.trimIndent()

        binding.kembali.setOnClickListener {
            finish()
        }

    }
}