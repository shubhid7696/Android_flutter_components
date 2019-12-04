package com.ols.utils

import android.app.Dialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.view.Window
import com.ols.R

class ProgressDialogUtils {

    private var mDialog: Dialog? = null

    companion object {
        var progressDialog: ProgressDialogUtils? = null
    }


    fun getInstance(): ProgressDialogUtils {
        if (progressDialog == null) {
            progressDialog = ProgressDialogUtils()
        }
        return progressDialog as ProgressDialogUtils
    }


    fun showProgress(context: Context, cancelable: Boolean) {
        mDialog = Dialog(context)
        // no tile for the dialog
        mDialog?.requestWindowFeature(Window.FEATURE_NO_TITLE)
        mDialog?.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        mDialog?.setContentView(R.layout.custom_progress_dailog)
        // you can change or add this line according to your need
       // mDialog?.txtCustomProgress?.text = msg
        mDialog?.setCancelable(cancelable)
        mDialog?.setCanceledOnTouchOutside(cancelable)
        mDialog?.show()
    }

    fun hideProgress() {
        if (mDialog != null) {
            mDialog?.dismiss()
            mDialog = null
        }
    }


}