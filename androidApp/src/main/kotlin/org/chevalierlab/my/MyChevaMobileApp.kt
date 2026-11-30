package org.chevalierlab.my

import android.app.Application
import org.chevalierlab.my.core.di.initKoin
import org.koin.android.ext.koin.androidContext

class MyChevaMobileApp: Application() {

    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@MyChevaMobileApp)
        }
    }
}