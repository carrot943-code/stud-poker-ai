package com.pokerai.ui.custom

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import kotlin.math.cos
import kotlin.math.sin

/**
 * 포커 칩 뷰
 */
class ChipView(context: Context, attrs: AttributeSet? = null) : View(context, attrs) {
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textSize = 20f
        color = Color.WHITE
        textAlign = Paint.Align.CENTER
    }
    private var chipValue = 0
    private var chipColor = Color.RED

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val width = width / 2f
        val height = height / 2f
        val radius = minOf(width, height) - 5f

        // 칩 그리기 (3D 효과)
        drawChip3D(canvas, width, height, radius)

        // 값 표시
        textPaint.textSize = 24f
        canvas.drawText(chipValue.toString(), width, height + 8, textPaint)
    }

    private fun drawChip3D(canvas: Canvas, centerX: Float, centerY: Float, radius: Float) {
        val segments = 12
        val step = 360f / segments

        // 외부 테두리 (밝은 색)
        paint.color = lightenColor(chipColor, 0.3f)
        for (i in 0 until segments) {
            val angle1 = Math.toRadians(step * i.toDouble())
            val angle2 = Math.toRadians(step * (i + 1).toDouble())

            val x1 = centerX + radius * cos(angle1).toFloat()
            val y1 = centerY + radius * sin(angle1).toFloat()
            val x2 = centerX + radius * cos(angle2).toFloat()
            val y2 = centerY + radius * sin(angle2).toFloat()

            paint.style = Paint.Style.FILL
            canvas.drawCircle(x1, y1, 4f, paint)
        }

        // 중심 원
        paint.color = chipColor
        canvas.drawCircle(centerX, centerY, radius * 0.8f, paint)

        // 테두리
        paint.color = darkenColor(chipColor, 0.3f)
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = 3f
        canvas.drawCircle(centerX, centerY, radius * 0.8f, paint)
    }

    private fun lightenColor(color: Int, amount: Float): Int {
        val red = (Color.red(color) * (1 + amount)).toInt().coerceIn(0, 255)
        val green = (Color.green(color) * (1 + amount)).toInt().coerceIn(0, 255)
        val blue = (Color.blue(color) * (1 + amount)).toInt().coerceIn(0, 255)
        return Color.rgb(red, green, blue)
    }

    private fun darkenColor(color: Int, amount: Float): Int {
        val red = (Color.red(color) * (1 - amount)).toInt().coerceIn(0, 255)
        val green = (Color.green(color) * (1 - amount)).toInt().coerceIn(0, 255)
        val blue = (Color.blue(color) * (1 - amount)).toInt().coerceIn(0, 255)
        return Color.rgb(red, green, blue)
    }

    /**
     * 칩 값을 설정합니다.
     */
    fun setChipValue(value: Int, color: Int) {
        this.chipValue = value
        this.chipColor = color
        invalidate()
    }
}
