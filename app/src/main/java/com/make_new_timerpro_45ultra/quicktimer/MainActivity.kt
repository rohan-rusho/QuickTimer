package com.make_new_timerpro_45ultra.quicktimer

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.GravityCompat
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import androidx.viewpager2.widget.ViewPager2
import com.make_new_timerpro_45ultra.quicktimer.ui.MainPagerAdapter
import com.make_new_timerpro_45ultra.quicktimer.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Force Light Mode
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupViewPager()

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController

        binding.navView.setupWithNavController(navController)
        
        // Handle Exit button in Nav Header
        val headerView = binding.navView.getHeaderView(0)
        headerView.findViewById<View>(R.id.btn_exit_app)?.setOnClickListener {
            finishAffinity()
        }

        setupCustomBottomNav()

        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
                R.id.dashboardFragment, R.id.timerListFragment, R.id.historyFragment, R.id.settingsFragment -> {
                    binding.bottomNavContainer.visibility = View.VISIBLE
                    binding.mainViewPager.visibility = View.VISIBLE
                    findViewById<View>(R.id.nav_host_fragment).visibility = View.GONE
                    
                    val index = when(destination.id) {
                        R.id.dashboardFragment -> 0
                        R.id.timerListFragment -> 1
                        R.id.historyFragment -> 2
                        R.id.settingsFragment -> 3
                        else -> 0
                    }
                    if (binding.mainViewPager.currentItem != index) {
                        binding.mainViewPager.setCurrentItem(index, false)
                    }
                    updateBottomNavUI(destination.id)
                }
                else -> {
                    binding.bottomNavContainer.visibility = View.GONE
                    binding.mainViewPager.visibility = View.GONE
                    findViewById<View>(R.id.nav_host_fragment).visibility = View.VISIBLE
                }
            }
        }
    }

    private fun setupViewPager() {
        val adapter = MainPagerAdapter(this)
        binding.mainViewPager.adapter = adapter
        
        binding.mainViewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                val destinationId = when (position) {
                    0 -> R.id.dashboardFragment
                    1 -> R.id.timerListFragment
                    2 -> R.id.historyFragment
                    3 -> R.id.settingsFragment
                    else -> R.id.dashboardFragment
                }
                updateBottomNavUI(destinationId)
                // Optionally update NavController state without triggering listener loop
                if (navController.currentDestination?.id != destinationId) {
                    // We don't necessarily want to navigate() here as it might add to backstack
                    // But we want the drawer/title to stay in sync if they use NavController
                }
            }
        })
    }

    private fun setupCustomBottomNav() {
        binding.navDashboard.setOnClickListener { binding.mainViewPager.currentItem = 0 }
        binding.navTimer.setOnClickListener { binding.mainViewPager.currentItem = 1 }
        binding.navHistory.setOnClickListener { binding.mainViewPager.currentItem = 2 }
        binding.navSettings.setOnClickListener { binding.mainViewPager.currentItem = 3 }
    }

    private fun updateBottomNavUI(destinationId: Int) {
        // Reset all
        binding.navDashboard.isSelected = false
        binding.navTimer.isSelected = false
        binding.navHistory.isSelected = false
        binding.navSettings.isSelected = false
        
        binding.tvDashboard.visibility = View.GONE
        binding.tvTimer.visibility = View.GONE
        binding.tvHistory.visibility = View.GONE
        binding.tvSettings.visibility = View.GONE

        // Set active
        when (destinationId) {
            R.id.dashboardFragment -> {
                binding.navDashboard.isSelected = true
                binding.tvDashboard.visibility = View.VISIBLE
            }
            R.id.timerListFragment -> {
                binding.navTimer.isSelected = true
                binding.tvTimer.visibility = View.VISIBLE
            }
            R.id.historyFragment -> {
                binding.navHistory.isSelected = true
                binding.tvHistory.visibility = View.VISIBLE
            }
            R.id.settingsFragment -> {
                binding.navSettings.isSelected = true
                binding.tvSettings.visibility = View.VISIBLE
            }
        }
    }

    fun openDrawer() {
        binding.drawerLayout.openDrawer(GravityCompat.START)
    }
}
