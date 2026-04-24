package com.example.persibapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class TicketActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ticket)

        val btnBack = findViewById<ImageView>(R.id.btn_back)
        val btnBuy1 = findViewById<Button>(R.id.btnBuy1)
        val btnBuy2 = findViewById<Button>(R.id.btnBuy2)
        val btnBuy3 = findViewById<Button>(R.id.btnBuy3)

        // Tombol Kembali
        btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        btnBuy1.setOnClickListener {
            val intent = Intent(this, TicketDetailActivity::class.java)
            intent.putExtra("match", "PERSIB VS AREMA")
            startActivity(intent)
        }

        btnBuy2.setOnClickListener {
            val intent = Intent(this, TicketDetailActivity::class.java)
            intent.putExtra("match", "UTB VS PERSIB")
            startActivity(intent)
        }
        btnBuy3 .setOnClickListener {
            Toast.makeText(this, "Tiket belum tersedia", Toast.LENGTH_SHORT).show()
        }
    }
}