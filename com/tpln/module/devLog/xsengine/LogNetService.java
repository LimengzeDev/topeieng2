package com.tpln.module.devLog.xsengine

import com.tpln.network.entity.BaseModel
import retrofit2.http.POST

interface LogNetService {
   @POST("english-student-web/studentEbook/getbookAuth")
   public abstract suspend fun uploadAuth(): BaseModel<UploadAuthBean> {
   }
}
