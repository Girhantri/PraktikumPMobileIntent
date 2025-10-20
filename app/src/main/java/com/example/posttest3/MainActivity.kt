package com.example.posttest3

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.posttest3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.hide()

        binding.kirim.setOnClickListener {
            val nama = binding.namaLengkap.text.toString()
            val username = binding.Username.text.toString()
            val umur = binding.umur.text.toString()
            val email =binding.email.text.toString()
            val pw = binding.password.text.toString()
            val KonfirPW = binding.konfirPW.text.toString()

            val gender = if(binding.rbPria.isChecked){
                "Pria"
            }else if(binding.rbWanita.isChecked){
                "wanita"
            }else{
                "Belum Dipilih"
            }
            // kirim ke HasilActivity
          val intent = Intent(this@MainActivity, terimaData::class.java)
              .putExtra("nama",nama )
              .putExtra("username",username)
              .putExtra("umur",umur)
              .putExtra("email",email)
              .putExtra("gender",gender)
              .putExtra("pw",pw)
              .putExtra("KonfirPW",KonfirPW)
            startActivity(intent)

        }


    }
}