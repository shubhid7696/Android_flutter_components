package com.ols.utils

import android.util.Log
import com.ols.BuildConfig

object LogUtils {
    fun log(tag: String, value: String) {

        if (BuildConfig.DEBUG) {
            Log.d(tag, value)
        }
    }

    fun log(message: String) {
        if (BuildConfig.DEBUG) {
            Log.d("########", message)
        }
    }
}
