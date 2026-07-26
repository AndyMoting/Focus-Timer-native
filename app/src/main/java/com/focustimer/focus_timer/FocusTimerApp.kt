package com.focustimer.focus_timer

import android.app.Application
import com.focustimer.focus_timer.data.AppDatabase

class FocusTimerApp : Application() {
    val database: AppDatabase by lazy { AppDatabase.getInstance(this) }
}
