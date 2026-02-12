package com.akapps.percentage.calulator

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    private val SPLASH_DELAY = 2000L // 2 seconds

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Optional: You can add animation
        val logo = findViewById<ImageView>(R.id.splashLogo)
        logo.animate().scaleX(1.2f).scaleY(1.2f).setDuration(1000).start()

        Handler(Looper.getMainLooper()).postDelayed({
            // Check if first time opening app
            val intent = Intent(this, OnboardingActivity::class.java)
            startActivity(intent)
            finish()
        }, SPLASH_DELAY)
    }
}
