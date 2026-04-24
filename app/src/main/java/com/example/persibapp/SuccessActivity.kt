package com.example.persibapp

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AccelerateInterpolator
import android.view.animation.AlphaAnimation
import android.view.animation.AnimationSet
import android.view.animation.ScaleAnimation
import android.view.animation.TranslateAnimation
import android.widget.Button
import android.widget.ImageView
import android.widget.RelativeLayout
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class SuccessActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_success)

        val imgLogo = findViewById<ImageView>(R.id.img_logo_success)
        val btnBackHome = findViewById<Button>(R.id.btnBackHome)
        val rootLayout = findViewById<RelativeLayout>(R.id.root_success_layout)

        // 1. Animasi Utama Logo
        val logoAnim = AnimationSet(true)
        logoAnim.addAnimation(ScaleAnimation(0f, 1f, 0f, 1f, ScaleAnimation.RELATIVE_TO_SELF, 0.5f, ScaleAnimation.RELATIVE_TO_SELF, 0.5f))
        logoAnim.addAnimation(AlphaAnimation(0f, 1f))
        logoAnim.duration = 1000
        imgLogo.startAnimation(logoAnim)

        // 2. Jalankan Ledakan di Titik Bintang dan Sekeliling Logo
        Handler(Looper.getMainLooper()).postDelayed({
            // Titik koordinat yang disesuaikan dengan posisi Bintang (di atas perisai)
            // dan sisi-sisi perisai secara simetris
            val points = listOf(
                Pair(0.33f, 0.39f),
                Pair(0.40f, 0.38f),
                Pair(0.47f, 0.38f),
                Pair(0.55f, 0.39f),
            )
            
            points.forEach { (x, y) ->
                launchFirework(rootLayout, x, y)
            }
        }, 800)

        btnBackHome.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }

    private fun launchFirework(root: RelativeLayout, xPosMultiplier: Float, yPosMultiplier: Float) {
        repeat(15) { 
            val particle = ImageView(this)
            val size = Random.nextInt(30, 55)

            particle.setImageResource(R.drawable.ic_star_gold)

            val displayMetrics = resources.displayMetrics
            val startX = (displayMetrics.widthPixels * xPosMultiplier) - (size / 2)
            val startY = (displayMetrics.heightPixels * yPosMultiplier) - (size / 2)

            val params = RelativeLayout.LayoutParams(size, size)
            particle.layoutParams = params
            particle.x = startX
            particle.y = startY
            root.addView(particle)

            val animSet = AnimationSet(true)

            // Sebaran dibuat lebih rapat dan cepat biar kesannya meledak dari titik tersebut
            val destX = (Random.nextFloat() - 0.5f) * 500f
            val destY = (Random.nextFloat() - 0.5f) * 500f
            
            animSet.addAnimation(TranslateAnimation(0f, destX, 0f, destY))
            animSet.addAnimation(AlphaAnimation(1f, 0f))
            animSet.addAnimation(ScaleAnimation(1f, 0.1f, 1f, 0.1f, ScaleAnimation.RELATIVE_TO_SELF, 0.5f, ScaleAnimation.RELATIVE_TO_SELF, 0.5f))
            
            animSet.duration = Random.nextLong(1000, 1800)
            animSet.interpolator = AccelerateInterpolator()
            
            particle.startAnimation(animSet)
            
            Handler(Looper.getMainLooper()).postDelayed({
                root.removeView(particle)
            }, animSet.duration)
        }
    }
}
