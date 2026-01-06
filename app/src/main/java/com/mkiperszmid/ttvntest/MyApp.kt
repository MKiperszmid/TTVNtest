package com.mkiperszmid.ttvntest

import android.app.Application
import com.mkiperszmid.ttvntest.home.di.homeModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class MyApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@MyApp)
            modules(
                homeModule
            )
        }
    }
}