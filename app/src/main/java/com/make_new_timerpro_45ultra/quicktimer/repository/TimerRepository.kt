package com.make_new_timerpro_45ultra.quicktimer.repository

import com.make_new_timerpro_45ultra.quicktimer.data.TimerDao
import com.make_new_timerpro_45ultra.quicktimer.data.TimerItem
import kotlinx.coroutines.flow.Flow

class TimerRepository(private val timerDao: TimerDao) {

    val activeTimers: Flow<List<TimerItem>> = timerDao.getActiveTimers()
    val historyTimers: Flow<List<TimerItem>> = timerDao.getHistoryTimers()
    val allTimers: Flow<List<TimerItem>> = timerDao.getAllTimers()

    suspend fun insert(timer: TimerItem): Long = timerDao.insertTimer(timer)

    suspend fun update(timer: TimerItem) = timerDao.updateTimer(timer)

    suspend fun delete(timer: TimerItem) = timerDao.deleteTimer(timer)

    fun getTimerById(id: Int): Flow<TimerItem?> = timerDao.getTimerById(id)

    suspend fun deleteAll() = timerDao.deleteAll()
}
