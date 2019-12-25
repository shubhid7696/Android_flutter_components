package com.example.mytiltsensorapplication

import android.content.Context

object DimienUtil {

    /**
     * returns display metrics and
     * dpi of device
     */
    fun logDisplayMetrics(context: Context):String{
        val resources = context.resources
        val displayMetrics = resources.displayMetrics
        return displayMetrics.toString() + "\n density dpi :: " + displayMetrics.densityDpi
    }

    /** Converts a dp value to a px value
     * @param context The context
     * @param dp the dp value
     * @return value in pixels
     */
    fun dpToPx(context: Context, dp: Float): Int {
        val displayMetrics = context.resources.displayMetrics
        return (dp * displayMetrics.density + 0.5).toInt()
    }

    /** Converts pixel in dp
     * @param context The context
     * @param px the pixel value
     * @return value in dp
     */
    fun pxToDp(context: Context, px: Int): Int {
        val displayMetrics = context.resources.displayMetrics
        return (px / displayMetrics.density + 0.5).toInt()
    }

    /** Convertes pixels to sp
     */
    fun pxToSp(context: Context, px: Float): Float {
        val scaledDensity = context.resources.displayMetrics.scaledDensity
        return px / scaledDensity
    }
}
