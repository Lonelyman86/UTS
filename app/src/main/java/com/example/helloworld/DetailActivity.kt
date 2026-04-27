package com.example.helloworld

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Ambil data yang dikirim dari halaman Menu
        val judul = intent.getStringExtra("nama")
        val deskripsi = intent.getStringExtra("info")

        // Cari TextView-nya
        val tvJudul = findViewById<TextView>(R.id.tvJudul)
        val tvInfo = findViewById<TextView>(R.id.tvKeterangan)
        val btnTutup = findViewById<Button>(R.id.btnTutup)

        // Masukin datanya ke TextView
        tvJudul.text = judul
        tvInfo.text = deskripsi

        btnTutup.setOnClickListener {
            finish()
        }
    }
}
