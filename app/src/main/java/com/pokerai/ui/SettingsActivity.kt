package com.pokerai.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.SeekBar
import android.widget.RadioGroup
import com.pokerai.R
import com.pokerai.data.GameData
import com.pokerai.data.PreferencesManager

/**
 * 설정 화면 Activity
 */
class SettingsActivity : AppCompatActivity() {
    private lateinit var prefManager: PreferencesManager
    private lateinit var gameData: GameData
    private lateinit var rgDifficulty: RadioGroup
    private lateinit var sbVolume: SeekBar
    private lateinit var btnSave: Button
    private lateinit var btnBack: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        prefManager = PreferencesManager(this)
        gameData = prefManager.loadGameData()

        initializeViews()
        loadSettings()
    }

    private fun initializeViews() {
        rgDifficulty = findViewById(R.id.rg_difficulty)
        sbVolume = findViewById(R.id.sb_volume)
        btnSave = findViewById(R.id.btn_save)
        btnBack = findViewById(R.id.btn_back)

        btnSave.setOnClickListener { saveSettings() }
        btnBack.setOnClickListener { finish() }
    }

    private fun loadSettings() {
        when (gameData.difficulty) {
            "EASY" -> rgDifficulty.check(R.id.rb_easy)
            "NORMAL" -> rgDifficulty.check(R.id.rb_normal)
            "HARD" -> rgDifficulty.check(R.id.rb_hard)
        }
    }

    private fun saveSettings() {
        gameData.difficulty = when (rgDifficulty.checkedRadioButtonId) {
            R.id.rb_easy -> "EASY"
            R.id.rb_normal -> "NORMAL"
            R.id.rb_hard -> "HARD"
            else -> "NORMAL"
        }
        prefManager.saveGameData(gameData)
        finish()
    }
}
