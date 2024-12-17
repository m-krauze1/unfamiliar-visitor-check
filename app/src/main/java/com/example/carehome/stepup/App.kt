package com.example.carehome.stepup

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("unfamiliar-visitor-check", "engine ready=$ok ($message)") }
    }
}
