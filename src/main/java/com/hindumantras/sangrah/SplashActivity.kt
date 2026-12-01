package com.hindumantras.sangrah

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.view.animation.DecelerateInterpolator
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        supportActionBar?.hide()

        // Let the gradient run behind the status and navigation bars
        WindowCompat.setDecorFitsSystemWindows(window, false)
        window.statusBarColor = Color.TRANSPARENT
        window.navigationBarColor = Color.TRANSPARENT
        WindowCompat.getInsetsController(window, window.decorView).apply {
            isAppearanceLightStatusBars = false
            isAppearanceLightNavigationBars = false
        }

        val logo = findViewById<View>(R.id.logoContainer)
        val title = findViewById<View>(R.id.tvAppTitle)
        val subtitle = findViewById<View>(R.id.tvAppSubtitle)

        // Logo: fade in + gentle scale up
        logo.alpha = 0f
        logo.scaleX = 0.85f
        logo.scaleY = 0.85f
        logo.animate().alpha(1f).scaleX(1f).scaleY(1f)
            .setDuration(700L).setInterpolator(DecelerateInterpolator()).start()

        // Title and subtitle follow, one after another
        fadeUp(title, 350L)
        fadeUp(subtitle, 600L)

        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, MainActivity::class.java))
            finish()
            @Suppress("DEPRECATION")
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }, 2000)
    }

    private fun fadeUp(view: View, delayMs: Long) {
        view.alpha = 0f
        view.translationY = 20f
        view.animate().alpha(1f).translationY(0f)
            .setStartDelay(delayMs).setDuration(600L)
            .setInterpolator(DecelerateInterpolator()).start()
    }
}
