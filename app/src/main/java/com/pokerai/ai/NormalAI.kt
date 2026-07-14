package com.pokerai.ai

import com.pokerai.game.Player
import kotlin.random.Random

/**
 * 보통 난이도 AI
 * 핸드 강도와 위험도를 고려합니다.
 */
class NormalAI : AIPlayer(Difficulty.NORMAL) {
    override fun getAction(
        player: Player,
        otherPlayers: List<Player>,
        currentBet: Int,
        potSize: Int
    ): Pair<Action, Int> {
        val handStrength = evaluateHandStrength(player)
        val risk = calculateRisk(player, otherPlayers)
        val betToCall = currentBet - player.currentBet
        val raiseFactor = (1.0 - risk) * handStrength

        return when {
            handStrength < 0.4 && risk > 0.5 -> Pair(Action.FOLD, 0)
            betToCall == 0 && handStrength < 0.3 -> Pair(Action.CHECK, 0)
            betToCall > 0 && handStrength < 0.4 -> Pair(Action.FOLD, 0)
            handStrength < 0.5 -> Pair(Action.CALL, betToCall)
            raiseFactor > 0.6 -> Pair(Action.RAISE, minOf(100, player.chips / 3))
            else -> {
                if (betToCall == 0) Pair(Action.CHECK, 0)
                else Pair(Action.CALL, betToCall)
            }
        }
    }
}
