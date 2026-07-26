package com.focustimer.focus_timer.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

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
