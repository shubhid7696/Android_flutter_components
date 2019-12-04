package com.ols.utils

import android.content.Context
import android.content.Intent
import android.util.Log
import android.view.View
import android.widget.Toast
import com.google.gson.Gson
import com.ols.R
import com.ols.activities.beforeHome.SignInActivity
import retrofit2.HttpException
import java.net.ConnectException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

object ErrorUtil {
    val TAG = ErrorUtil::class.simpleName

    fun handlerGeneralError(context: Context?, view: View, throwable: Throwable) {
        Log.e(TAG, "Error: ${throwable.message}")
        throwable.printStackTrace()

        if (context == null) return

        when (throwable) {
            //For Display Toast

            is ConnectException -> Toast.makeText(context, R.string.network_error, Toast.LENGTH_SHORT).show()
            is SocketTimeoutException -> Toast.makeText(context, R.string.connection_lost_error, Toast.LENGTH_SHORT).show()
            is UnknownHostException -> Toast.makeText(context, R.string.server_error, Toast.LENGTH_SHORT).show()
            is InternalError -> Toast.makeText(context, R.string.server_error, Toast.LENGTH_SHORT).show()

            is HttpException -> {
                try {
                    when (throwable.code()) {
                        401 -> {
                            //Logout
                            forceLogout(context)
                        }
                        403 -> {

                            displayError(context, view, throwable)


                        }
                        else -> {

                            displayError(context, view, throwable)
                        }
                    }
                } catch (exception: Exception) {

                }
            }
        }
    }

    private fun forceLogout(context: Context) {
        SharedPreferenceUtil.getInstance(context).deletePreferences()
        //SharedPrefs.deletePreferences()
        val intent = Intent(context, SignInActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TASK or Intent.FLAG_ACTIVITY_NEW_TASK
        context.startActivity(intent)
    }

    private fun displayError(context: Context, view: View, exception: HttpException) {
        Log.i(TAG, "displayError()")
        try {
            GsonUtil.mGsonInstance = Gson()
            val errorBody = GsonUtil.mGsonInstance!!.fromJson(exception.response().errorBody()?.charStream(), ErrorBean::class.java)
            SnackbarUtils.displaySnackbar(view, errorBody.message)
        } catch (e: Exception) {
            Toast.makeText(context, context.getString(R.string.something_wrong_please_retry), Toast.LENGTH_SHORT).show()
        }
    }

}