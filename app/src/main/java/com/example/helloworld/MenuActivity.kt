package com.example.helloworld

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        val btn1 = findViewById<Button>(R.id.btnMenu1)
        val btn2 = findViewById<Button>(R.id.btnMenu2)
        val btnBalik = findViewById<Button>(R.id.btnKembali)

        btn1.setOnClickListener {
            val keDetail = Intent(this, DetailActivity::class.java)
            keDetail.putExtra("nama", "SAKURA")
            keDetail.putExtra("info", "Bunga Sakura mekar di musim semi.")
            startActivity(keDetail)
        }

        btn2.setOnClickListener {
            val keDetail = Intent(this, DetailActivity::class.java)
            keDetail.putExtra("nama", "GUNUNG FUJI")
            keDetail.putExtra("info", "Gunung tertinggi di Jepang.")
            startActivity(keDetail)
        }

        btnBalik.setOnClickListener {
            finish() // Tutup halaman ini
        }
    }
}
