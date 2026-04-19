package com.make_new_timerpro_45ultra.quicktimer.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface TimerDao {
    @Query("SELECT * FROM timers WHERE isCompleted = 0 ORDER BY createdAt DESC")
    fun getActiveTimers(): Flow<List<TimerItem>>

    @Query("SELECT * FROM timers WHERE isCompleted = 1 ORDER BY createdAt DESC")
    fun getHistoryTimers(): Flow<List<TimerItem>>

    @Query("SELECT * FROM timers WHERE id = :id")
    fun getTimerById(id: Int): Flow<TimerItem?>

    @Query("SELECT * FROM timers ORDER BY createdAt DESC")
    fun getAllTimers(): Flow<List<TimerItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTimer(timer: TimerItem): Long

    @Update
    suspend fun updateTimer(timer: TimerItem)

    @Delete
    suspend fun deleteTimer(timer: TimerItem)

    @Query("SELECT * FROM timers WHERE isRunning = 1")
    suspend fun getAllRunningTimers(): List<TimerItem>

    @Query("DELETE FROM timers")
    suspend fun deleteAll()
}
