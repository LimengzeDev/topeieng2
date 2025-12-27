package com.tpln.orx.operating.net

import com.tpln.network.entity.BaseModel
import com.tpln.orx.operating.bean.OperatingBean
import okhttp3.RequestBody
import retrofit2.http.Headers
import retrofit2.http.POST

interface OperatingApiService {
   @Headers(["appId:1"])
   @POST("/english-operation-activity-web/oaActivity/getPageList")
   public abstract suspend fun getOperatingActivities(requestBody: RequestBody): BaseModel<OperatingBean> {
   }
}
