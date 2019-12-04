package com.ols.utils.BaseFiles


import androidx.fragment.app.Fragment
import android.view.View
import com.ols.network.ApiClient
import com.ols.network.ApiInterface
import com.ols.utils.ErrorUtil
import com.ols.utils.ProgressDialogUtils


// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 *
 */
abstract class BaseFragment : Fragment() {

    val apiInterface: ApiInterface by lazy {
        ApiClient.getApiClient()
    }

    val progressDialog = ProgressDialogUtils().getInstance()

    fun onErrorRespose(it: Throwable, view: View) {
        progressDialog.hideProgress()
        ProgressDialogUtils().getInstance().hideProgress()
        ErrorUtil.handlerGeneralError(context, view, it)
    }

}