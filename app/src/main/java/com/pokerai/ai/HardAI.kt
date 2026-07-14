package com.pokerai.ai

import com.pokerai.game.Player
import kotlin.random.Random

/**
 * 어려운 난이도 AI
 * 핸드 강도, 위험도, 포지션을 고려하며 블러프를 시도합니다.
 */
class HardAI : AIPlayer(Difficulty.HARD) {
    private val random = Random

    override fun getAction(
        player: Player,
        otherPlayers: List<Player>,
        currentBet: Int,
        potSize: Int
    ): Pair<Action, Int> {
        val handStrength = evaluateHandStrength(player)
        val risk = calculateRisk(player, otherPlayers)
        val betToCall = currentBet - player.currentBet
        val potOdds = if (potSize > 0) betToCall.toDouble() / (potSize + betToCall) else 0.0

        // 블러프 확률 (약한 핸드지만 팟 오즈가 좋을 때)
        val bluffChance = if (handStrength < 0.4 && potOdds < 0.3) 0.3 else 0.0
        val shouldBluff = random.nextDouble() < bluffChance

        return when {
            // 폴드 결정
            handStrength < 0.3 && risk > 0.7 && !shouldBluff -> Pair(Action.FOLD, 0)
            
            // 블러프
            shouldBluff -> Pair(Action.RAISE, minOf(150, player.chips / 2))
            
            // 약한 핸드
            handStrength < 0.4 -> {
                if (betToCall == 0) Pair(Action.CHECK, 0)
                else Pair(Action.FOLD, 0)
            }
            
            // 중간 핸드
            handStrength < 0.6 -> {
                if (betToCall == 0) {
                    if (random.nextDouble() < 0.2) Pair(Action.RAISE, 50)
                    else Pair(Action.CHECK, 0)
                } else {
                    Pair(Action.CALL, betToCall)
                }
            }
            
            // 좋은 핸드
            else -> Pair(Action.RAISE, minOf(200, player.chips / 2))
        }
    }
}
