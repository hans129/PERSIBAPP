package com.example.persibapp

import android.os.Bundle
import android.view.View
import android.view.animation.DecelerateInterpolator
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HistoryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        // Tombol Back
        val btnBack = findViewById<ImageView>(R.id.btn_back)
        btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        // Inisialisasi View untuk Animasi
        val tvDesc = findViewById<TextView>(R.id.tv_desc_history)
        val item1 = findViewById<LinearLayout>(R.id.item_trophy_1)
        val item2 = findViewById<LinearLayout>(R.id.item_trophy_2)
        val item3 = findViewById<LinearLayout>(R.id.item_trophy_3)

        // Mulai Animasi Berurutan (Staggered)
        animateView(tvDesc, 200)
        animateView(item1, 400)
        animateView(item2, 600)
        animateView(item3, 800)
    }

    private fun animateView(view: View, delayOffset: Long) {
        // Set posisi awal sedikit di bawah (translationY)
        view.translationY = 100f
        view.alpha = 0f

        // Jalankan Animasi
        view.animate()
            .translationY(0f)    // Geser ke posisi asli
            .alpha(1f)           // Munculkan (Fade In)
            .setDuration(800)    // Durasi 0.8 detik
            .setStartDelay(delayOffset) // Jeda waktu muncul
            .setInterpolator(DecelerateInterpolator()) // Gerakan melambat di akhir (elegan)
            .start()
    }
}