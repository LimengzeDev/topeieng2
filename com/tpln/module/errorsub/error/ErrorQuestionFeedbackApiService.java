package com.tpln.module.errorsub.error

import com.tpln.module.errorsub.bean.ErrorQuestionEntity
import com.tpln.network.entity.BaseModel
import okhttp3.RequestBody
import retrofit2.http.POST

interface ErrorQuestionFeedbackApiService {
   @POST("/tope-student-web/studentFeedbackQuestion/get")
   public abstract suspend fun getQuestionList(requestBody: RequestBody): BaseModel<ErrorQuestionEntity> {
   }

   @POST("/tope-student-web/studentFeedback/get")
   public abstract suspend fun getQuestionListNew(requestBody: RequestBody): BaseModel<ErrorQuestionEntity> {
   }

   @POST("/tope-student-web/studentFeedback/insert")
   public abstract suspend fun submitQuestion(requestBody: RequestBody): BaseModel<Any> {
   }
}
