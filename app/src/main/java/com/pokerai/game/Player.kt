package com.pokerai.game

/**
 * 플레이어 클래스
 */
data class Player(
    val id: Int,
    val name: String,
    var chips: Int = 1000,
    var isAI: Boolean = false,
    var currentBet: Int = 0
) {
    val holeCards = mutableListOf<Card>()
    val communityCards = mutableListOf<Card>()
    var isFolded = false
    var isAllIn = false

    /**
     * 플레이어가 가진 최고의 5장 핸드를 반환합니다.
     */
    fun getBestHand(): Hand? {
        val allCards = holeCards + communityCards
        if (allCards.size < 5) return null

        // 모든 5장 조합을 만들고 가장 좋은 것을 반환
        val combinations = allCards.combinations(5)
        return combinations.map { Hand(it) }.maxByOrNull { it.getRanking() }
    }

    /**
     * 베팅을 처리합니다.
     */
    fun bet(amount: Int): Int {
        val actualBet = minOf(amount, chips)
        chips -= actualBet
        currentBet += actualBet
        if (chips == 0) isAllIn = true
        return actualBet
    }

    /**
     * 라운드를 초기화합니다.
     */
    fun resetRound() {
        holeCards.clear()
        communityCards.clear()
        currentBet = 0
        isFolded = false
        isAllIn = false
    }

    /**
     * 플레이어를 초기화합니다.
     */
    fun reset() {
        resetRound()
        chips = 1000
    }
}

/**
 * 리스트의 모든 조합을 반환합니다.
 */
fun <T> List<T>.combinations(size: Int): List<List<T>> {
    if (size == 0) return listOf(emptyList())
    if (isEmpty()) return emptyList()

    val head = this[0]
    val tail = drop(1)
    val withoutHead = tail.combinations(size)
    val withHead = tail.combinations(size - 1).map { listOf(head) + it }

    return withoutHead + withHead
}
