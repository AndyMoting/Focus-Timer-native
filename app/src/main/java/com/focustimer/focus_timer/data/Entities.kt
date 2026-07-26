package com.focustimer.focus_timer.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val notes: String = "",
    val isCompleted: Boolean = false,
    val priority: Int = 1, // 0=low, 1=medium, 2=high, 3=urgent
    val dueDate: Long? = null,
    val completedAt: Long? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val sortOrder: Int = 0
)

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

enum class TaskPriority(val level: Int, val label: String, val color: Long) {
    LOW(0, "低", 0xFF4CAF50),
    MEDIUM(1, "中", 0xFF2196F3),
    HIGH(2, "高", 0xFFFF9800),
    URGENT(3, "紧急", 0xFFF44336)
}
