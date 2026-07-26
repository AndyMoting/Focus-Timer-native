package com.focustimer.focus_timer.service

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.*
import androidx.core.app.NotificationCompat
import com.focustimer.focus_timer.R

class TimerForegroundService : Service() {
    private val binder = LocalBinder()
    private var elapsedMs = 0L
    private var targetMs = 0L
    private var isRunning = false
    private var timerHandler: Handler? = null

    inner class LocalBinder : Binder() {
        fun getService(): TimerForegroundService = this@TimerForegroundService
    }

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startForeground(NOTIFICATION_ID, buildNotification())
        return START_STICKY
    }

    override fun onBind(intent: Intent?): IBinder = binder

    private fun createNotificationChannel() {
        val channel = NotificationChannel(
            CHANNEL_ID, "专注计时", NotificationManager.IMPORTANCE_LOW
        ).apply { description = "计时进行中" }
        getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
    }

    private fun buildNotification() = NotificationCompat.Builder(this, CHANNEL_ID)
        .setContentTitle("专注中")
        .setContentText("正在进行专注计时")
        .setSmallIcon(android.R.drawable.ic_media_play)
        .setOngoing(true)
        .build()

    override fun onDestroy() {
        timerHandler?.removeCallbacksAndMessages(null)
        super.onDestroy()
    }

    companion object {
        const val CHANNEL_ID = "timer_foreground"
        const val NOTIFICATION_ID = 1001
    }
}
