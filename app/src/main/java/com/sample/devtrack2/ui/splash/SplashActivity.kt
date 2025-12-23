package com.sample.devtrack2.ui.splash

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.animation.DecelerateInterpolator
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.lifecycleScope
import com.sample.devtrack2.MainActivity
import com.sample.devtrack2.databinding.ActivitySplashBinding
import com.sample.devtrack2.utils.SecurePreferences
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * SplashActivity - Modern animated splash screen
 *
 * Features:
 * - Logo scale and fade animation
 * - App name slide-up animation
 * - Tagline fade-in animation
 * - Lottie loading animation
 * - Smooth transition to MainActivity
 */
@SuppressLint("CustomSplashScreen")
class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        applyTheme()
        super.onCreate(savedInstanceState)

        // Enable edge-to-edge display
        WindowCompat.setDecorFitsSystemWindows(window, false)

        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Hide system bars for immersive experience
        hideSystemBars()

        // Start animations
        startAnimations()
    }

    private fun applyTheme() {
        val securePrefs = SecurePreferences.getInstance(this)
        val isDarkMode = securePrefs.getBoolean(
            SecurePreferences.Keys.DARK_MODE,
            SecurePreferences.Defaults.DARK_MODE
        )

        val mode = if (isDarkMode) {
            AppCompatDelegate.MODE_NIGHT_YES
        } else {
            AppCompatDelegate.MODE_NIGHT_NO
        }
        AppCompatDelegate.setDefaultNightMode(mode)
    }

    private fun hideSystemBars() {
        val windowInsetsController = WindowCompat.getInsetsController(window, window.decorView)
        windowInsetsController.systemBarsBehavior =
            WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        windowInsetsController.hide(WindowInsetsCompat.Type.systemBars())
    }

    private fun startAnimations() {
        val logo = binding.ivLogo
        val appName = binding.tvAppName
        val tagline = binding.tvTagline
        val loading = binding.lottieLoading
        val version = binding.tvVersion

        // Logo animation - scale up and fade in
        logo.animate()
            .alpha(1f)
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(LOGO_ANIMATION_DURATION)
            .setInterpolator(DecelerateInterpolator())
            .withEndAction {
                // App name animation - fade in and slide up
                appName.translationY = APP_NAME_TRANSLATION_Y
                appName.animate()
                    .alpha(1f)
                    .translationY(0f)
                    .setDuration(TEXT_ANIMATION_DURATION)
                    .setInterpolator(DecelerateInterpolator())
                    .start()

                // Tagline animation - fade in with delay
                tagline.animate()
                    .alpha(1f)
                    .setStartDelay(TAGLINE_DELAY)
                    .setDuration(TEXT_ANIMATION_DURATION)
                    .start()

                // Loading animation - fade in
                loading.animate()
                    .alpha(1f)
                    .setStartDelay(LOADING_DELAY)
                    .setDuration(FADE_DURATION)
                    .start()

                // Version text - fade in
                version.animate()
                    .alpha(1f)
                    .setStartDelay(VERSION_DELAY)
                    .setDuration(FADE_DURATION)
                    .start()
            }
            .start()

        // Navigate to MainActivity after splash duration
        lifecycleScope.launch {
            delay(SPLASH_DURATION)
            navigateToMain()
        }
    }

    private fun navigateToMain() {
        // Navigate directly to MainActivity without fading out elements
        val intent = Intent(this@SplashActivity, MainActivity::class.java)
        startActivity(intent)

        // Smooth transition - MainActivity fades in over splash
        overridePendingTransition(android.R.anim.fade_in, 0)

        finish()
    }

    companion object {
        private const val LOGO_ANIMATION_DURATION = 800L
        private const val TEXT_ANIMATION_DURATION = 500L
        private const val FADE_DURATION = 400L
        private const val APP_NAME_TRANSLATION_Y = 50f
        private const val TAGLINE_DELAY = 150L
        private const val LOADING_DELAY = 300L
        private const val VERSION_DELAY = 400L
        private const val SPLASH_DURATION = 3500L  // Total splash: 3.5 seconds
    }
}
