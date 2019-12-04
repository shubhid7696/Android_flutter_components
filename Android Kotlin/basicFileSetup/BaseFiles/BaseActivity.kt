package com.ols.utils.BaseFiles

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.ols.network.ApiClient
import com.ols.network.ApiInterface
import com.ols.utils.ErrorUtil
import com.ols.utils.ProgressDialogUtils

abstract class BaseActivity: AppCompatActivity() {
    val progressDialog = ProgressDialogUtils().getInstance()

    companion object {
        var TAG = BaseActivity::class.simpleName

    }

    private var doubleBackToExitPressedOnce = false

    val apiInterface: ApiInterface by lazy {
        ApiClient.getApiClient()
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        Log.d(TAG, "onActivityResult requestCode: $requestCode")
        Log.d(TAG, "onActivityResult resultCode: $resultCode")
        // BundleUtils.printIntentData(TAG, data)
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        Log.d(TAG, "onRequestPermissionsResult requestCode: $requestCode")
        permissions.indices.forEach { Log.d(TAG, "onRequestPermissionsResult permissions[$it] : ${permissions[it]}") }
        permissions.indices.forEach {
            Log.d(
                TAG,
                "onRequestPermissionsResult grantResults[" + it + "] : " + grantResults[it]
            )
        }
    }

    // https://stackoverflow.com/a/10261449/2437655 or check alex lockwood answer on the commitAllowingStateLoss
    override fun onSaveInstanceState(outState: Bundle) {
        outState.putString("WORKAROUND_FOR_BUG_19917_KEY", "WORKAROUND_FOR_BUG_19917_VALUE")
        super.onSaveInstanceState(outState)
    }

    //abstract fun init(savedInstanceState: Bundle?)
    //abstract fun initControl()

    override fun onBackPressed() {
        when {
            supportFragmentManager.backStackEntryCount > 0 -> super.onBackPressed()

            isTaskRoot -> {
                if (doubleBackToExitPressedOnce) {
                    super.onBackPressed()
                    return
                }
                this.doubleBackToExitPressedOnce = true
               // Toast.makeText(this, getString(R.string.back_press_exit_line), Toast.LENGTH_SHORT).show()
               // Handler().postDelayed({ doubleBackToExitPressedOnce = false }, BACK_PRESS_TIME_INTERVAL)
            }
            else -> super.onBackPressed()
        }
    }

    fun onErrorRespose(it: Throwable, view: View) {
        progressDialog.hideProgress()
        ProgressDialogUtils().getInstance().hideProgress()
        ErrorUtil.handlerGeneralError(applicationContext, view, it)
    }



}