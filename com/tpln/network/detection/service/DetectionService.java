package com.tpln.network.detection.service

import com.tpln.network.entity.BaseModel
import com.tpln.network.entity.OSSAuthMode
import retrofit2.http.Headers
import retrofit2.http.POST

interface DetectionService {
   @Headers(["apiServiceBusName:detection"])
   @POST("/log/collect")
   public abstract suspend fun detection(requestBody: Map<String, String?>): BaseModel<Any> {
   }

   @Headers(["apiServiceBusName:detection"])
   @POST("/tope-student-web/log/push/getOssToken")
   public abstract suspend fun getUploadOssToken(): BaseModel<OSSAuthMode> {
   }
}
