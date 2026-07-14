package com.pokerai.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.ImageView
import com.pokerai.R

/**
 * 메인 메뉴 Activity
 */
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnStartGame = findViewById<Button>(R.id.btn_start_game)
        val btnStats = findViewById<Button>(R.id.btn_stats)
        val btnSettings = findViewById<Button>(R.id.btn_settings)
        val btnExit = findViewById<Button>(R.id.btn_exit)

        btnStartGame.setOnClickListener {
            startActivity(Intent(this, GameActivity::class.java))
        }

        btnStats.setOnClickListener {
            startActivity(Intent(this, StatsActivity::class.java))
        }

        btnSettings.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        btnExit.setOnClickListener {
            finish()
        }
    }
}
