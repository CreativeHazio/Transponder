package com.upwork.transponder

import android.app.Application
import com.upwork.transponder.core.di.initKoin
import com.upwork.transponder.core.di.platformModule
import com.upwork.transponder.core.di.sharedModule
import org.koin.android.ext.koin.androidContext

class TransponderApp : Application() {

    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@TransponderApp)
        }
    }

}