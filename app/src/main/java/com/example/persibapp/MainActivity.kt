package com.example.persibapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inisialisasi Tombol
        val btnNews = findViewById<Button>(R.id.btn_news)
        val btnSchedule = findViewById<Button>(R.id.btn_schedule)
        val btnTicket = findViewById<Button>(R.id.btn_ticket)
        val btnHistory = findViewById<Button>(R.id.btn_history)
        val btnProfile = findViewById<Button>(R.id.btn_profile)

        // Klik Breaking News
        btnNews.setOnClickListener {
            val intent = Intent(this, BreakingNewsActivity::class.java)
            startActivity(intent)
        }

        // Klik Schedule
        btnSchedule.setOnClickListener {
            val intent = Intent(this, ScheduleActivity::class.java)
            startActivity(intent)
        }

        // Klik Ticket
        btnTicket.setOnClickListener {
            val intent = Intent(this, TicketActivity::class.java)
            startActivity(intent)
        }

        // Klik History
        btnHistory.setOnClickListener {
            val intent = Intent(this, HistoryActivity::class.java)
            startActivity(intent)
        }

        // Klik Profile
        btnProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }
    }
}