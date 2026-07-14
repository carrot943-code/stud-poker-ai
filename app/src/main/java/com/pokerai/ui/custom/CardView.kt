package com.pokerai.ui.custom

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View
import com.pokerai.game.Card

/**
 * 카드 뷰 (그래픽으로 렌더링)
 */
class CardView(context: Context, attrs: AttributeSet? = null) : View(context, attrs) {
    private var card: Card? = null
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textSize = 24f
        color = Color.BLACK
    }
    private var isFlipped = false

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val width = width.toFloat()
        val height = height.toFloat()
        val padding = 10f

        if (isFlipped || card == null) {
            // 카드 뒷면
            paint.color = Color.BLUE
            canvas.drawRoundRect(RectF(padding, padding, width - padding, height - padding), 10f, 10f, paint)
            paint.color = Color.WHITE
            textPaint.textSize = 20f
            canvas.drawText("♠ ♥ ♦ ♣", width / 2 - 40, height / 2, textPaint)
        } else {
            // 카드 앞면
            drawCardFront(canvas, width, height, padding)
        }
    }

    private fun drawCardFront(canvas: Canvas, width: Float, height: Float, padding: Float) {
        // 흰색 배경
        paint.color = Color.WHITE
        canvas.drawRoundRect(RectF(padding, padding, width - padding, height - padding), 10f, 10f, paint)

        // 검은색 테두리
        paint.color = Color.BLACK
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = 2f
        canvas.drawRoundRect(RectF(padding, padding, width - padding, height - padding), 10f, 10f, paint)

        paint.style = Paint.Style.FILL

        // 무늘 색상 결정
        val suitColor = when (card?.suit) {
            Card.Suit.HEART, Card.Suit.DIAMOND -> Color.RED
            else -> Color.BLACK
        }

        // 무늘 기호
        val suitSymbol = when (card?.suit) {
            Card.Suit.SPADE -> "♠"
            Card.Suit.HEART -> "♥"
            Card.Suit.DIAMOND -> "♦"
            Card.Suit.CLUB -> "♣"
            else -> "?"
        }

        // 숫자 표시
        val rankText = when (card?.rank) {
            Card.Rank.ACE -> "A"
            Card.Rank.KING -> "K"
            Card.Rank.QUEEN -> "Q"
            Card.Rank.JACK -> "J"
            Card.Rank.TEN -> "10"
            else -> card?.rank?.value.toString()
        }

        // 왼쪽 위
        textPaint.color = suitColor
        textPaint.textSize = 32f
        canvas.drawText(rankText, padding + 10, padding + 40, textPaint)
        textPaint.textSize = 24f
        canvas.drawText(suitSymbol, padding + 10, padding + 65, textPaint)

        // 가운데 큰 무늘
        textPaint.textSize = 80f
        canvas.drawText(suitSymbol, width / 2 - 40, height / 2 + 25, textPaint)

        // 오른쪽 아래 (반전)
        canvas.save()
        canvas.translate(width, height)
        canvas.rotate(180f)
        textPaint.textSize = 32f
        canvas.drawText(rankText, 10f, 40f, textPaint)
        textPaint.textSize = 24f
        canvas.drawText(suitSymbol, 10f, 65f, textPaint)
        canvas.restore()
    }

    /**
     * 카드를 설정합니다.
     */
    fun setCard(card: Card?, flipped: Boolean = false) {
        this.card = card
        this.isFlipped = flipped
        invalidate()
    }

    /**
     * 카드를 뒤집습니다.
     */
    fun flip() {
        this.isFlipped = !this.isFlipped
        invalidate()
    }
}
