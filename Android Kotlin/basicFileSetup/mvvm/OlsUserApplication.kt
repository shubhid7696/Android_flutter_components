package com.ols.utils.mvvm

import android.app.Application

class OlsUserApplication: Application() {

    private var appComponent: AppComponent? = null

    override fun onCreate() {
        super.onCreate()
        appComponent =  DaggerAppComponent.builder()
            .application(this)
            .appModule(AppModule())
            .build()

        appComponent?.inject(this)
    }

    fun getAppComponent(): AppComponent {
        return appComponent!!
    }
}