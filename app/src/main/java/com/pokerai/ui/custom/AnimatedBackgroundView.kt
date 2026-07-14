package com.pokerai.ui.custom

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View

/**
 * 배경 애니메이션 뷰
 */
class AnimatedBackgroundView(context: Context, attrs: AttributeSet? = null) : View(context, attrs) {
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private var animationProgress = 0f

    init {
        setBackgroundColor(Color.parseColor("#2D5016"))
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val width = width.toFloat()
        val height = height.toFloat()

        // 패턴 그리기
        paint.color = Color.parseColor("#1A3009")
        paint.alpha = 100

        val patternSize = 50f
        var y = (animationProgress * 10) % patternSize
        while (y < height) {
            paint.style = Paint.Style.STROKE
            paint.strokeWidth = 2f
            canvas.drawLine(0f, y, width, y, paint)
            y += patternSize
        }

        // 애니메이션 업데이트
        animationProgress += 0.01f
        if (animationProgress > 1f) animationProgress = 0f
        postInvalidateDelayed(16) // 60 FPS
    }
}
