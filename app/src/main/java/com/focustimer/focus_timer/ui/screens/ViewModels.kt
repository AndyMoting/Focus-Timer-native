package com.focustimer.focus_timer.ui.screens

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.focustimer.focus_timer.data.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class HomeUiState(
    val todayFocusMs: Long = 0,
    val todayPomodoroCount: Int = 0,
    val activeTaskCount: Int = 0,
    val recentSessions: List<FocusSession> = emptyList()
)

class HomeViewModel(application: Application) : AndroidViewModel(application) {
    private val taskRepo = TaskRepository(application)
    private val sessionRepo = FocusSessionRepository(application)

    private val startOfDay = getStartOfDay()

    val uiState: StateFlow<HomeUiState> = combine(
        sessionRepo.getTodayFocusMs(startOfDay),
        sessionRepo.getTodayPomodoroCount(startOfDay),
        taskRepo.getActiveTaskCount(),
        sessionRepo.getTodaySessions(startOfDay)
    ) { focusMs, pomodoroCount, taskCount, sessions ->
        HomeUiState(
            todayFocusMs = focusMs,
            todayPomodoroCount = pomodoroCount,
            activeTaskCount = taskCount,
            recentSessions = sessions.take(5)
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), HomeUiState())
}

class TasksViewModel(application: Application) : AndroidViewModel(application) {
    private val taskRepo = TaskRepository(application)

    val activeTasks: StateFlow<List<Task>> = taskRepo.getActiveTasks()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val completedTasks: StateFlow<List<Task>> = taskRepo.getCompletedTasks()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun createTask(title: String) {
        viewModelScope.launch {
            if (title.isNotBlank()) {
                taskRepo.createTask(title.trim())
            }
        }
    }

    fun toggleComplete(task: Task) {
        viewModelScope.launch {
            taskRepo.toggleComplete(task)
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            taskRepo.deleteTask(task)
        }
    }
}

class StatsViewModel(application: Application) : AndroidViewModel(application) {
    private val sessionRepo = FocusSessionRepository(application)

    val totalFocusMs: StateFlow<Long> = sessionRepo.getTotalFocusMs()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0L)

    private fun getWeeklyData(): Flow<Map<Int, Long>> {
        val calendar = java.util.Calendar.getInstance()
        calendar.set(java.util.Calendar.HOUR_OF_DAY, 0)
        calendar.set(java.util.Calendar.MINUTE, 0)
        calendar.set(java.util.Calendar.SECOND, 0)
        calendar.set(java.util.Calendar.DAY_OF_WEEK, calendar.firstDayOfWeek)
        val weekStart = calendar.timeInMillis

        return sessionRepo.getSessionsBetween(weekStart, System.currentTimeMillis())
            .map { sessions ->
                sessions.groupBy {
                    val cal = java.util.Calendar.getInstance()
                    cal.timeInMillis = it.startedAt
                    cal.get(java.util.Calendar.DAY_OF_WEEK)
                }.mapValues { (_, sessions) ->
                    sessions.sumOf { it.durationMs }
                }
            }
    }

    val weeklyData: StateFlow<Map<Int, Long>> = getWeeklyData()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())
}

private fun getStartOfDay(): Long {
    val calendar = java.util.Calendar.getInstance()
    calendar.set(java.util.Calendar.HOUR_OF_DAY, 0)
    calendar.set(java.util.Calendar.MINUTE, 0)
    calendar.set(java.util.Calendar.SECOND, 0)
    calendar.set(java.util.Calendar.MILLISECOND, 0)
    return calendar.timeInMillis
}
