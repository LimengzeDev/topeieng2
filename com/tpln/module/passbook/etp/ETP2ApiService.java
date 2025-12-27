package com.tpln.module.passbook.etp

import com.tope365.readapp.maincomponent.model.bean.Etp2PkDetailBean
import com.tpln.network.entity.BaseModel
import okhttp3.RequestBody
import retrofit2.http.POST

interface ETP2ApiService {
   @POST("/english-poker-web/pokerGameRecord/list")
   public abstract suspend fun getEtp2BankCardService(requestBody: RequestBody): BaseModel<Etp2PkDetailBean> {
   }
}
