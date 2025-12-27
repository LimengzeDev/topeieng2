package com.tpln.module.start

import com.readapp.bean.LoginModel
import com.readapp.bean.VersionUpdateEntity
import com.tope365.readapp.logincomponent.model.bean.ResourceZipEntity
import com.tpln.network.entity.BaseModel
import okhttp3.RequestBody
import retrofit2.http.Headers
import retrofit2.http.POST

interface UserApiService {
   @Headers(["appId:8", "versionCode:0", "productPower:8", "apiServiceBusName:chinese"])
   @POST("/user/edition/check")
   public abstract suspend fun getDeskVersion(requestBody: RequestBody?): BaseModel<VersionUpdateEntity> {
   }

   @POST("/login/power/getEngineStatus")
   public abstract suspend fun getEngineStatus(requestBody: RequestBody?): BaseModel<Int> {
   }

   @POST("/login/v2/getUserInfoByToken")
   public abstract suspend fun getUserInfo(requestBody: RequestBody?): BaseModel<LoginModel> {
   }

   @POST("/english-student-web/resourceVideo/getZipUrl")
   public abstract suspend fun getZipUrl(requestBody: RequestBody): BaseModel<ResourceZipEntity> {
   }

   @POST("/login/renewPopup/renewPopupNoRemind")
   public abstract suspend fun renewNoSign(requestBody: RequestBody?): BaseModel<Any> {
   }

   @POST("/english-student-web/sendPayment/update")
   public abstract suspend fun sendPaymentUpdate(requestBody: RequestBody): BaseModel<Any> {
   }
}
