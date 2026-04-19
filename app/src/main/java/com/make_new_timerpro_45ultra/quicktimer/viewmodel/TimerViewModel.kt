package com.make_new_timerpro_45ultra.quicktimer.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.make_new_timerpro_45ultra.quicktimer.data.TimerDatabase
import com.make_new_timerpro_45ultra.quicktimer.data.TimerItem
import com.make_new_timerpro_45ultra.quicktimer.repository.TimerRepository
import kotlinx.coroutines.launch

class TimerViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: TimerRepository
    val activeTimers: LiveData<List<TimerItem>>
    val historyTimers: LiveData<List<TimerItem>>
    val allTimers: LiveData<List<TimerItem>>

    init {
        val timerDao = TimerDatabase.getDatabase(application).timerDao()
        repository = TimerRepository(timerDao)
        activeTimers = repository.activeTimers.asLiveData()
        historyTimers = repository.historyTimers.asLiveData()
        allTimers = repository.allTimers.asLiveData()
    }

    fun insert(timer: TimerItem) = viewModelScope.launch {
        repository.insert(timer)
    }

    fun update(timer: TimerItem) = viewModelScope.launch {
        repository.update(timer)
    }

    fun delete(timer: TimerItem) = viewModelScope.launch {
        repository.delete(timer)
    }

    fun getTimerById(id: Int): LiveData<TimerItem?> {
        return repository.getTimerById(id).asLiveData()
    }

    fun deleteAll() = viewModelScope.launch {
        repository.deleteAll()
    }
}
