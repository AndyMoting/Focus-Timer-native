package com.focustimer.focus_timer.di

import android.content.Context
import com.focustimer.focus_timer.data.AppDatabase
import com.focustimer.focus_timer.data.FocusSessionRepository
import com.focustimer.focus_timer.data.TaskRepository

/** Manual dependency container, owned by [com.focustimer.focus_timer.FocusTimerApp]. */
class AppContainer(context: Context) {
    private val database = AppDatabase.getInstance(context)

    val taskRepository = TaskRepository(database.taskDao())
    val sessionRepository = FocusSessionRepository(database.focusSessionDao())
}
