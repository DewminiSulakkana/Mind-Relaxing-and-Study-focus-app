/*
package com.example.lab_project


import android.os.Looper
import android.content.Intent
import android.view.View
import android.os.Bundle
import android.os.Handler
import android.view.WindowManager
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Splash : AppCompatActivity(){


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.splash_activity)

        // Delay for 2 seconds, then move to Onboarding1
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, Onbording1::class.java)
            startActivity(intent)
            finish() // close Splash so back button won’t return here
        }, 3000) // 3000 milliseconds = 3 seconds



        val imageView = findViewById<ImageView>(R.id.imageView)
        val topAnim = AnimationUtils.loadAnimation(this, R.anim.top_animation)
        imageView.startAnimation(topAnim)

        val textViews = listOf(
            findViewById<TextView>(R.id.textView),
            findViewById<TextView>(R.id.textView2),
            findViewById<TextView>(R.id.textView3),
            findViewById<TextView>(R.id.textView4)
        )

        val bottomAnim = AnimationUtils.loadAnimation(this, R.anim.bottom_animation)

        val delayBetween = 300L // 300 milliseconds delay between each TextView

        for ((index, tv) in textViews.withIndex()) {
            tv.postDelayed({
                tv.startAnimation(bottomAnim)
            }, index * delayBetween)

        }
    }
}


*/

package com.example.lab_project

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.view.animation.AnimationUtils
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Splash : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.splash_activity)

        // Letters
        val s = findViewById<TextView>(R.id.textView)
        val n = findViewById<TextView>(R.id.textView2)
        val u = findViewById<TextView>(R.id.textView3)
        val g = findViewById<TextView>(R.id.textView4)

        // Other texts
        val soulNest = findViewById<TextView>(R.id.textView5)
        val neverGiveUp = findViewById<TextView>(R.id.textView6)

        // Image
        val logo = findViewById<ImageView>(R.id.imageView)

        // Load animations
        val bottomToTop = AnimationUtils.loadAnimation(this, R.anim.bottom_animation)
        val fadeIn = AnimationUtils.loadAnimation(this, R.anim.top_animation)

        // Animate each letter with delay
        val delay = 200L
        Handler().postDelayed({ s.startAnimation(bottomToTop) }, delay * 0)
        Handler().postDelayed({ n.startAnimation(bottomToTop) }, delay * 1)
        Handler().postDelayed({ u.startAnimation(bottomToTop) }, delay * 2)
        Handler().postDelayed({ g.startAnimation(bottomToTop) }, delay * 3)

        // Fade in Soul Nest and Never Give Up after the letters finish
        Handler().postDelayed({ soulNest.startAnimation(fadeIn) }, delay * 5)
        Handler().postDelayed({ neverGiveUp.startAnimation(fadeIn) }, delay * 6)

        // Move to MainActivity after splash
        Handler().postDelayed({
            startActivity(Intent(this, Onbording4::class.java))
            finish()
        }, 4000) // 4s splash duration
    }
}



