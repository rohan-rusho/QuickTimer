package com.make_new_timerpro_45ultra.quicktimer.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.make_new_timerpro_45ultra.quicktimer.data.TimerItem
import com.make_new_timerpro_45ultra.quicktimer.databinding.ItemHistoryBinding
import java.text.SimpleDateFormat
import java.util.*

class HistoryAdapter : ListAdapter<TimerItem, HistoryAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemHistoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(private val binding: ItemHistoryBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: TimerItem) {
            binding.tvName.text = item.name
            binding.tvDuration.text = formatDuration(item.totalDuration)
            binding.tvCompletionTime.text = formatTime(item.endTime)
            binding.tvStatus.text = item.status
            
            val statusColor = if (item.status == "Completed") {
                androidx.core.content.ContextCompat.getColor(binding.root.context, com.make_new_timerpro_45ultra.quicktimer.R.color.primary_green)
            } else {
                androidx.core.content.ContextCompat.getColor(binding.root.context, com.make_new_timerpro_45ultra.quicktimer.R.color.danger_red)
            }
            binding.tvStatus.setTextColor(statusColor)
        }

        private fun formatDuration(millis: Long): String {
            val totalSeconds = millis / 1000
            val minutes = totalSeconds / 60
            val seconds = totalSeconds % 60
            return String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds)
        }

        private fun formatTime(time: Long): String {
            val sdf = SimpleDateFormat("hh:mm a", Locale.getDefault())
            return sdf.format(Date(time))
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<TimerItem>() {
        override fun areItemsTheSame(oldItem: TimerItem, newItem: TimerItem): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: TimerItem, newItem: TimerItem): Boolean = oldItem == newItem
    }
}
