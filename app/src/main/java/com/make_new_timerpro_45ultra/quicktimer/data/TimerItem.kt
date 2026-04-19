package com.make_new_timerpro_45ultra.quicktimer.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "timers")
data class TimerItem(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val totalDuration: Long, // in milliseconds
    var remainingTime: Long, // in milliseconds
    var isRunning: Boolean = false,
    var startTime: Long = 0,
    var endTime: Long = 0,
    val isCompleted: Boolean = false,
    val status: String = "Ready", // Ready, Running, Paused, Completed, Stopped
    val createdAt: Long = System.currentTimeMillis()
)
