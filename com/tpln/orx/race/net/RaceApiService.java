package com.tpln.orx.race.net

import com.tpln.network.entity.BaseModel
import com.tpln.orx.race.bean.GameModel
import okhttp3.RequestBody
import retrofit2.http.POST

interface RaceApiService {
   @POST("/english-race-web/race/getRaceInfo")
   public abstract suspend fun getRaceInfo(body: RequestBody): BaseModel<GameModel> {
   }

   @POST("/english-race-web/raceEtpFinals/syncFinalsVideoViewTime")
   public abstract suspend fun uploadVideoLookSeconds(requestBody: RequestBody): BaseModel<Boolean> {
   }
}
