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
import com.make_new_timerpro_45ultra.quicktimer.databinding.FragmentTimerDetailBinding
import com.make_new_timerpro_45ultra.quicktimer.viewmodel.TimerViewModel
import java.util.*

class TimerDetailFragment : Fragment() {

    private var _binding: FragmentTimerDetailBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TimerViewModel by viewModels()
    private val args: TimerDetailFragmentArgs by navArgs()
    private var currentTimer: TimerItem? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTimerDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnBack.setOnClickListener {
            findNavController().navigateUp()
        }

        viewModel.getTimerById(args.timerId).observe(viewLifecycleOwner) { timer ->
            timer?.let {
                currentTimer = it
                binding.tvTimerName.text = it.name
                
                if (it.isCompleted && it.remainingTime <= 0) {
                    binding.countdownContainer.visibility = View.GONE
                    binding.layoutCompletion.visibility = View.VISIBLE
                    binding.tvOvertime.text = formatOvertime(it.remainingTime)
                    binding.circularProgress.progress = 100
                } else {
                    binding.countdownContainer.visibility = View.VISIBLE
                    binding.layoutCompletion.visibility = View.GONE
                    binding.tvCountdown.text = formatTime(it.remainingTime)
                    binding.circularProgress.progress = ((it.remainingTime.toDouble() / it.totalDuration) * 100).toInt()
                }
                
                binding.btnPlayPause.setImageResource(
                    if (it.isRunning && !it.isCompleted) com.make_new_timerpro_45ultra.quicktimer.R.drawable.ic_pause
                    else android.R.drawable.ic_media_play
                )
            }
        }

        binding.btnPlayPause.setOnClickListener {
            currentTimer?.let {
                val newIsRunning = !it.isRunning
                val updated = it.copy(isRunning = newIsRunning)
                viewModel.update(updated)
                
                if (newIsRunning) {
                    val intent = android.content.Intent(requireContext(), com.make_new_timerpro_45ultra.quicktimer.service.TimerService::class.java)
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                        requireContext().startForegroundService(intent)
                    } else {
                        requireContext().startService(intent)
                    }
                }
            }
        }

        binding.btnStop.setOnClickListener {
            currentTimer?.let {
                val updated = it.copy(
                    isRunning = false,
                    isCompleted = true,
                    status = "Stopped",
                    remainingTime = it.remainingTime // Keep current remaining time
                )
                viewModel.update(updated)
                findNavController().navigateUp()
            }
        }

        binding.btnReset.setOnClickListener {
            currentTimer?.let {
                val updated = it.copy(remainingTime = it.totalDuration, isRunning = false)
                viewModel.update(updated)
            }
        }

        binding.btnEdit.setOnClickListener {
            val action = TimerDetailFragmentDirections.actionTimerDetailFragmentToEditTimerFragment(args.timerId)
            findNavController().navigate(action)
        }

        binding.btnDelete.setOnClickListener {
            currentTimer?.let { timer ->
                androidx.appcompat.app.AlertDialog.Builder(requireContext())
                    .setTitle("Delete Timer")
                    .setMessage("Are you sure you want to delete this timer?")
                    .setPositiveButton("Delete") { _, _ ->
                        viewModel.delete(timer)
                        findNavController().navigateUp()
                    }
                    .setNegativeButton("Cancel", null)
                    .show()
            }
        }

        binding.ivMore.setOnClickListener {
            showPopupMenu(it)
        }
    }

    private fun showPopupMenu(view: View) {
        val popup = androidx.appcompat.widget.PopupMenu(requireContext(), view)
        popup.menuInflater.inflate(com.make_new_timerpro_45ultra.quicktimer.R.menu.timer_detail_menu, popup.menu)
        popup.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                com.make_new_timerpro_45ultra.quicktimer.R.id.action_edit -> {
                    val action = TimerDetailFragmentDirections.actionTimerDetailFragmentToEditTimerFragment(args.timerId)
                    findNavController().navigate(action)
                    true
                }
                com.make_new_timerpro_45ultra.quicktimer.R.id.action_delete -> {
                    currentTimer?.let {
                        val updated = it.copy(
                            isRunning = false,
                            isCompleted = true,
                            status = "Stopped"
                        )
                        viewModel.update(updated)
                    }
                    findNavController().navigateUp()
                    true
                }
                else -> false
            }
        }
        popup.show()
    }

    private fun formatTime(millis: Long): String {
        val totalSeconds = Math.abs(millis) / 1000
        val minutes = totalSeconds / 60
        val seconds = totalSeconds % 60
        return String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds)
    }

    private fun formatOvertime(millis: Long): String {
        val totalSeconds = Math.abs(millis) / 1000
        val minutes = totalSeconds / 60
        val seconds = totalSeconds % 60
        return String.format(Locale.getDefault(), "+%02d:%02d", minutes, seconds)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
