package com.tpln.module.security

import com.tpln.mvvm.repo.BaseRepository
import com.tpln.network.entity.Result
import okhttp3.RequestBody

class SecurityRepository : BaseRepository<SecurityApiService> {
   public suspend fun getRegionCountry(body: RequestBody): Result<SecurityPhoneData> {
      return null;
   }
}
