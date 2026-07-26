package com.focustimer.focus_timer.data

import kotlinx.coroutines.flow.Flow

class FocusSessionRepository(private val sessionDao: FocusSessionDao) {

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
