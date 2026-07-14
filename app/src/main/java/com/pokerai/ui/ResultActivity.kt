package com.pokerai.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.TextView
import com.pokerai.R

/**
 * 게임 결과 화면 Activity
 */
class ResultActivity : AppCompatActivity() {
    private lateinit var tvResult: TextView
    private lateinit var tvWinnerName: TextView
    private lateinit var tvPotSize: TextView
    private lateinit var btnPlayAgain: Button
    private lateinit var btnMainMenu: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        initializeViews()
        displayResult()
    }

    private fun initializeViews() {
        tvResult = findViewById(R.id.tv_result)
        tvWinnerName = findViewById(R.id.tv_winner_name)
        tvPotSize = findViewById(R.id.tv_pot_size)
        btnPlayAgain = findViewById(R.id.btn_play_again)
        btnMainMenu = findViewById(R.id.btn_main_menu)

        btnPlayAgain.setOnClickListener { finish() }
        btnMainMenu.setOnClickListener { finishAffinity() }
    }

    private fun displayResult() {
        val winnerName = intent.getStringExtra("WINNER_NAME") ?: "Unknown"
        val potSize = intent.getIntExtra("POT_SIZE", 0)

        tvWinnerName.text = winnerName
        tvPotSize.text = "$potSize"

        if (winnerName == "You") {
            tvResult.text = "승리!"
            tvResult.setTextColor(getColor(android.R.color.holo_green_light))
        } else {
            tvResult.text = "패배!"
            tvResult.setTextColor(getColor(android.R.color.holo_red_light))
        }
    }
}
