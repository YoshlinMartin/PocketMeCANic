package com.example.PocketMeCANiV2

import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2

import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2
    private lateinit var tabLayout: TabLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Root layout for insets handling
        val rootLayout = findViewById<LinearLayout>(R.id.main)

        // Add safe padding for status bar & navigation bar
        ViewCompat.setOnApplyWindowInsetsListener(rootLayout) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(
                view.paddingLeft,
                systemBars.top,       // top padding so we can see the  status bar
                view.paddingRight,
                view.paddingBottom //kee[ the bottom padding
            )
            insets
        }

        // Initialize ViewPager2 and TabLayout
        viewPager = findViewById(R.id.viewpager)
        tabLayout = findViewById(R.id.tablayout)

        // Set up adapter for fragments
        val adapter = ViewPagerAdapter(this)
        viewPager.adapter = adapter

        // Connect TabLayout with ViewPager2 (tabs + swipe)
        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            tab.text = when (position) {
                0 -> "Dashboard Lights"
                1 -> "Maintenance"
                2 -> "Bad Sounds"
                else -> "Tab"
            }
        }.attach()
    }
}