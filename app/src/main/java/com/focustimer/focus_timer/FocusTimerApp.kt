package com.focustimer.focus_timer

import android.app.Application
import com.focustimer.focus_timer.di.AppContainer

class FocusTimerApp : Application() {
    val container: AppContainer by lazy { AppContainer(this) }
}
