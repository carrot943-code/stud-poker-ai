package com.pokerai.data

/**
 * 게임 데이터 클래스
 */
data class GameData(
    var chips: Int = 5000,
    var wins: Int = 0,
    var losses: Int = 0,
    var totalGames: Int = 0,
    var difficulty: String = "NORMAL"
) {
    val winRate: Double
        get() = if (totalGames > 0) (wins.toDouble() / totalGames) * 100 else 0.0

    fun addWin() {
        wins++
        totalGames++
    }

    fun addLoss() {
        losses++
        totalGames++
    }

    fun reset() {
        chips = 5000
        wins = 0
        losses = 0
        totalGames = 0
    }
}
