package com.sample.devtrack2.ui.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.content.edit
import androidx.fragment.app.Fragment
import com.sample.devtrack2.R
import com.sample.devtrack2.databinding.FragmentSettingsBinding
import com.sample.devtrack2.utils.SecurePreferences

/**
 * SettingsFragment - User preferences screen
 *
 * Features:
 * - Dark/Light mode toggle with encrypted storage
 * - Uses EncryptedSharedPreferences for secure preference storage
 */
class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupThemeSwitch()
    }

    private fun setupThemeSwitch() {
        // Use encrypted SharedPreferences for secure storage
        val securePrefs = SecurePreferences.getInstance(requireContext())
        val isDarkMode = securePrefs.getBoolean(
            SecurePreferences.Keys.DARK_MODE,
            SecurePreferences.Defaults.DARK_MODE
        )

        binding.switchDarkMode.isChecked = isDarkMode
        updateThemeText(isDarkMode)

        binding.switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            // Save preference securely
            securePrefs.edit { putBoolean(SecurePreferences.Keys.DARK_MODE, isChecked) }
            updateThemeText(isChecked)

            // Apply theme change
            val mode = if (isChecked) {
                AppCompatDelegate.MODE_NIGHT_YES
            } else {
                AppCompatDelegate.MODE_NIGHT_NO
            }
            AppCompatDelegate.setDefaultNightMode(mode)
        }
    }

    private fun updateThemeText(isDarkMode: Boolean) {
        binding.tvThemeStatus.text = if (isDarkMode) {
            getString(R.string.dark_mode_enabled)
        } else {
            getString(R.string.light_mode_enabled)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
