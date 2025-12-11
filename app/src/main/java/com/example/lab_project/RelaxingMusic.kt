package com.example.lab_project

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView

class RelaxingMusic : AppCompatActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.relaxing_activity)

        val rvMusic = findViewById<RecyclerView>(R.id.rvMusic)
        val rvSongs = findViewById<RecyclerView>(R.id.rvSongs)

        // Horizontal layout managers
        rvMusic.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvSongs.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

        // Optional spacing between cards
        val space = resources.displayMetrics.density.times(12).toInt()
        rvMusic.addItemDecoration(HorizontalSpaceItemDecoration(space))
        rvSongs.addItemDecoration(HorizontalSpaceItemDecoration(space))

        // Stop nested fling so vertical scroll remains smooth
        rvMusic.isNestedScrollingEnabled = false
        rvSongs.isNestedScrollingEnabled = false

        // Data (use your own drawables)
        val musicTiles = listOf(
            Tile("Instrumental Soundtracks", R.drawable.img_instrumantal),
            Tile("Nature Sounds", R.drawable.img_nature),
            Tile("Classical Music", R.drawable.img_classical),
            Tile("Ambient Music", R.drawable.img_ambient),
            Tile("Soft Jazz", R.drawable.img_soft_jazz)
        )

        val songTiles = listOf(
            Tile("English", R.drawable.img_english),
            Tile("Sinhala", R.drawable.img_sinhala),
            Tile("Korean", R.drawable.img_korean),
            Tile("Spanish", R.drawable.img_spanish),
            Tile("Chinese", R.drawable.img_chinese)
        )

        rvMusic.adapter = TileAdapter(musicTiles) { tile ->
            // TODO: open music category
        }
        rvSongs.adapter = TileAdapter(songTiles) { tile ->
            // TODO: open song language
        }

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigationView)

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, Home::class.java))
                    true
                }
                R.id.nav_tips -> {
                    // ✅ Already on Tips page, do nothing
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

        /* ✅ Back Arrow handling
        val backArrow = findViewById<ImageView>(R.id.btnBack)
        backArrow.setOnClickListener {
            onBackPressedDispatcher.onBackPressed() // Go to previous screen
        } */

        // Set Consultant as the default selected item
        bottomNav.selectedItemId = R.id.nav_tips

    }

}


