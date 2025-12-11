package com.example.lab_project

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.GestureDetector
import android.view.MotionEvent
import android.view.Window
import android.view.WindowManager
import androidx.activity.addCallback
import androidx.appcompat.app.AppCompatActivity
import com.example.lab_project.databinding.StuModeActivityBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class StuActiveMode : AppCompatActivity() {

    private lateinit var binding: StuModeActivityBinding
    private lateinit var gestureDetector: GestureDetector

    private val handler = Handler(Looper.getMainLooper())
    private val updateTimeRunnable = object : Runnable {
        override fun run() {
            val currentTime = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())
            binding.timeDisplay.text = currentTime
            handler.postDelayed(this, 1000)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Fullscreen (no title bar)
        requestWindowFeature(Window.FEATURE_NO_TITLE)
        window.setFlags(
            WindowManager.LayoutParams.FLAG_FULLSCREEN,
            WindowManager.LayoutParams.FLAG_FULLSCREEN
        )

        binding = StuModeActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Block the system back button (modern way)
        onBackPressedDispatcher.addCallback(this) {
            // Do nothing to "lock" the screen
        }

        // --- Double-tap to leave (go back to StudyMode) ---
        gestureDetector = GestureDetector(this, object : GestureDetector.SimpleOnGestureListener() {
            override fun onDoubleTap(e: MotionEvent): Boolean {
                val intent = Intent(this@StuActiveMode, StudyMode::class.java)
                startActivity(intent)
                finish()
                return true
            }
        })

        // Start ticking clock
        handler.post(updateTimeRunnable)

        // Auto-exit after 30 minutes (optional)
        handler.postDelayed({ finish() }, 1_800_000)
    }

    // Ensure all touch events pass through the gesture detector
    override fun dispatchTouchEvent(ev: MotionEvent): Boolean {
        gestureDetector.onTouchEvent(ev)
        return super.dispatchTouchEvent(ev)
    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacks(updateTimeRunnable)
    }
}
