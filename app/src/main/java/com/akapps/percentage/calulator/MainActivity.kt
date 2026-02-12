package com.akapps.percentage.calulator

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        val nav = findViewById<BottomNavigationView>(R.id.bottomNav)


        loadFragment(PercentageFragment())


        nav.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.nav_percent -> loadFragment(PercentageFragment())
                R.id.nav_profit -> loadFragment(ProfitFragment())
                R.id.nav_settings -> loadFragment(SettingsFragment())
            }
            true
        }
    }


    private fun loadFragment(f: Fragment) {
        supportFragmentManager.beginTransaction()
            .setCustomAnimations(android.R.anim.fade_in, android.R.anim.fade_out)
            .replace(R.id.container, f)
            .commit()
    }
}