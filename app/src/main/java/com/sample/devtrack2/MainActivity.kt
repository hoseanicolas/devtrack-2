package com.sample.devtrack2

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.NavOptions
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.sample.devtrack2.databinding.ActivityMainBinding
import dagger.hilt.android.AndroidEntryPoint

/**
 * MainActivity - Main screen with bottom navigation
 *
 * Note: Theme is applied by SplashActivity before navigating here
 */
@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController

    // Top-level destinations (bottom nav items)
    private val topLevelDestinations = setOf(
        R.id.homeFragment,
        R.id.searchFragment,
        R.id.favoriteFragment,
        R.id.settingsFragment
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupNavigation()
    }

    private fun setupNavigation() {
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController

        // Setup bottom navigation with nav controller
        binding.bottomNavigation.setupWithNavController(navController)

        // Custom listener to handle navigation properly
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            if (item.itemId == navController.currentDestination?.id) {
                // Same tab pressed - pop to start destination to reset view
                popToTabStart(item.itemId)
                true
            } else {
                // Different tab pressed - navigate with proper back stack handling
                navigateToTab(item.itemId)
            }
        }

        // Handle re-selection (same tab pressed again)
        binding.bottomNavigation.setOnItemReselectedListener { item ->
            // Pop to start destination to reset view
            popToTabStart(item.itemId)
        }

        // Update bottom nav visibility and selection based on destination
        navController.addOnDestinationChangedListener { _, destination, _ ->
            // Check if this is a top-level destination (show navbar) or detail screen (hide navbar)
            val isTopLevel = destination.id in topLevelDestinations ||
                    destination.label == getString(R.string.favorite)

            if (isTopLevel) {
                // Top-level destination - show bottom nav and update selection
                binding.bottomNavigation.visibility = View.VISIBLE
                binding.bottomNavigation.menu.findItem(destination.id)?.isChecked = true
            } else {
                // Detail or other screens - hide bottom nav for clean look
                binding.bottomNavigation.visibility = View.GONE
            }
        }
    }

    /**
     * Navigate to a tab with proper back stack handling.
     * Pops all fragments above the start destination before navigating.
     */
    private fun navigateToTab(destinationId: Int): Boolean {
        return try {
            val navOptions = NavOptions.Builder()
                .setPopUpTo(navController.graph.startDestinationId, inclusive = false, saveState = true)
                .setLaunchSingleTop(true)
                .setRestoreState(true)
                .build()

            navController.navigate(destinationId, null, navOptions)
            true
        } catch (e: IllegalArgumentException) {
            false
        }
    }

    /**
     * Pop back stack to show the start/default view of the current tab.
     */
    private fun popToTabStart(destinationId: Int) {
        // Pop to the tab's destination, clearing any detail fragments
        val popped = navController.popBackStack(destinationId, inclusive = false)

        if (!popped) {
            // If can't pop (already at start), navigate fresh to reset state
            try {
                val navOptions = NavOptions.Builder()
                    .setPopUpTo(destinationId, inclusive = true)
                    .setLaunchSingleTop(true)
                    .build()

                navController.navigate(destinationId, null, navOptions)
            } catch (e: IllegalArgumentException) {
                // Destination not found, ignore
            }
        }
    }
}
