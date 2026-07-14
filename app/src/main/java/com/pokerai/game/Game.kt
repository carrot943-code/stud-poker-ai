package com.pokerai.game

/**
 * 7장 스터드 포커 게임 관리 클래스
 */
class Game(
    val players: List<Player>,
    val initialChips: Int = 1000
) {
    private var currentRound = 0
    private var potSize = 0
    private var currentBet = 0
    private val deck = Deck()
    private var dealer = 0
    private var smallBlind = 0
    private var bigBlind = 0

    enum class GamePhase {
        ANTE, THIRD_STREET, FOURTH_STREET, FIFTH_STREET, SIXTH_STREET, SEVENTH_STREET, SHOWDOWN
    }

    private var phase = GamePhase.ANTE

    /**
     * 게임을 초기화합니다.
     */
    fun initialize() {
        players.forEach { it.resetRound() }
        deck.reset()
        potSize = 0
        currentBet = 0
        currentRound = 0
        dealer = (dealer + 1) % players.size
        calculateBlinds()
    }

    /**
     * 블라인드를 계산합니다.
     */
    private fun calculateBlinds() {
        smallBlind = (dealer + 1) % players.size
        bigBlind = (dealer + 2) % players.size

        // 블라인드 포스트
        val sbAmount = players[smallBlind].bet(25)
        val bbAmount = players[bigBlind].bet(50)
        potSize += sbAmount + bbAmount
        currentBet = 50
    }

    /**
     * 플레이어들에게 카드를 분배합니다.
     */
    fun dealCards() {
        // 2개의 홀 카드와 1개의 커뮤니티 카드
        for (i in 0 until 3) {
            for (player in players) {
                if (!player.isFolded) {
                    val card = deck.drawCard()
                    if (i < 2) {
                        player.holeCards.add(card)
                    } else {
                        player.communityCards.add(card)
                    }
                }
            }
        }
    }

    /**
     * 4~7번째 카드를 분배합니다.
     */
    fun dealStreetCard() {
        for (player in players) {
            if (!player.isFolded && !player.isAllIn) {
                player.communityCards.add(deck.drawCard())
            }
        }
    }

    /**
     * 베팅 라운드를 진행합니다.
     */
    fun bettingRound(): List<Player> {
        val activePlayers = players.filter { !it.isFolded && !it.isAllIn }
        currentBet = 0

        for (player in activePlayers) {
            if (player.isFolded || player.isAllIn) continue

            if (player.isAI) {
                handleAIBetting(player)
            } else {
                // 플레이어 입력 대기 (UI에서 처리)
                return activePlayers
            }
        }

        return activePlayers
    }

    /**
     * AI 플레이어의 베팅을 처리합니다.
     */
    private fun handleAIBetting(player: Player) {
        // AI 액션은 UI에서 처리됨
    }

    /**
     * 게임을 진행합니다.
     */
    fun playGame(): Player? {
        initialize()
        dealCards()

        // 베팅 라운드 (3번째 거리)
        phase = GamePhase.THIRD_STREET
        bettingRound()

        // 4~7번째 거리 (반복)
        for (street in 4..7) {
            dealStreetCard()
            phase = when (street) {
                4 -> GamePhase.FOURTH_STREET
                5 -> GamePhase.FIFTH_STREET
                6 -> GamePhase.SIXTH_STREET
                else -> GamePhase.SEVENTH_STREET
            }
            bettingRound()
        }

        // 쇼다운
        phase = GamePhase.SHOWDOWN
        return determineWinner()
    }

    /**
     * 우승자를 결정합니다.
     */
    private fun determineWinner(): Player? {
        val activePlayers = players.filter { !it.isFolded }

        if (activePlayers.size == 1) {
            return activePlayers[0]
        }

        // 모든 활성 플레이어의 최고 손을 비교
        return activePlayers.maxByOrNull { player ->
            player.getBestHand()?.getRanking() ?: HandRanking(
                HandRanking.Type.HIGH_CARD,
                listOf()
            )
        }
    }

    /**
     * 플레이어의 액션을 처리합니다.
     */
    fun playerAction(player: Player, action: String, raiseAmount: Int = 0) {
        val betToCall = currentBet - player.currentBet

        when (action) {
            "FOLD" -> player.isFolded = true
            "CHECK" -> {} // 아무것도 하지 않음
            "CALL" -> {
                val amount = player.bet(betToCall)
                potSize += amount
            }
            "RAISE" -> {
                val amount = player.bet(betToCall + raiseAmount)
                potSize += amount
                currentBet = player.currentBet + raiseAmount
            }
            "ALL_IN" -> {
                val amount = player.bet(player.chips)
                potSize += amount
                player.isAllIn = true
            }
        }
    }

    /**
     * 팟 사이즈를 반환합니다.
     */
    fun getPotSize(): Int = potSize

    /**
     * 현재 베팅 금액을 반환합니다.
     */
    fun getCurrentBet(): Int = currentBet

    /**
     * 현재 게임 페이즈를 반환합니다.
     */
    fun getPhase(): GamePhase = phase
}
