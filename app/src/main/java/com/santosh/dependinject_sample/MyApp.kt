package com.santosh.dependinject_sample
import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class MyApplication : Application() {
    // Hilt will set up the DI container here.
}