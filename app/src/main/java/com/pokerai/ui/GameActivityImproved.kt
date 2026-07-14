package com.pokerai.ui

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.pokerai.R
import com.pokerai.data.GameData
import com.pokerai.data.PreferencesManager
import com.pokerai.game.Game
import com.pokerai.game.Player
import com.pokerai.ui.custom.CardView
import com.pokerai.ui.custom.ChipView
import com.pokerai.ui.custom.PokerTableView
import com.pokerai.ui.custom.PotView
import com.pokerai.utils.AnimationUtils
import android.widget.LinearLayout

/**
 * 개선된 게임 플레이 Activity (그래픽 포함)
 */
class GameActivityImproved : AppCompatActivity() {
    private lateinit var game: Game
    private lateinit var prefManager: PreferencesManager
    private lateinit var gameData: GameData
    private lateinit var potView: PotView
    private lateinit var tableView: PokerTableView
    private lateinit var tvPhase: TextView
    private lateinit var tvPlayerChips: TextView
    private lateinit var tvCurrentBet: TextView
    private lateinit var playerCardsContainer: LinearLayout
    private lateinit var btnFold: Button
    private lateinit var btnCheck: Button
    private lateinit var btnCall: Button
    private lateinit var btnRaise: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game_improved)

        prefManager = PreferencesManager(this)
        gameData = prefManager.loadGameData()

        initializeViews()
        initializeGame()
    }

    private fun initializeViews() {
        potView = findViewById(R.id.pot_view)
        tableView = findViewById(R.id.table_view)
        tvPhase = findViewById(R.id.tv_phase)
        tvPlayerChips = findViewById(R.id.tv_player_chips)
        tvCurrentBet = findViewById(R.id.tv_current_bet)
        playerCardsContainer = findViewById(R.id.player_cards_container)
        btnFold = findViewById(R.id.btn_fold)
        btnCheck = findViewById(R.id.btn_check)
        btnCall = findViewById(R.id.btn_call)
        btnRaise = findViewById(R.id.btn_raise)

        btnFold.setOnClickListener { handlePlayerAction("FOLD") }
        btnCheck.setOnClickListener { handlePlayerAction("CHECK") }
        btnCall.setOnClickListener { handlePlayerAction("CALL") }
        btnRaise.setOnClickListener { handlePlayerAction("RAISE") }
    }

    private fun initializeGame() {
        val playerList = mutableListOf<Player>()
        playerList.add(Player(0, "You", gameData.chips, false))

        // AI 플레이어 추가
        repeat(3) { i ->
            playerList.add(Player(i + 1, "AI $i", gameData.chips, true))
        }

        game = Game(playerList, gameData.chips)
        game.initialize()
        updateUI()
    }

    private fun handlePlayerAction(action: String) {
        val player = game.players[0]
        
        // 액션 애니메이션
        when (action) {
            "FOLD" -> {
                AnimationUtils.shakeAnimation(playerCardsContainer)
                game.playerAction(player, "FOLD")
            }
            "CHECK" -> {
                AnimationUtils.pulseAnimation(tvPlayerChips)
                game.playerAction(player, "CHECK")
            }
            "CALL" -> {
                AnimationUtils.chipBetAnimation(
                    playerCardsContainer,
                    playerCardsContainer.x,
                    playerCardsContainer.y,
                    potView.x,
                    potView.y
                )
                game.playerAction(player, "CALL")
            }
            "RAISE" -> {
                AnimationUtils.chipBetAnimation(
                    playerCardsContainer,
                    playerCardsContainer.x,
                    playerCardsContainer.y,
                    potView.x,
                    potView.y
                )
                game.playerAction(player, "RAISE", 50)
            }
        }
        
        updateUI()
    }

    private fun updateUI() {
        potView.setPotAmount(game.getPotSize())
        tvPlayerChips.text = game.players[0].chips.toString()
        tvCurrentBet.text = game.getCurrentBet().toString()
        tvPhase.text = game.getPhase().toString()
        tableView.setPlayers(game.players)
        
        // 플레이어 카드 업데이트
        updatePlayerCards()
    }

    private fun updatePlayerCards() {
        playerCardsContainer.removeAllViews()
        val player = game.players[0]
        
        // 홀 카드 표시
        for (card in player.holeCards) {
            val cardView = CardView(this).apply {
                layoutParams = LinearLayout.LayoutParams(80, 120).apply {
                    marginEnd = 8
                }
                setCard(card, false)
            }
            playerCardsContainer.addView(cardView)
        }
        
        // 커뮤니티 카드 표시
        for (card in player.communityCards) {
            val cardView = CardView(this).apply {
                layoutParams = LinearLayout.LayoutParams(80, 120).apply {
                    marginEnd = 8
                }
                setCard(card, false)
            }
            playerCardsContainer.addView(cardView)
        }
    }
}
