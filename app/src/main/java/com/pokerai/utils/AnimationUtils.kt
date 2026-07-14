package com.pokerai.utils

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import android.view.animation.BounceInterpolator

/**
 * 애니메이션 유틸리티 클래스
 */
object AnimationUtils {

    /**
     * 카드 분배 애니메이션
     */
    fun dealCardAnimation(cardView: View, startX: Float, startY: Float, endX: Float, endY: Float) {
        val translateX = ObjectAnimator.ofFloat(cardView, "translationX", startX, endX)
        val translateY = ObjectAnimator.ofFloat(cardView, "translationY", startY, endY)
        val rotateZ = ObjectAnimator.ofFloat(cardView, "rotationZ", 0f, 360f)
        val alpha = ObjectAnimator.ofFloat(cardView, "alpha", 0f, 1f)

        AnimatorSet().apply {
            play(translateX).with(translateY).with(rotateZ).with(alpha)
            duration = 600
            interpolator = AccelerateDecelerateInterpolator()
            start()
        }
    }

    /**
     * 칩 베팅 애니메이션
     */
    fun chipBetAnimation(chipView: View, fromX: Float, fromY: Float, toX: Float, toY: Float) {
        val translateX = ObjectAnimator.ofFloat(chipView, "translationX", fromX, toX)
        val translateY = ObjectAnimator.ofFloat(chipView, "translationY", fromY, toY)
        val scale = ObjectAnimator.ofFloat(chipView, "scaleX", 1f, 0.8f).apply {
            ObjectAnimator.ofFloat(chipView, "scaleY", 1f, 0.8f)
        }

        AnimatorSet().apply {
            play(translateX).with(translateY)
            duration = 500
            interpolator = BounceInterpolator()
            start()
        }
    }

    /**
     * 플립(뒤집기) 애니메이션
     */
    fun flipAnimation(cardView: View, duration: Long = 400) {
        val flipOut = ObjectAnimator.ofFloat(cardView, "rotationY", 0f, 90f).apply {
            duration = duration / 2
        }
        val flipIn = ObjectAnimator.ofFloat(cardView, "rotationY", 90f, 0f).apply {
            duration = duration / 2
        }

        AnimatorSet().apply {
            play(flipOut).before(flipIn)
            start()
        }
    }

    /**
     * 승리 애니메이션
     */
    fun winAnimation(view: View) {
        val scaleX = ObjectAnimator.ofFloat(view, "scaleX", 1f, 1.2f, 1f)
        val scaleY = ObjectAnimator.ofFloat(view, "scaleY", 1f, 1.2f, 1f)
        val rotation = ObjectAnimator.ofFloat(view, "rotation", 0f, 360f)

        AnimatorSet().apply {
            play(scaleX).with(scaleY).with(rotation)
            duration = 800
            start()
        }
    }

    /**
     * 펄스 애니메이션
     */
    fun pulseAnimation(view: View, repeatCount: Int = 3) {
        val pulse = ObjectAnimator.ofFloat(view, "alpha", 1f, 0.5f, 1f).apply {
            duration = 500
            repeatCount = repeatCount
        }
        pulse.start()
    }

    /**
     * 쉐이크 애니메이션
     */
    fun shakeAnimation(view: View) {
        val shake = ObjectAnimator.ofFloat(view, "translationX", 0f, -10f, 10f, -10f, 10f, 0f).apply {
            duration = 400
        }
        shake.start()
    }
}
