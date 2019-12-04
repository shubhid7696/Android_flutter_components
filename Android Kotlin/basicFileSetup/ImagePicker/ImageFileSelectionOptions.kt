package com.ols.utils.ImagePicker

import android.app.Activity
import android.app.Dialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.view.Window
import com.ols.R
import com.ols.utils.MyConstants
import kotlinx.android.synthetic.main.custom_imagepick_options.*
import java.lang.ref.WeakReference

object ImageFileSelectionOptions {

    //companion object {
    fun openChooser(ref: WeakReference<Activity>) {

        //val ref = WeakReference<Activity>(mActivity)
        ref.get()?.let {
            val mDialog = Dialog(it)

            mDialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
            mDialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
            mDialog.setContentView(R.layout.custom_imagepick_options)

            mDialog.btn_camera.setOnClickListener {
                mDialog.dismiss()
                ref.get()?.let {
                    val galleryIntent = Intent(it, TakeImageUtil::class.java)
                    galleryIntent.putExtra("from", "camera")
                    it.startActivityForResult(galleryIntent, MyConstants.AppConstant.REQUEST_CODE_PICK_IMAGE)
                }
            }

            mDialog.btn_gallery.setOnClickListener {
                mDialog.dismiss()
                ref.get()?.let {
                    val galleryIntent = Intent(it, TakeImageUtil::class.java)
                    galleryIntent.putExtra("from", "gallery")
                    it.startActivityForResult(galleryIntent, MyConstants.AppConstant.REQUEST_CODE_PICK_IMAGE)
                }
            }

            mDialog.setCancelable(true)
            mDialog.setCanceledOnTouchOutside(true)
            mDialog.show()
        }

    }


    //}
}