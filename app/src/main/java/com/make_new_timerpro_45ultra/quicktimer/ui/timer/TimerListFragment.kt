package com.make_new_timerpro_45ultra.quicktimer.ui.timer

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.make_new_timerpro_45ultra.quicktimer.R
import com.make_new_timerpro_45ultra.quicktimer.data.TimerItem
import com.make_new_timerpro_45ultra.quicktimer.databinding.FragmentTimerListBinding
import com.make_new_timerpro_45ultra.quicktimer.ui.adapter.QuickStartAdapter
import com.make_new_timerpro_45ultra.quicktimer.viewmodel.TimerViewModel

class TimerListFragment : Fragment() {

    private var _binding: FragmentTimerListBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TimerViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTimerListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnBack.setOnClickListener {
            findNavController().navigateUp()
        }

        // Mock data for quick start or you can load from DB
        val quickStartItems = listOf(
            TimerItem(name = "Coffee Brew", totalDuration = 240000, remainingTime = 240000),
            TimerItem(name = "HIIT Intervals", totalDuration = 2700000, remainingTime = 2700000),
            TimerItem(name = "Boiled Eggs", totalDuration = 420000, remainingTime = 420000),
            TimerItem(name = "Focus Session", totalDuration = 1500000, remainingTime = 1500000)
        )

        val adapter = QuickStartAdapter(quickStartItems) { timer ->
            viewModel.insert(timer)
            findNavController().navigate(R.id.dashboardFragment)
        }

        viewModel.allTimers.observe(viewLifecycleOwner) { timers ->
            // Filter to show "ready" or template timers if needed, 
            // but here we show all as templates for Quick Start
            adapter.updateData(timers)
        }

        binding.rvQuickStart.layoutManager = LinearLayoutManager(context)
        binding.rvQuickStart.adapter = adapter

        binding.btnSearch.setOnClickListener {
            binding.searchPanel.visibility = View.VISIBLE
            binding.etSearch.requestFocus()
        }

        binding.btnCloseSearch.setOnClickListener {
            binding.etSearch.setText("")
            binding.searchPanel.visibility = View.GONE
            adapter.filter("")
        }

        binding.etSearch.addTextChangedListener(object : android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                adapter.filter(s.toString())
            }
            override fun afterTextChanged(s: android.text.Editable?) {}
        })

        binding.cvCreateNew.setOnClickListener {
            findNavController().navigate(R.id.action_timerListFragment_to_createTimerFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
