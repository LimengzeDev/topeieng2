package com.tpln.orx.race.net

import com.tpln.mvvm.repo.BaseRepository
import com.tpln.network.entity.Result
import com.tpln.orx.race.bean.GameModel
import okhttp3.RequestBody

class RaceRepository : BaseRepository<RaceApiService> {
   public suspend fun getRaceInfo(body: RequestBody): Result<GameModel> {
      return null;
   }

   public suspend fun uploadVideoLookSeconds(requestBody: RequestBody): Result<Boolean> {
      return null;
   }
}
