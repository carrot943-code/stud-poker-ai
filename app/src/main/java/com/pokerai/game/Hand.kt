package com.pokerai.game

/**
 * 포커 핸드 (손패) 클래스
 * 5장의 최고 카드 조합을 관리합니다.
 */
data class Hand(
    val cards: List<Card>
) {
    init {
        require(cards.size == 5) { "Hand must contain exactly 5 cards" }
    }

    /**
     * 핸드의 랭킹을 계산합니다.
     */
    fun getRanking(): HandRanking {
        return HandRanking.evaluate(this)
    }

    /**
     * 두 핸드를 비교합니다.
     * @return 이 핸드가 더 크면 양수, 작으면 음수, 같으면 0
     */
    fun compareTo(other: Hand): Int {
        val thisRanking = getRanking()
        val otherRanking = other.getRanking()
        return thisRanking.compareTo(otherRanking)
    }

    override fun toString(): String {
        return cards.joinToString(" ") { it.toString() }
    }
}
