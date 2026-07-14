package com.pokerai.ui.custom

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View

/**
 * 냄비 표시 뷰
 */
class PotView(context: Context, attrs: AttributeSet? = null) : View(context, attrs) {
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textSize = 28f
        color = Color.WHITE
        textAlign = Paint.Align.CENTER
    }
    private var potAmount = 0

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val width = width.toFloat()
        val height = height.toFloat()
        val padding = 10f

        // 냄비 배경 (원)
        paint.color = Color.parseColor("#8B4513")
        canvas.drawCircle(width / 2, height / 2, minOf(width, height) / 2 - padding, paint)

        // 냄비 테두리
        paint.color = Color.parseColor("#D2691E")
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = 3f
        canvas.drawCircle(width / 2, height / 2, minOf(width, height) / 2 - padding, paint)

        paint.style = Paint.Style.FILL

        // 냄비 금액 표시
        textPaint.textSize = 32f
        canvas.drawText("$potAmount", width / 2, height / 2 + 10, textPaint)

        textPaint.textSize = 16f
        canvas.drawText("POT", width / 2, height / 2 - 30, textPaint)
    }

    /**
     * 냄비 금액을 설정합니다.
     */
    fun setPotAmount(amount: Int) {
        this.potAmount = amount
        invalidate()
    }
}
