package com.make_new_timerpro_45ultra.quicktimer.ui

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.make_new_timerpro_45ultra.quicktimer.ui.dashboard.DashboardFragment
import com.make_new_timerpro_45ultra.quicktimer.ui.history.HistoryFragment
import com.make_new_timerpro_45ultra.quicktimer.ui.settings.SettingsFragment
import com.make_new_timerpro_45ultra.quicktimer.ui.timer.TimerListFragment

class MainPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {
    override fun getItemCount(): Int = 4

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> DashboardFragment()
            1 -> TimerListFragment()
            2 -> HistoryFragment()
            3 -> SettingsFragment()
            else -> DashboardFragment()
        }
    }
}