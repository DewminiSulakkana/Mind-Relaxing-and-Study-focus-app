package com.example.lab_project

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class Onbording1 : AppCompatActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.onbording1_activity)

        // Delay for 2 seconds, then move to Onboarding1
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, Onbording2::class.java)
            startActivity(intent)
            finish() // close Splash so back button won’t return here
        }, 2000) // 3000 milliseconds = 3 seconds
    }
}
