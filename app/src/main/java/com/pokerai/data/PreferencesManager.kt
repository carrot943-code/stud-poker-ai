package com.pokerai.data

import android.content.Context
import android.content.SharedPreferences

/**
 * SharedPreferences를 이용한 데이터 저장 관리자
 */
class PreferencesManager(context: Context) {
    private val preferences: SharedPreferences =
        context.getSharedPreferences("poker_game", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_CHIPS = "chips"
        private const val KEY_WINS = "wins"
        private const val KEY_LOSSES = "losses"
        private const val KEY_TOTAL_GAMES = "total_games"
        private const val KEY_DIFFICULTY = "difficulty"
    }

    /**
     * 게임 데이터를 저장합니다.
     */
    fun saveGameData(data: GameData) {
        preferences.edit().apply {
            putInt(KEY_CHIPS, data.chips)
            putInt(KEY_WINS, data.wins)
            putInt(KEY_LOSSES, data.losses)
            putInt(KEY_TOTAL_GAMES, data.totalGames)
            putString(KEY_DIFFICULTY, data.difficulty)
            apply()
        }
    }

    /**
     * 게임 데이터를 불러옵니다.
     */
    fun loadGameData(): GameData {
        return GameData(
            chips = preferences.getInt(KEY_CHIPS, 5000),
            wins = preferences.getInt(KEY_WINS, 0),
            losses = preferences.getInt(KEY_LOSSES, 0),
            totalGames = preferences.getInt(KEY_TOTAL_GAMES, 0),
            difficulty = preferences.getString(KEY_DIFFICULTY, "NORMAL") ?: "NORMAL"
        )
    }

    /**
     * 모든 데이터를 삭제합니다.
     */
    fun clearAll() {
        preferences.edit().clear().apply()
    }
}
