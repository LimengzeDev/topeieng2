package com.tpln.module.passbook.etp

import com.tope365.readapp.maincomponent.model.bean.Etp2PkDetailBean
import com.tpln.mvvm.repo.BaseRepository
import com.tpln.network.entity.Result
import okhttp3.RequestBody

class ETP2DetailRepository : BaseRepository<ETP2ApiService> {
   public suspend fun getEtp2BankCardService(requestBody: RequestBody): Result<Etp2PkDetailBean> {
      return null;
   }
}
