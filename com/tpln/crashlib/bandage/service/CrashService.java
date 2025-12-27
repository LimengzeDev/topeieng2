package com.tpln.crashlib.bandage.service

import com.tpln.crashlib.bandage.entity.CrashClassBean
import com.tpln.crashlib.bandage.entity.OSSAuthMode
import com.tpln.network.entity.BaseModel
import okhttp3.RequestBody
import retrofit2.http.Headers
import retrofit2.http.POST

interface CrashService {
   @Headers(["apiServiceBusName:user"])
   @POST("/tope-student-web/android/crash/excep/report/report")
   public abstract suspend fun crashReport(requestBody: RequestBody): BaseModel<Void> {
   }

   @Headers(["apiServiceBusName:user"])
   @POST("/tope-student-web/android/crash/excep/report/list")
   public abstract suspend fun getCrashList(requestBody: RequestBody): BaseModel<MutableMap<String, List<CrashClassBean>>> {
   }

   @Headers(["apiServiceBusName:detection"])
   @POST("/tope-student-web/log/push/getOssToken")
   public abstract suspend fun getUploadOssToken(): BaseModel<OSSAuthMode> {
   }
}
