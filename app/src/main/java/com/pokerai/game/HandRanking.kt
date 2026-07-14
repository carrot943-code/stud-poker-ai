package com.pokerai.game

/**
 * 포커 핸드 랭킹 클래스
 * 족보를 정의하고 비교합니다.
 */
data class HandRanking(
    val type: Type,
    val highCards: List<Int> // 고카드 순서대로 정렬된 값
) : Comparable<HandRanking> {

    enum class Type(val rankValue: Int) {
        HIGH_CARD(0),
        ONE_PAIR(1),
        TWO_PAIR(2),
        THREE_OF_A_KIND(3),
        STRAIGHT(4),
        FLUSH(5),
        FULL_HOUSE(6),
        FOUR_OF_A_KIND(7),
        STRAIGHT_FLUSH(8),
        ROYAL_FLUSH(9)
    }

    override fun compareTo(other: HandRanking): Int {
        // 먼저 족보 타입으로 비교
        if (type.rankValue != other.type.rankValue) {
            return type.rankValue.compareTo(other.type.rankValue)
        }
        // 같은 족보면 고카드로 비교
        for (i in highCards.indices) {
            val comparison = highCards[i].compareTo(other.highCards[i])
            if (comparison != 0) return comparison
        }
        return 0
    }

    companion object {
        /**
         * 5장의 카드로부터 최고의 족보를 평가합니다.
         */
        fun evaluate(hand: Hand): HandRanking {
            val cards = hand.cards.sortedByDescending { it.rank.value }
            val ranks = cards.map { it.rank.value }
            val suits = cards.map { it.suit }

            return when {
                isRoyalFlush(ranks, suits) -> HandRanking(Type.ROYAL_FLUSH, ranks)
                isStraightFlush(ranks, suits) -> HandRanking(Type.STRAIGHT_FLUSH, ranks)
                isFourOfAKind(ranks) -> {
                    val kicker = getKickers(ranks, 4)
                    HandRanking(Type.FOUR_OF_A_KIND, kicker)
                }
                isFullHouse(ranks) -> {
                    val kicker = getKickers(ranks, 3, 2)
                    HandRanking(Type.FULL_HOUSE, kicker)
                }
                isFlush(suits) -> HandRanking(Type.FLUSH, ranks)
                isStraight(ranks) -> HandRanking(Type.STRAIGHT, ranks)
                isThreeOfAKind(ranks) -> {
                    val kicker = getKickers(ranks, 3)
                    HandRanking(Type.THREE_OF_A_KIND, kicker)
                }
                isTwoPair(ranks) -> {
                    val kicker = getKickers(ranks, 2, 2)
                    HandRanking(Type.TWO_PAIR, kicker)
                }
                isPair(ranks) -> {
                    val kicker = getKickers(ranks, 2)
                    HandRanking(Type.ONE_PAIR, kicker)
                }
                else -> HandRanking(Type.HIGH_CARD, ranks)
            }
        }

        private fun isRoyalFlush(ranks: List<Int>, suits: List<Card.Suit>): Boolean {
            return isStraightFlush(ranks, suits) && ranks[0] == 14 // Ace high
        }

        private fun isStraightFlush(ranks: List<Int>, suits: List<Card.Suit>): Boolean {
            return isStraight(ranks) && isFlush(suits)
        }

        private fun isFourOfAKind(ranks: List<Int>): Boolean {
            return ranks.groupingBy { it }.eachCount().containsValue(4)
        }

        private fun isFullHouse(ranks: List<Int>): Boolean {
            val counts = ranks.groupingBy { it }.eachCount()
            return counts.containsValue(3) && counts.containsValue(2)
        }

        private fun isFlush(suits: List<Card.Suit>): Boolean {
            return suits.distinct().size == 1
        }

        private fun isStraight(ranks: List<Int>): Boolean {
            val sorted = ranks.sorted().reversed()
            return (sorted[0] - sorted[4]) == 4 && sorted.distinct().size == 5
        }

        private fun isThreeOfAKind(ranks: List<Int>): Boolean {
            return ranks.groupingBy { it }.eachCount().containsValue(3)
        }

        private fun isTwoPair(ranks: List<Int>): Boolean {
            val pairs = ranks.groupingBy { it }.eachCount().count { it.value == 2 }
            return pairs == 2
        }

        private fun isPair(ranks: List<Int>): Boolean {
            return ranks.groupingBy { it }.eachCount().containsValue(2)
        }

        private fun getKickers(ranks: List<Int>, vararg groupSizes: Int): List<Int> {
            val result = mutableListOf<Int>()
            val sorted = ranks.sorted().reversed()
            val counts = sorted.groupingBy { it }.eachCount()

            for (size in groupSizes) {
                val card = counts.entries.find { it.value == size }?.key
                if (card != null) result.add(card)
            }

            // 나머지 카드들을 킥커로 추가
            sorted.forEach { rank ->
                if (!result.contains(rank)) result.add(rank)
            }

            return result.take(5)
        }
    }
}
