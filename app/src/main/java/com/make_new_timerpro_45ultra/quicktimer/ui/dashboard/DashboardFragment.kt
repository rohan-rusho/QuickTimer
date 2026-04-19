package com.make_new_timerpro_45ultra.quicktimer.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.make_new_timerpro_45ultra.quicktimer.MainActivity
import com.make_new_timerpro_45ultra.quicktimer.R
import com.make_new_timerpro_45ultra.quicktimer.databinding.FragmentDashboardBinding
import com.make_new_timerpro_45ultra.quicktimer.ui.adapter.ActiveTimerAdapter
import com.make_new_timerpro_45ultra.quicktimer.viewmodel.TimerViewModel

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TimerViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnMenu.setOnClickListener {
            (activity as? MainActivity)?.openDrawer()
        }

        val adapter = ActiveTimerAdapter(
            onPauseClick = { timer ->
                val newIsRunning = !timer.isRunning
                val updatedTimer = timer.copy(isRunning = newIsRunning)
                viewModel.update(updatedTimer)
                
                if (newIsRunning) {
                    startTimerService()
                }
            },
            onStopClick = { timer ->
                val updated = timer.copy(
                    isRunning = false,
                    isCompleted = true,
                    status = "Stopped"
                )
                viewModel.update(updated)
            },
            onItemClick = { timer ->
                val action = DashboardFragmentDirections.actionDashboardFragmentToTimerDetailFragment(timer.id)
                findNavController().navigate(action)
            }
        )

        binding.rvActiveTimers.layoutManager = LinearLayoutManager(context)
        binding.rvActiveTimers.adapter = adapter

        viewModel.activeTimers.observe(viewLifecycleOwner) { timers ->
            adapter.submitList(timers)
        }

        binding.fabAddTimer.setOnClickListener {
            findNavController().navigate(R.id.action_dashboardFragment_to_createTimerFragment)
        }

        binding.btnSuggestQuickStart.setOnClickListener {
            findNavController().navigate(R.id.action_dashboardFragment_to_createTimerFragment)
        }
    }

    private fun startTimerService() {
        val intent = android.content.Intent(requireContext(), com.make_new_timerpro_45ultra.quicktimer.service.TimerService::class.java)
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            requireContext().startForegroundService(intent)
        } else {
            requireContext().startService(intent)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
