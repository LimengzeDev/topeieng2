package com.tpln.module.passbook.isprint

import com.tope365.readapp.maincomponent.model.bean.ISprintDetailBean
import com.tope365.readapp.maincomponent.model.bean.MedRecordsModel
import com.tpln.network.entity.BaseModel
import okhttp3.RequestBody
import retrofit2.http.POST

interface ISprintApiService {
   @POST("/english-video-web/videoDeposit/detailDeposit")
   public abstract suspend fun getDetailDeposit(requestBody: RequestBody): BaseModel<MedRecordsModel> {
   }

   @POST("/english-sprint-web/studentDetail/get")
   public abstract suspend fun getStudentDetail(requestBody: RequestBody): BaseModel<ISprintDetailBean> {
   }

   @POST("/english-sprint-web/sprintDetail/studentSprintDetail")
   public abstract suspend fun getStudentSprintDetail(requestBody: RequestBody): BaseModel<ISprintDetailBean> {
   }
}
