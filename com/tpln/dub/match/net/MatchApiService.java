package com.tpln.dub.match.net

import com.tpln.dub.match.bean.GameModel
import com.tpln.network.entity.BaseModel
import retrofit2.http.POST

interface MatchApiService {
   @POST("/english-race-web/race/getRaceInfo")
   public abstract suspend fun getRaceInfo(): BaseModel<GameModel> {
   }
}
