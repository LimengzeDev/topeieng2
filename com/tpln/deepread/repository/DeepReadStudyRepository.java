package com.tpln.deepread.repository

import com.tpln.deepread.api.DeepReadStudyService
import com.tpln.deepread.bean.LabelListResponse.DataBean
import com.tpln.mvvm.repo.BaseRepository
import com.tpln.network.entity.Result
import okhttp3.RequestBody

class DeepReadStudyRepository : BaseRepository<DeepReadStudyService> {
   public suspend fun getClassificationInsert(requestBody: RequestBody): Result<Any> {
      return null;
   }

   public suspend fun putReadLog(body: RequestBody): Result<Any> {
      return null;
   }

   public suspend fun studentFavoriteBook(body: RequestBody): Result<Any> {
      return null;
   }

   public suspend fun studentFavoriteSentence(body: RequestBody): Result<MutableList<DataBean>> {
      return null;
   }

   public suspend fun studentFavoriteSentenceInsert(body: RequestBody): Result<Any> {
      return null;
   }

   public suspend fun studentWordClick(body: RequestBody): Result<String> {
      return null;
   }

   public suspend fun translateWordResponse(body: RequestBody): Result<String> {
      return null;
   }

   public suspend fun uploadReadLog(body: RequestBody): Result<Any> {
      return null;
   }

   public suspend fun uploadXKBData(body: RequestBody): Result<Any> {
      return null;
   }
}
