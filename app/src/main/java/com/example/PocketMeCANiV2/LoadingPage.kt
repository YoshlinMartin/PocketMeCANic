package com.example.PocketMeCANiV2

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity



class LoadingPage : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            setContentView(R.layout.activity_loading_page) // your splash layout

            // Wait 2 seconds, then go to LandingPage
            Handler(Looper.getMainLooper()).postDelayed({
                startActivity(Intent(this, LandingPage::class.java))
                finish() // close LoadingPage
            }, 2000)
        }
    }