package com.ols.utils.mvvm

import androidx.lifecycle.ViewModel
import com.ols.network.ApiInterface
import io.reactivex.disposables.CompositeDisposable
import javax.inject.Inject

open class BaseViewModel : ViewModel() {

    @Inject
    lateinit var apiInterface : ApiInterface

    /*    val apiInterface: ApiInterface by lazy {
            ApiClient.getApiClient()
        }*/
    var mCompositeDisposable = CompositeDisposable()


    fun getCompositeDisposable(): CompositeDisposable {
        return mCompositeDisposable
    }


    public fun injectDagg(application: OlsUserApplication) {
        (application).getAppComponent().inject(this)
    }
}