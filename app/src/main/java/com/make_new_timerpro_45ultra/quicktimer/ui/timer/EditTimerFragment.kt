package com.make_new_timerpro_45ultra.quicktimer.ui.timer

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.make_new_timerpro_45ultra.quicktimer.data.TimerItem
import com.make_new_timerpro_45ultra.quicktimer.databinding.FragmentCreateTimerBinding
import com.make_new_timerpro_45ultra.quicktimer.viewmodel.TimerViewModel

class EditTimerFragment : Fragment() {

    private var _binding: FragmentCreateTimerBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TimerViewModel by viewModels()
    private val args: EditTimerFragmentArgs by navArgs()
    private var currentTimer: TimerItem? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCreateTimerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.tvTitle.text = "Edit Timer"
        binding.btnStartTimer.text = "Update Timer"
        binding.btnSaveTimer.visibility = View.GONE

        viewModel.getTimerById(args.timerId).observe(viewLifecycleOwner) { timer ->
            timer?.let {
                currentTimer = it
                binding.etTimerName.setText(it.name)
                
                val totalSeconds = it.totalDuration / 1000
                val h = totalSeconds / 3600
                val m = (totalSeconds % 3600) / 60
                val s = totalSeconds % 60
                
                binding.etHours.setText(String.format("%02d", h))
                binding.etMinutes.setText(String.format("%02d", m))
                binding.etSeconds.setText(String.format("%02d", s))
            }
        }

        binding.btnBack.setOnClickListener {
            findNavController().navigateUp()
        }

        binding.btnStartTimer.setOnClickListener {
            val name = binding.etTimerName.text.toString()
            val h = binding.etHours.text.toString().toLongOrNull() ?: 0L
            val m = binding.etMinutes.text.toString().toLongOrNull() ?: 0L
            val s = binding.etSeconds.text.toString().toLongOrNull() ?: 0L
            
            val totalMillis = (h * 3600 + m * 60 + s) * 1000
            
            currentTimer?.let {
                val updated = it.copy(
                    name = name,
                    totalDuration = totalMillis,
                    remainingTime = totalMillis
                )
                viewModel.update(updated)
                findNavController().navigateUp()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
