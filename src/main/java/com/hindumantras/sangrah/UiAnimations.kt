package com.hindumantras.sangrah

import android.annotation.SuppressLint
import android.view.MotionEvent
import android.view.View
import android.view.animation.DecelerateInterpolator

/** Small, reusable, tasteful animations used across screens. */
object UiAnimations {

    /** Fades a view in while it rises slightly into place. */
    fun fadeSlideIn(view: View, delayMs: Long = 0L, distanceDp: Float = 16f) {
        val distance = distanceDp * view.resources.displayMetrics.density
        view.alpha = 0f
        view.translationY = distance
        view.animate()
            .alpha(1f)
            .translationY(0f)
            .setStartDelay(delayMs)
            .setDuration(420L)
            .setInterpolator(DecelerateInterpolator())
            .start()
    }

    /** Gentle "press in" effect. Does not block normal clicks. */
    @SuppressLint("ClickableViewAccessibility")
    fun attachPressEffect(view: View, pressedScale: Float = 0.97f) {
        view.setOnTouchListener { v, event ->
            when (event.actionMasked) {
                MotionEvent.ACTION_DOWN ->
                    v.animate().scaleX(pressedScale).scaleY(pressedScale).setDuration(100L).start()
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL ->
                    v.animate().scaleX(1f).scaleY(1f).setDuration(160L).start()
            }
            false
        }
    }
}
