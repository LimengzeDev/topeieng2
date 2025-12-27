package com.tpln.dub.match.net

import com.tpln.dub.match.bean.DubFeatsMode
import com.tpln.dub.match.bean.VoiceResultModel
import com.tpln.mvvm.repo.BaseRepository
import com.tpln.network.entity.Result
import okhttp3.RequestBody

class VoiceResultRepository : BaseRepository<VoiceResultApiService> {
   public suspend fun getDubFeats(requestBody: RequestBody): Result<DubFeatsMode> {
      return null;
   }

   public suspend fun getVoiceResult(requestBody: RequestBody): Result<VoiceResultModel> {
      return null;
   }

   public suspend fun uploadVideoLookSeconds(requestBody: RequestBody): Result<Boolean> {
      return null;
   }
}
