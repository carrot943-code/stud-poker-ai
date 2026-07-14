package com.pokerai.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.TextView
import android.widget.GridLayout
import android.widget.ImageView
import com.pokerai.R
import com.pokerai.game.Game
import com.pokerai.game.Player
import com.pokerai.ai.EasyAI
import com.pokerai.ai.NormalAI
import com.pokerai.ai.HardAI
import com.pokerai.data.GameData
import com.pokerai.data.PreferencesManager

/**
 * 게임 플레이 Activity
 */
class GameActivity : AppCompatActivity() {
    private lateinit var game: Game
    private lateinit var prefManager: PreferencesManager
    private lateinit var gameData: GameData
    private lateinit var tvPotSize: TextView
    private lateinit var tvPlayerChips: TextView
    private lateinit var tvPhase: TextView
    private lateinit var btnFold: Button
    private lateinit var btnCheck: Button
    private lateinit var btnCall: Button
    private lateinit var btnRaise: Button
    private lateinit var gridCards: GridLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game)

        prefManager = PreferencesManager(this)
        gameData = prefManager.loadGameData()

        initializeViews()
        initializeGame()
    }

    private fun initializeViews() {
        tvPotSize = findViewById(R.id.tv_pot_size)
        tvPlayerChips = findViewById(R.id.tv_player_chips)
        tvPhase = findViewById(R.id.tv_phase)
        btnFold = findViewById(R.id.btn_fold)
        btnCheck = findViewById(R.id.btn_check)
        btnCall = findViewById(R.id.btn_call)
        btnRaise = findViewById(R.id.btn_raise)
        gridCards = findViewById(R.id.grid_cards)

        btnFold.setOnClickListener { handlePlayerAction("FOLD") }
        btnCheck.setOnClickListener { handlePlayerAction("CHECK") }
        btnCall.setOnClickListener { handlePlayerAction("CALL") }
        btnRaise.setOnClickListener { handlePlayerAction("RAISE") }
    }

    private fun initializeGame() {
        val playerList = mutableListOf<Player>()
        playerList.add(Player(0, "You", gameData.chips, false))

        // AI 플레이어 추가
        when (gameData.difficulty) {
            "EASY" -> {
                repeat(3) { i ->
                    playerList.add(Player(i + 1, "AI $i", gameData.chips, true))
                }
            }
            "NORMAL" -> {
                repeat(4) { i ->
                    playerList.add(Player(i + 1, "AI $i", gameData.chips, true))
                }
            }
            else -> { // HARD
                repeat(5) { i ->
                    playerList.add(Player(i + 1, "AI $i", gameData.chips, true))
                }
            }
        }

        game = Game(playerList, gameData.chips)
        game.initialize()
        updateUI()
    }

    private fun handlePlayerAction(action: String) {
        val player = game.players[0]
        when (action) {
            "FOLD" -> game.playerAction(player, "FOLD")
            "CHECK" -> game.playerAction(player, "CHECK")
            "CALL" -> game.playerAction(player, "CALL")
            "RAISE" -> game.playerAction(player, "RAISE", 50)
        }
        updateUI()
    }

    private fun updateUI() {
        tvPotSize.text = "팟: ${game.getPotSize()}"
        tvPlayerChips.text = "칩: ${game.players[0].chips}"
        tvPhase.text = "페이즈: ${game.getPhase()}"
    }
}
