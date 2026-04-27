package com.example.helloworld

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Cari tombol masuk berdasarkan ID-nya
        val tombolMasuk = findViewById<Button>(R.id.btnMasuk)

        // Kalo tombolnya diklik, pindah ke halaman Menu
        tombolMasuk.setOnClickListener {
            val pindahHalaman = Intent(this, MenuActivity::class.java)
            startActivity(pindahHalaman)
        }
    }
}
