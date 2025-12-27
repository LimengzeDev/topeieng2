package com.tpln.module.security

import com.tpln.network.entity.BaseModel
import okhttp3.RequestBody
import retrofit2.http.POST

interface SecurityApiService {
   @POST("/tope-student-web/sms/getGlobalAvailableCountry")
   public abstract suspend fun getRegionCountry(body: RequestBody): BaseModel<SecurityPhoneData> {
   }
}
