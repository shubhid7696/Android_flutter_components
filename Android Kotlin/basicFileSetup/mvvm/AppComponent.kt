package com.ols.utils.mvvm

import android.app.Application
import com.ols.activities.MainActivity
import com.ols.activities.SplashActivity
import com.ols.activities.beforeHome.*
import com.ols.activities.sideMenu.EditProfileActivity
import com.ols.activities.sideMenu.SettingsActivity
import com.ols.fragment.homeFragment.HomeFragment
import dagger.BindsInstance
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(modules = [(AppModule::class)])
interface AppComponent{

    fun inject(app: OlsUserApplication)
    fun inject(app: BaseViewModel)
    fun inject(app: MainActivity)
    fun inject(app: ForgetPassword)
    fun inject(app: OtpVerifyActivity)
    fun inject(app: ProfileCreationActivity)
    fun inject(app: SignUpActivity)
    fun inject(app: SignInActivity)
    fun inject(app: ResetPasswordActivity)
    fun inject(app: EditProfileActivity)
    fun inject(app: SettingsActivity)
    fun inject(app: SplashActivity)
    fun inject(app: HomeFragment)


    @Component.Builder
    interface Builder{

        @BindsInstance
        fun application(application: Application): Builder
        fun appModule(appModule: AppModule): Builder
        fun build(): AppComponent
    }


}