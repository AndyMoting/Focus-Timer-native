package com.focustimer.focus_timer.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    @Query("SELECT * FROM tasks WHERE isCompleted = 0 ORDER BY sortOrder ASC, createdAt DESC")
    fun getActiveTasks(): Flow<List<Task>>

    @Query("SELECT * FROM tasks WHERE isCompleted = 1 ORDER BY completedAt DESC")
    fun getCompletedTasks(): Flow<List<Task>>

    @Query("SELECT * FROM tasks ORDER BY sortOrder ASC")
    fun getAllTasks(): Flow<List<Task>>

    @Query("SELECT * FROM tasks WHERE id = :id")
    suspend fun getTaskById(id: Long): Task?

    @Query("SELECT COUNT(*) FROM tasks WHERE isCompleted = 0")
    fun getActiveTaskCount(): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: Task): Long

    @Update
    suspend fun updateTask(task: Task)

    @Delete
    suspend fun deleteTask(task: Task)

    @Query("DELETE FROM tasks WHERE isCompleted = 1")
    suspend fun clearCompleted()
}

@Dao
interface FocusSessionDao {
    @Query("SELECT * FROM focus_sessions ORDER BY startedAt DESC")
    fun getAllSessions(): Flow<List<FocusSession>>

    @Query("SELECT * FROM focus_sessions WHERE startedAt BETWEEN :startTime AND :endTime ORDER BY startedAt DESC")
    fun getSessionsBetween(startTime: Long, endTime: Long): Flow<List<FocusSession>>

    @Query("SELECT * FROM focus_sessions WHERE startedAt >= :startOfDay ORDER BY startedAt DESC")
    fun getTodaySessions(startOfDay: Long): Flow<List<FocusSession>>

    @Query("SELECT COALESCE(SUM(durationMs), 0) FROM focus_sessions WHERE startedAt >= :startOfDay AND type IN (1, 2, 3)")
    fun getTodayFocusMs(startOfDay: Long): Flow<Long>

    @Query("SELECT COUNT(*) FROM focus_sessions WHERE startedAt >= :startOfDay AND type = 1")
    fun getTodayPomodoroCount(startOfDay: Long): Flow<Int>

    @Query("SELECT COALESCE(SUM(durationMs), 0) FROM focus_sessions WHERE type IN (1, 2, 3)")
    fun getTotalFocusMs(): Flow<Long>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSession(session: FocusSession): Long

    @Query("DELETE FROM focus_sessions WHERE id = :id")
    suspend fun deleteSession(id: Long)
}
