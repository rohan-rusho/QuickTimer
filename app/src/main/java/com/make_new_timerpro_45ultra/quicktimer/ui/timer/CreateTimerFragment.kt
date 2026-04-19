package com.make_new_timerpro_45ultra.quicktimer.ui.timer

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.make_new_timerpro_45ultra.quicktimer.data.TimerItem
import com.make_new_timerpro_45ultra.quicktimer.databinding.FragmentCreateTimerBinding
import com.make_new_timerpro_45ultra.quicktimer.viewmodel.TimerViewModel

class CreateTimerFragment : Fragment() {

    private var _binding: FragmentCreateTimerBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TimerViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCreateTimerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnBack.setOnClickListener {
            findNavController().navigateUp()
        }

        binding.btnStartTimer.setOnClickListener {
            val timer = createTimerFromInput(isRunning = true)
            if (timer != null) {
                viewModel.insert(timer)
                findNavController().navigateUp()
            }
        }

        binding.btnSaveTimer.setOnClickListener {
            val timer = createTimerFromInput(isRunning = false)
            if (timer != null) {
                viewModel.insert(timer)
                findNavController().navigateUp()
            }
        }

        binding.btnCancel.setOnClickListener {
            findNavController().navigateUp()
        }
    }

    private fun createTimerFromInput(isRunning: Boolean): TimerItem? {
        val name = binding.etTimerName.text.toString()
        val h = binding.etHours.text.toString().toLongOrNull() ?: 0L
        val m = binding.etMinutes.text.toString().toLongOrNull() ?: 0L
        val s = binding.etSeconds.text.toString().toLongOrNull() ?: 0L
        
        val totalMillis = (h * 3600 + m * 60 + s) * 1000
        if (totalMillis <= 0 || name.isEmpty()) return null

        return TimerItem(
            name = name,
            totalDuration = totalMillis,
            remainingTime = totalMillis,
            isRunning = isRunning,
            startTime = if (isRunning) System.currentTimeMillis() else 0,
            endTime = if (isRunning) System.currentTimeMillis() + totalMillis else 0
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
