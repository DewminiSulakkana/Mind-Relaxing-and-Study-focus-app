package com.example.lab_project


import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class Home :  AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.home_activity)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigationView)

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    // ✅ Already on Home page, do nothing
                    true
                }
                R.id.nav_tips -> {
                    startActivity(Intent(this, RelaxingMusic::class.java))
                    true
                }
                R.id.nav_study -> {
                    startActivity(Intent(this, StudyMode::class.java))
                    true
                }
                R.id.nav_consult -> {
                    startActivity(Intent(this, Consultant::class.java))
                    true
                }
                R.id.nav_profile -> {
                    startActivity(Intent(this, Profile::class.java))
                    true
                }
                else -> false
            }
        }

        // Set Home as the default selected item
        bottomNav.selectedItemId = R.id.nav_home

    }
}
