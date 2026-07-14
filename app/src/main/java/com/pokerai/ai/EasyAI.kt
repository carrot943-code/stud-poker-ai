package com.pokerai.ai

import com.pokerai.game.Player
import kotlin.random.Random

/**
 * 쉬운 난이도 AI
 * 단순한 핸드 강도 기반 결정만 합니다.
 */
class EasyAI : AIPlayer(Difficulty.EASY) {
    override fun getAction(
        player: Player,
        otherPlayers: List<Player>,
        currentBet: Int,
        potSize: Int
    ): Pair<Action, Int> {
        val handStrength = evaluateHandStrength(player)
        val betToCall = currentBet - player.currentBet

        return when {
            // 매우 약한 핸드
            handStrength < 0.3 -> Pair(Action.FOLD, 0)
            // 약한 핸드
            handStrength < 0.5 -> {
                if (betToCall == 0) Pair(Action.CHECK, 0)
                else Pair(Action.FOLD, 0)
            }
            // 중간 핸드
            handStrength < 0.7 -> Pair(Action.CALL, betToCall)
            // 좋은 핸드
            else -> Pair(Action.RAISE, minOf(50, player.chips / 2))
        }
    }
}
