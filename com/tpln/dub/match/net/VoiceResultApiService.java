package com.tpln.dub.match.net

import com.tpln.dub.match.bean.DubFeatsMode
import com.tpln.dub.match.bean.VoiceResultModel
import com.tpln.network.entity.BaseModel
import okhttp3.RequestBody
import retrofit2.http.POST

interface VoiceResultApiService {
   @POST("/english-ebook-web/studentEbookActivity/isFirstTwoTimesEbook")
   public abstract suspend fun getDubFeats(requestBody: RequestBody): BaseModel<DubFeatsMode> {
   }

   @POST("/english-ebook-web/studentEbookActivity/settlementShow")
   public abstract suspend fun getVoiceResult(requestBody: RequestBody): BaseModel<VoiceResultModel> {
   }

   @POST("/english-race-web/raceEtpFinals/syncFinalsVideoViewTime")
   public abstract suspend fun uploadVideoLookSeconds(requestBody: RequestBody): BaseModel<Boolean> {
   }
}
