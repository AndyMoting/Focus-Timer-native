package com.focustimer.focus_timer.ui.stats

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.focustimer.focus_timer.FocusTimerApp
import com.focustimer.focus_timer.data.FocusSessionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import java.util.Calendar

class StatsViewModel(
    private val sessionRepository: FocusSessionRepository
) : ViewModel() {

    val totalFocusMs: StateFlow<Long> = sessionRepository.getTotalFocusMs()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0L)

    private fun getWeeklyData(): Flow<Map<Int, Long>> {
        val calendar = Calendar.getInstance()
        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.DAY_OF_WEEK, calendar.firstDayOfWeek)
        val weekStart = calendar.timeInMillis

        return sessionRepository.getSessionsBetween(weekStart, System.currentTimeMillis())
            .map { sessions ->
                sessions.groupBy {
                    val cal = Calendar.getInstance()
                    cal.timeInMillis = it.startedAt
                    cal.get(Calendar.DAY_OF_WEEK)
                }.mapValues { (_, sessions) ->
                    sessions.sumOf { it.durationMs }
                }
            }
    }

    val weeklyData: StateFlow<Map<Int, Long>> = getWeeklyData()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val container = (this[APPLICATION_KEY] as FocusTimerApp).container
                StatsViewModel(container.sessionRepository)
            }
        }
    }
}
