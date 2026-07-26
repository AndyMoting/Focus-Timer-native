package com.focustimer.focus_timer.data

import kotlinx.coroutines.flow.Flow

class TaskRepository(private val taskDao: TaskDao) {

    fun getActiveTasks(): Flow<List<Task>> = taskDao.getActiveTasks()
    fun getCompletedTasks(): Flow<List<Task>> = taskDao.getCompletedTasks()
    fun getAllTasks(): Flow<List<Task>> = taskDao.getAllTasks()
    fun getActiveTaskCount(): Flow<Int> = taskDao.getActiveTaskCount()
    suspend fun getTaskById(id: Long): Task? = taskDao.getTaskById(id)

    suspend fun createTask(title: String, priority: Int = 1): Long =
        taskDao.insertTask(Task(title = title, priority = priority, sortOrder = 0))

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
