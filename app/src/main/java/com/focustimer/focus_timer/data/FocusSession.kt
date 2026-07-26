package com.focustimer.focus_timer.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "focus_sessions")
data class FocusSession(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val taskId: Long? = null,
    val taskName: String,
    val durationMs: Long,
    val type: Int = 1, // 1=pomodoro, 2=freeCount, 3=countdown, 4=break, 5=longBreak
    val startedAt: Long,
    val completedAt: Long,
    val note: String = ""
)
