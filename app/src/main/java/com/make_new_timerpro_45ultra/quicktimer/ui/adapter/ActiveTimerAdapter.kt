package com.make_new_timerpro_45ultra.quicktimer.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.make_new_timerpro_45ultra.quicktimer.data.TimerItem
import com.make_new_timerpro_45ultra.quicktimer.databinding.ItemActiveTimerBinding

class ActiveTimerAdapter(
    private val onPauseClick: (TimerItem) -> Unit,
    private val onStopClick: (TimerItem) -> Unit,
    private val onItemClick: (TimerItem) -> Unit
) : ListAdapter<TimerItem, ActiveTimerAdapter.TimerViewHolder>(TimerDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TimerViewHolder {
        val binding = ItemActiveTimerBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TimerViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TimerViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class TimerViewHolder(private val binding: ItemActiveTimerBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(timer: TimerItem) {
            binding.tvTimerName.text = timer.name
            binding.tvCountdown.text = formatTime(timer.remainingTime)
            binding.progressBar.progress = ((timer.remainingTime.toDouble() / timer.totalDuration) * 100).toInt()
            
            if (timer.isRunning) {
                binding.tvStatus.text = "Running"
                binding.tvStatus.setCompoundDrawablesWithIntrinsicBounds(android.R.drawable.presence_online, 0, 0, 0)
                binding.btnPause.setImageResource(com.make_new_timerpro_45ultra.quicktimer.R.drawable.ic_pause)
            } else {
                binding.tvStatus.text = "Paused"
                binding.tvStatus.setCompoundDrawablesWithIntrinsicBounds(android.R.drawable.presence_invisible, 0, 0, 0)
                binding.btnPause.setImageResource(android.R.drawable.ic_media_play)
            }
            
            if (timer.startTime == 0L) {
                binding.tvStartTime.visibility = android.view.View.INVISIBLE
                binding.tvEndTime.visibility = android.view.View.INVISIBLE
            } else {
                binding.tvStartTime.visibility = android.view.View.VISIBLE
                binding.tvEndTime.visibility = android.view.View.VISIBLE
                // You could format the actual time here if needed
            }

            binding.btnPause.setOnClickListener { onPauseClick(timer) }
            binding.btnStop.setOnClickListener { onStopClick(timer) }
            binding.root.setOnClickListener { onItemClick(timer) }
            
            // Fix click overlap
            binding.btnPause.isFocusable = true
            binding.btnPause.isClickable = true
            binding.btnStop.isFocusable = true
            binding.btnStop.isClickable = true
        }

        private fun formatTime(millis: Long): String {
            val totalSeconds = millis / 1000
            val minutes = totalSeconds / 60
            val seconds = totalSeconds % 60
            return String.format("%02d:%02d", minutes, seconds)
        }
    }

    class TimerDiffCallback : DiffUtil.ItemCallback<TimerItem>() {
        override fun areItemsTheSame(oldItem: TimerItem, newItem: TimerItem): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: TimerItem, newItem: TimerItem): Boolean = oldItem == newItem
    }
}
