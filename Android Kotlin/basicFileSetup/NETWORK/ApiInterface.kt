package com.ols.network

import com.ols.modals.requestData.AddressRequest
import com.ols.modals.requestData.LogInRequest
import com.ols.modals.requestData.SignUpRequest
import com.ols.modals.responseData.*
import io.reactivex.Observable
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.*

interface ApiInterface {

    @POST("api/signup")                                     //  SIGN UP
    fun userSignUp(
        @Body signUpRequest: SignUpRequest
    ): Observable<Response<SignUpResponse>>

    @FormUrlEncoded
    @POST("api/otpVerify")                                  //  OTP VERIFICATION
    fun otpVerify(
        @Field("otp") otp: Int,
        @Field("user_id") user_id: Int
    ): Observable<OtpResponse>

    @FormUrlEncoded
    @POST("api/resendOtp")                                  //  RESEND OTP
    fun resendOtp(
        @Field("user_id") user_id: Int
    ): Observable<OtpResponse>

    @FormUrlEncoded
    @POST("api/forgetPassword")                             //  FORGET PASSWORD
    fun forgetPassword(
        @Field("country_code") country_code: String,
        @Field("mobile_number") mobile_number: String,
        @Field("user_type") user_type: Int
    ): Observable<ForgetPassword>

    @POST("api/login")                                      //  USER LOGIN
    fun login(
        @Body logInRequest: LogInRequest
    ): Observable<LoginResponse>

    @FormUrlEncoded
    @POST("api/resetPassword")                              //  RESET PASSWORD
    fun resetPassword(
        @Field("user_id") user_id: Int,
        @Field("new_password") new_password: String
    ): Observable<LoginResponse>


    @Multipart                                                    //  PROFILE COMPLETION
    @POST("api/completeProfile")
    fun completeProfile(
        @Header("accessToken") accessToken: String
        , @Part("user_type") user_type: RequestBody
        , @Part("full_name") full_name: RequestBody
        , @Part("email") email: RequestBody
        , @Part("country_code") country_code: RequestBody
        , @Part("mobile_number") mobile_number: RequestBody
        , @Part("sex") sex: RequestBody
        , @Part("age") age: RequestBody
        , @Part("home_address") home_address: AddressRequest
        , @Part("office_address") office_address: AddressRequest
        , @Part("device_token") device_token: RequestBody
        , @Part("device_type") device_type: RequestBody
        , @Part profile_image: MultipartBody.Part? = null
    ): Observable<ProfileCompletion>


    @Multipart                                                    //  UPDATE PROFILE
    @POST("api/editUserProfle")
    fun editUserProfile(
        @Header("accessToken") accessToken: String
        , @Part profile_image: MultipartBody.Part? = null
        , @Part("full_name") full_name: RequestBody
    ) : Observable<EditProfile>


    //-----                                                       //  GET VEHICLE TYPE LIST
    @POST("api/vehicleTypeList")
    fun getVehicleTypeList(
        @Query("service_type_id[]") service_type_id: ArrayList<String>
    ): Observable<VehcileTypeList>


    //-----                                                       //  GET SERVICE TYPE LIST
    @GET("api/modelList/{service_type_id}/{vehicle_id}/0")
    fun     getServiceTypeList(
        @Header("accessToken") accessToken: String,
        @Path("service_type_id") service_type_id: Int,
        @Path("vehicle_id") vehicle_id: Int
    ): Observable<ModelList>



}