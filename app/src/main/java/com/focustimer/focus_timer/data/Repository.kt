package com.focustimer.focus_timer.data

import android.content.Context
import kotlinx.coroutines.flow.Flow

class TaskRepository(context: Context) {
    private val db = AppDatabase.getInstance(context)
    private val taskDao = db.taskDao()

    fun getActiveTasks(): Flow<List<Task>> = taskDao.getActiveTasks()
    fun getCompletedTasks(): Flow<List<Task>> = taskDao.getCompletedTasks()
    fun getAllTasks(): Flow<List<Task>> = taskDao.getAllTasks()
    fun getActiveTaskCount(): Flow<Int> = taskDao.getActiveTaskCount()
    suspend fun getTaskById(id: Long): Task? = taskDao.getTaskById(id)

    suspend fun createTask(title: String, priority: Int = 1): Long {
        val count = taskDao.getActiveTaskCount()
        return taskDao.insertTask(
            Task(title = title, priority = priority, sortOrder = 0)
        )
    }

    suspend fun updateTask(task: Task) = taskDao.updateTask(task.copy(updatedAt = System.currentTimeMillis()))

    suspend fun deleteTask(task: Task) = taskDao.deleteTask(task)

    suspend fun toggleComplete(task: Task) {
        if (task.isCompleted) {
            taskDao.updateTask(task.copy(isCompleted = false, completedAt = null))
        } else {
            taskDao.updateTask(task.copy(isCompleted = true, completedAt = System.currentTimeMillis()))
        }
    }
}

class FocusSessionRepository(context: Context) {
    private val db = AppDatabase.getInstance(context)
    private val sessionDao = db.focusSessionDao()

    fun getAllSessions(): Flow<List<FocusSession>> = sessionDao.getAllSessions()
    fun getTodaySessions(startOfDay: Long): Flow<List<FocusSession>> = sessionDao.getTodaySessions(startOfDay)
    fun getTodayFocusMs(startOfDay: Long): Flow<Long> = sessionDao.getTodayFocusMs(startOfDay)
    fun getTodayPomodoroCount(startOfDay: Long): Flow<Int> = sessionDao.getTodayPomodoroCount(startOfDay)
    fun getTotalFocusMs(): Flow<Long> = sessionDao.getTotalFocusMs()

    fun getSessionsBetween(startTime: Long, endTime: Long): Flow<List<FocusSession>> =
        sessionDao.getSessionsBetween(startTime, endTime)

    suspend fun saveSession(session: FocusSession): Long = sessionDao.insertSession(session)
    suspend fun deleteSession(id: Long) = sessionDao.deleteSession(id)
}
