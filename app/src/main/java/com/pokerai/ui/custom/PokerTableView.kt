package com.pokerai.ui.custom

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import com.pokerai.game.Player
import kotlin.math.cos
import kotlin.math.sin

/**
 * 포커 테이블 뷰
 */
class PokerTableView(context: Context, attrs: AttributeSet? = null) : View(context, attrs) {
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textSize = 16f
        color = Color.WHITE
    }
    private var players: List<Player> = emptyList()

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val width = width.toFloat()
        val height = height.toFloat()

        // 테이블 배경 (초록색)
        paint.color = Color.parseColor("#2D5016")
        canvas.drawOval(50f, 50f, width - 50f, height - 50f, paint)

        // 테이블 테두리
        paint.color = Color.parseColor("#8B4513")
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = 3f
        canvas.drawOval(50f, 50f, width - 50f, height - 50f, paint)

        paint.style = Paint.Style.FILL

        // 플레이어들 그리기
        drawPlayers(canvas, width, height)
    }

    private fun drawPlayers(canvas: Canvas, width: Float, height: Float) {
        val playerCount = players.size
        if (playerCount == 0) return

        val centerX = width / 2
        val centerY = height / 2
        val radius = minOf(width, height) / 3

        for ((index, player) in players.withIndex()) {
            val angle = (360f / playerCount) * index
            val x = centerX + radius * cos(Math.toRadians(angle.toDouble())).toFloat()
            val y = centerY + radius * sin(Math.toRadians(angle.toDouble())).toFloat()

            // 플레이어 원
            paint.color = if (player.isFolded) Color.GRAY else Color.BLUE
            canvas.drawCircle(x, y, 30f, paint)

            // 플레이어 이름
            textPaint.textSize = 14f
            canvas.drawText(player.name, x - 20, y + 5, textPaint)

            // 칩 수
            textPaint.textSize = 12f
            canvas.drawText("${player.chips}", x - 15, y + 20, textPaint)
        }
    }

    /**
     * 플레이어 목록을 설정합니다.
     */
    fun setPlayers(players: List<Player>) {
        this.players = players
        invalidate()
    }
}
