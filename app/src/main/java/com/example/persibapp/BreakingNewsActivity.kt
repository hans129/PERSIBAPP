package com.example.persibapp

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class BreakingNewsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_breaking_news)

        // Inisialisasi View
        val btnBack = findViewById<ImageView>(R.id.btn_back)
        val newsTitle1 = findViewById<TextView>(R.id.tv_title_1)
        val newsTitle2 = findViewById<TextView>(R.id.tv_title_2)
        val newsTitle3 = findViewById<TextView>(R.id.tv_title_3)
        val newsTitle4 = findViewById<TextView>(R.id.tv_title_4)

        // Tombol Kembali
        btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        // Klik Berita 1
        newsTitle1.setOnClickListener {
            Toast.makeText(this, "Membuka: GILAA!!! UTB MENGAUKISISI PERSIB", Toast.LENGTH_SHORT).show()
        }

        // Klik Berita 2
        newsTitle2.setOnClickListener {
            Toast.makeText(this, "Membuka: BEST RUMOUR OF THE SEASON. APAKAH THE GOAT DATANG?? !!!", Toast.LENGTH_SHORT).show()
        }

        // Klik Berita 3
        newsTitle3.setOnClickListener {
            Toast.makeText(this, "Membuka: PERCUMA DATANG KALO TIM NYA GABISA NYUSUL PERSIB!!!", Toast.LENGTH_SHORT).show()
        }

        // Klik Berita 4
        newsTitle4.setOnClickListener {
            Toast.makeText(this, "Membuka: BOJAN CAPE LAWAN WASIT!!!", Toast.LENGTH_SHORT).show()
        }
    }
}