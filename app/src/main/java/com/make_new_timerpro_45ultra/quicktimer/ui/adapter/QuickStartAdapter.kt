package com.make_new_timerpro_45ultra.quicktimer.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.make_new_timerpro_45ultra.quicktimer.data.TimerItem
import com.make_new_timerpro_45ultra.quicktimer.databinding.ItemQuickStartBinding

class QuickStartAdapter(
    private var items: List<TimerItem>,
    private val onItemClick: (TimerItem) -> Unit
) : RecyclerView.Adapter<QuickStartAdapter.ViewHolder>() {

    private var fullList = items.toList()

    fun updateData(newList: List<TimerItem>) {
        fullList = newList
        items = fullList
        notifyDataSetChanged()
    }

    fun filter(query: String) {
        items = if (query.isEmpty()) {
            fullList
        } else {
            fullList.filter { it.name.contains(query, ignoreCase = true) }
        }
        notifyDataSetChanged()
    }

    inner class ViewHolder(private val binding: ItemQuickStartBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: TimerItem) {
            binding.tvName.text = item.name
            binding.tvDuration.text = formatTime(item.totalDuration)
            binding.tvBadge.text = if (item.isRunning) "Active" else "Ready"
            binding.root.setOnClickListener { onItemClick(item) }
        }

        private fun formatTime(millis: Long): String {
            val totalSeconds = millis / 1000
            val minutes = totalSeconds / 60
            val seconds = totalSeconds % 60
            return String.format("%02dm %02ds", minutes, seconds)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemQuickStartBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}
