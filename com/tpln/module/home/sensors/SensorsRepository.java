package com.tpln.module.home.sensors

import com.tpln.mvvm.repo.BaseRepository
import com.tpln.network.entity.Result
import okhttp3.RequestBody

class SensorsRepository : BaseRepository<SensorsApiService> {
   public suspend fun getStudentBurialPoint(body: RequestBody): Result<Map<String, Any?>> {
      return null;
   }
}
