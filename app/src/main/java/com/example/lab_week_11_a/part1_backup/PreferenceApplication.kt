package com.example.lab_week_11_a.part1_backup

import android.app.Application
import com.example.lab_week_11_a.part1_backup.PreferenceWrapper

class PreferenceApplication : Application() {

    lateinit var preferenceWrapper: PreferenceWrapper

    override fun onCreate() {
        super.onCreate()

        preferenceWrapper = PreferenceWrapper(
            getSharedPreferences(
                "prefs",
                MODE_PRIVATE
            )
        )
    }
}