
package com.example.lab_project

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.example.lab_project.databinding.StudymodeActivityBinding


class StudyMode : AppCompatActivity() {

    private lateinit var binding: StudymodeActivityBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = StudymodeActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Bottom navigation setup
        binding.bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_tips -> {
                    startActivity(Intent(this, RelaxingMusic::class.java))
                    true
                }

                R.id.nav_study -> {
                    // ✅ Already on StudyMode page, do nothing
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

        // Switch listener
        binding.studyModeSwitch.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                val intent = Intent(this, StuActiveMode::class.java)
                startActivity(intent)
            }
        }

        /* ✅ Back Arrow handling
         val backArrow = findViewById<ImageView>(R.id.btnBack)
         backArrow.setOnClickListener {
             onBackPressedDispatcher.onBackPressed() // Go to previous screen
         } */

        // Set Consultant as the default selected item
        binding.bottomNavigationView.selectedItemId = R.id.nav_study

    }
}