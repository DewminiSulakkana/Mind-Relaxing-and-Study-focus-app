package com.example.lab_project


import android.content.Intent
import android.os.Bundle
import android.view.WindowManager
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.open_app) //connect with layout

        //find button by its ID
        val btnOpenlogin: Button = findViewById(R.id.Openbutton)

        //when button clicked open the app
        btnOpenlogin.setOnClickListener {
            //Navigation
            val intent = Intent(this, Splash::class.java)
            startActivity(intent)

        }
    }
}

