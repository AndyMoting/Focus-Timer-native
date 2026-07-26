package com.focustimer.focus_timer.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.focustimer.focus_timer.FocusTimerApp
import com.focustimer.focus_timer.core.startOfDayMillis
import com.focustimer.focus_timer.data.FocusSession
import com.focustimer.focus_timer.data.FocusSessionRepository
import com.focustimer.focus_timer.data.TaskRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class HomeUiState(
    val todayFocusMs: Long = 0,
    val todayPomodoroCount: Int = 0,
    val activeTaskCount: Int = 0,
    val recentSessions: List<FocusSession> = emptyList()
)

class HomeViewModel(
    taskRepository: TaskRepository,
    sessionRepository: FocusSessionRepository
) : ViewModel() {

    private val startOfDay = startOfDayMillis()

    val uiState: StateFlow<HomeUiState> = combine(
        sessionRepository.getTodayFocusMs(startOfDay),
        sessionRepository.getTodayPomodoroCount(startOfDay),
        taskRepository.getActiveTaskCount(),
        sessionRepository.getTodaySessions(startOfDay)
    ) { focusMs, pomodoroCount, taskCount, sessions ->
        HomeUiState(
            todayFocusMs = focusMs,
            todayPomodoroCount = pomodoroCount,
            activeTaskCount = taskCount,
            recentSessions = sessions.take(5)
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), HomeUiState())

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val container = (this[APPLICATION_KEY] as FocusTimerApp).container
                HomeViewModel(container.taskRepository, container.sessionRepository)
            }
        }
    }
}
