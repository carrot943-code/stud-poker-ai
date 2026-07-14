package com.pokerai.game

/**
 * 포커 덱 클래스
 * 52장의 카드를 관리하고 셔플, 분배 등을 처리합니다.
 */
class Deck {
    private val cards = mutableListOf<Card>()

    init {
        reset()
    }

    /**
     * 덱을 초기화하고 모든 카드를 생성합니다.
     */
    fun reset() {
        cards.clear()
        for (suit in Card.Suit.values()) {
            for (rank in Card.Rank.values()) {
                cards.add(Card(suit, rank))
            }
        }
        shuffle()
    }

    /**
     * 덱을 셔플합니다.
     */
    fun shuffle() {
        cards.shuffle()
    }

    /**
     * 덱에서 카드 하나를 뽑습니다.
     */
    fun drawCard(): Card {
        return if (cards.isNotEmpty()) cards.removeAt(0) else throw Exception("No cards left in deck")
    }

    /**
     * 덱에 남은 카드의 개수를 반환합니다.
     */
    fun cardsRemaining(): Int = cards.size
}
