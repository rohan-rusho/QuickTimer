package com.make_new_timerpro_45ultra.quicktimer.ui.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.make_new_timerpro_45ultra.quicktimer.MainActivity
import com.make_new_timerpro_45ultra.quicktimer.databinding.FragmentSettingsBinding
import com.make_new_timerpro_45ultra.quicktimer.viewmodel.TimerViewModel

class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TimerViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnBack.setOnClickListener {
            (activity as? MainActivity)?.openDrawer()
        }

        binding.btnResetAll.setOnClickListener {
            showResetConfirmationDialog()
        }

        binding.sliderIntensity.addOnChangeListener { _, value, _ ->
            binding.tvIntensityValue.text = "${value.toInt()}%"
        }

        val prefs = requireContext().getSharedPreferences("QuickTimerPrefs", android.content.Context.MODE_PRIVATE)
        
        binding.switchSound.isChecked = prefs.getBoolean("timer_sound", true)
        binding.switchVibration.isChecked = prefs.getBoolean("timer_vibration", true)

        binding.switchSound.setOnCheckedChangeListener { _, isChecked ->
            prefs.edit().putBoolean("timer_sound", isChecked).apply()
        }

        binding.switchVibration.setOnCheckedChangeListener { _, isChecked ->
            prefs.edit().putBoolean("timer_vibration", isChecked).apply()
        }
    }

    private fun showResetConfirmationDialog() {
        androidx.appcompat.app.AlertDialog.Builder(requireContext())
            .setTitle("Are you sure?")
            .setMessage("This will delete all timers and history. This action cannot be undone.")
            .setPositiveButton("Delete") { _, _ ->
                viewModel.deleteAll()
                android.widget.Toast.makeText(context, "All Timers Reset", android.widget.Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null)
            .show()
            .apply {
                getButton(androidx.appcompat.app.AlertDialog.BUTTON_POSITIVE)
                    ?.setTextColor(androidx.core.content.ContextCompat.getColor(requireContext(), com.make_new_timerpro_45ultra.quicktimer.R.color.danger_red))
            }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
