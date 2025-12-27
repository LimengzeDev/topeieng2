package com.tpln.module.errorsub.error

import com.tpln.module.errorsub.bean.ErrorQuestionEntity
import com.tpln.mvvm.repo.BaseRepository
import com.tpln.network.entity.Result
import okhttp3.RequestBody

class ErrorQuestionFeedbackRepository : BaseRepository<ErrorQuestionFeedbackApiService> {
   public suspend fun getQuestionList(requestBody: RequestBody): Result<ErrorQuestionEntity> {
      return null;
   }

   public suspend fun getQuestionListNew(requestBody: RequestBody): Result<ErrorQuestionEntity> {
      return null;
   }

   public suspend fun submitQuestion(requestBody: RequestBody): Result<Any> {
      return null;
   }
}
