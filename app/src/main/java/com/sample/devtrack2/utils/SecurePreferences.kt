package com.sample.devtrack2.utils

import android.content.Context
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey

/**
 * SecurePreferences - Encrypted SharedPreferences wrapper
 *
 * Uses AndroidX Security Crypto library to encrypt preference data.
 * All keys and values are encrypted using AES-256 GCM encryption.
 *
 * Security Features:
 * - AES-256 GCM encryption for values
 * - AES-256 SIV encryption for keys (deterministic)
 * - Master key stored in Android Keystore
 */
object SecurePreferences {

    private const val PREFS_FILE_NAME = "devtrack_secure_prefs"

    @Volatile
    private var instance: SharedPreferences? = null

    /**
     * Get encrypted SharedPreferences instance (singleton)
     */
    fun getInstance(context: Context): SharedPreferences {
        return instance ?: synchronized(this) {
            instance ?: createEncryptedPreferences(context).also { instance = it }
        }
    }

    private fun createEncryptedPreferences(context: Context): SharedPreferences {
        val masterKey = MasterKey.Builder(context)
            .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
            .build()

        return EncryptedSharedPreferences.create(
            context,
            PREFS_FILE_NAME,
            masterKey,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )
    }

    // Preference keys
    object Keys {
        const val DARK_MODE = "dark_mode"
    }

    // Default values
    object Defaults {
        const val DARK_MODE = false  // Default to light mode
    }
}
