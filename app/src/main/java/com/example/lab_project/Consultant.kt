package com.example.lab_project

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.example.lab_project.databinding.ConsultationActivityBinding
import com.google.android.material.bottomnavigation.BottomNavigationView

class Consultant : AppCompatActivity() {
    private lateinit var binding: ConsultationActivityBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ConsultationActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)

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

        /* ✅ Back Arrow handling
         val backArrow = findViewById<ImageView>(R.id.btnBack)
         backArrow.setOnClickListener {
             onBackPressedDispatcher.onBackPressed() // Go to previous screen
         } */

        // ✅ "Book appointment" button
        binding.booking.setOnClickListener {
            val intent = Intent(this, Appointment::class.java)
            startActivity(intent)
        }

        // Set Consultant as the default selected item
        bottomNav.selectedItemId = R.id.nav_consult
        // ✅ Counselor images → Open MessageActivity
        setCounselorClick(binding.imgAnn, "Ms. Ann Maritha")
        setCounselorClick(binding.imgKiya, "Miss. Kiya Lucas")
        setCounselorClick(binding.imgGrey, "Mr. Gery Jonathan")
        setCounselorClick(binding.imgKevin, "Mr. Kevin Jayanath")
        setCounselorClick(binding.imgPraveen, "Ms. Praveen Thesha")
        setCounselorClick(binding.imgBeily, "Ms. Beily Krish")
    }

    // 🔹 Helper function to avoid repeating code
    private fun setCounselorClick(view: View, counselorName: String) {
        view.setOnClickListener {
            val intent = Intent(this, Message::class.java)
            // ✅ Use consistent key for passing data
            intent.putExtra("counselorName", counselorName)
            startActivity(intent)
        }
    }
}


