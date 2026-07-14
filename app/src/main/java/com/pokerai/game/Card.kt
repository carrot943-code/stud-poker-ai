package com.pokerai.game

/**
 * 카드 데이터 클래스
 * @param suit 카드 무늬 (SPADE, HEART, DIAMOND, CLUB)
 * @param rank 카드 숫자 (2~10, J, Q, K, A)
 */
data class Card(
    val suit: Suit,
    val rank: Rank
) {
    enum class Suit {
        SPADE, HEART, DIAMOND, CLUB
    }

    enum class Rank(val value: Int) {
        TWO(2), THREE(3), FOUR(4), FIVE(5), SIX(6), SEVEN(7), EIGHT(8),
        NINE(9), TEN(10), JACK(11), QUEEN(12), KING(13), ACE(14)
    }

    override fun toString(): String {
        val rankStr = when (rank) {
            Rank.ACE -> "A"
            Rank.KING -> "K"
            Rank.QUEEN -> "Q"
            Rank.JACK -> "J"
            Rank.TEN -> "10"
            else -> rank.value.toString()
        }
        val suitStr = when (suit) {
            Suit.SPADE -> "♠"
            Suit.HEART -> "♥"
            Suit.DIAMOND -> "♦"
            Suit.CLUB -> "♣"
        }
        return "$rankStr$suitStr"
    }
}
