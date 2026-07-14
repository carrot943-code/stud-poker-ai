package com.pokerai.ai

import com.pokerai.game.Player
import com.pokerai.game.Hand

/**
 * AI 플레이어 기본 클래스
 */
abstract class AIPlayer(val difficulty: Difficulty) {
    enum class Difficulty {
        EASY, NORMAL, HARD
    }

    enum class Action {
        FOLD, CHECK, CALL, RAISE
    }

    /**
     * AI의 액션을 결정합니다.
     */
    abstract fun getAction(
        player: Player,
        otherPlayers: List<Player>,
        currentBet: Int,
        potSize: Int
    ): Pair<Action, Int> // Action과 레이즈할 금액

    /**
     * 플레이어의 최고 핸드 강도를 평가합니다. (0.0 ~ 1.0)
     */
    protected fun evaluateHandStrength(player: Player): Double {
        val hand = player.getBestHand() ?: return 0.0
        val ranking = hand.getRanking()

        return when (ranking.type) {
            Hand.getRanking().type.ROYAL_FLUSH -> 1.0
            Hand.getRanking().type.STRAIGHT_FLUSH -> 0.95
            Hand.getRanking().type.FOUR_OF_A_KIND -> 0.90
            Hand.getRanking().type.FULL_HOUSE -> 0.85
            Hand.getRanking().type.FLUSH -> 0.75
            Hand.getRanking().type.STRAIGHT -> 0.70
            Hand.getRanking().type.THREE_OF_A_KIND -> 0.60
            Hand.getRanking().type.TWO_PAIR -> 0.50
            Hand.getRanking().type.ONE_PAIR -> 0.40
            Hand.getRanking().type.HIGH_CARD -> 0.20
            else -> 0.0
        }
    }

    /**
     * 공개된 카드를 기반으로 위험도를 계산합니다.
     */
    protected fun calculateRisk(player: Player, otherPlayers: List<Player>): Double {
        var risk = 0.0
        val playerStrength = evaluateHandStrength(player)

        for (other in otherPlayers) {
            if (other.isFolded) continue
            val otherStrength = evaluateHandStrength(other)
            if (otherStrength > playerStrength) risk += 0.1
        }

        return minOf(risk, 1.0)
    }
}
