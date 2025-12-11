package com.example.lab_project

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class Appointment : AppCompatActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.appointment_activity)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigationView)

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, Home::class.java))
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
                    // ✅ Already on Consultation page, do nothing
                    true
                }

                R.id.nav_profile -> {
                    startActivity(Intent(this, Profile::class.java))
                    true
                }

                else -> false
            }
        }

        // ✅ Back Arrow handling
        val backArrow = findViewById<ImageView>(R.id.backButton)
        backArrow.setOnClickListener {
            onBackPressedDispatcher.onBackPressed() // Go to previous screen
        }

        // Set Consultant as the default selected item
        bottomNav.selectedItemId = R.id.nav_consult

    }
    }


