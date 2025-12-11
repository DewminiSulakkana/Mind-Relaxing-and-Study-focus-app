package com.example.lab_project

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Signup : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.signup_activity)

        val signupText = findViewById<TextView>(R.id.loginAccess)

        signupText.setOnClickListener {
            // Debug toast so you know the click is firing
            Toast.makeText(this, "Login tapped", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, Login::class.java))
        }
    }
}

