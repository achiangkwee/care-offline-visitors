package com.example.carehome.sync

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("care-offline-visitors", "engine ready=$ok ($message)") }
    }
}
