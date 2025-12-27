package com.tpln.orx.operating.net

import com.tpln.mvvm.repo.BaseRepository
import com.tpln.network.entity.Result
import com.tpln.orx.operating.bean.OperatingBean
import okhttp3.RequestBody

class OperatingRepository : BaseRepository<OperatingApiService> {
   public suspend fun getOperatingActivities(requestBody: RequestBody): Result<OperatingBean> {
      return null;
   }
}
