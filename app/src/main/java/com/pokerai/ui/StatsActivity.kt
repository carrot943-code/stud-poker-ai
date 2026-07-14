package com.pokerai.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.TextView
import com.pokerai.R
import com.pokerai.data.GameData
import com.pokerai.data.PreferencesManager

/**
 * 전적 화면 Activity
 */
class StatsActivity : AppCompatActivity() {
    private lateinit var prefManager: PreferencesManager
    private lateinit var gameData: GameData
    private lateinit var tvWins: TextView
    private lateinit var tvLosses: TextView
    private lateinit var tvWinRate: TextView
    private lateinit var tvTotalGames: TextView
    private lateinit var btnReset: Button
    private lateinit var btnBack: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_stats)

        prefManager = PreferencesManager(this)
        gameData = prefManager.loadGameData()

        initializeViews()
        displayStats()
    }

    private fun initializeViews() {
        tvWins = findViewById(R.id.tv_wins)
        tvLosses = findViewById(R.id.tv_losses)
        tvWinRate = findViewById(R.id.tv_win_rate)
        tvTotalGames = findViewById(R.id.tv_total_games)
        btnReset = findViewById(R.id.btn_reset)
        btnBack = findViewById(R.id.btn_back)

        btnReset.setOnClickListener { resetStats() }
        btnBack.setOnClickListener { finish() }
    }

    private fun displayStats() {
        tvWins.text = "승리: ${gameData.wins}"
        tvLosses.text = "패배: ${gameData.losses}"
        tvWinRate.text = "승률: %.1f%%".format(gameData.winRate)
        tvTotalGames.text = "총 게임: ${gameData.totalGames}"
    }

    private fun resetStats() {
        gameData.reset()
        prefManager.saveGameData(gameData)
        displayStats()
    }
}
