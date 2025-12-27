package com.tpln.deepread.repository

import com.tpln.deepread.api.DrService
import com.tpln.deepread.bean.DrResult
import com.tpln.deepread.bean.MidReward
import com.tpln.mvvm.repo.BaseRepository
import com.tpln.network.entity.Result
import okhttp3.RequestBody

class DrRepository : BaseRepository<DrService> {
   public suspend fun getSpeedRangeByBookLevel(bookLevel: String): Result<Any> {
      return null;
   }

   public suspend fun getVideoPlayAuth(body: RequestBody): Result<Any> {
      return null;
   }

   public suspend fun postDelCurrentIntensiveBook(body: RequestBody): Result<Any> {
      return null;
   }

   public suspend fun postFavoriteBookInsert(body: RequestBody): Result<Any> {
      return null;
   }

   public suspend fun postIntensicveReward(body: RequestBody): Result<DrResult> {
      return null;
   }

   public suspend fun postIntensiveMidReward(body: RequestBody): Result<MidReward> {
      return null;
   }

   public suspend fun postIntensiveRecordProcess(body: RequestBody): Result<MidReward> {
      return null;
   }
}
