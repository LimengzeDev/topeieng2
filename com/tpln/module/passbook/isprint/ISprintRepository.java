package com.tpln.module.passbook.isprint

import com.tope365.readapp.maincomponent.model.bean.ISprintDetailBean
import com.tope365.readapp.maincomponent.model.bean.MedRecordsModel
import com.tpln.mvvm.repo.BaseRepository
import com.tpln.network.entity.Result
import okhttp3.RequestBody

class ISprintRepository : BaseRepository<ISprintApiService> {
   public suspend fun getDetailDeposit(requestBody: RequestBody): Result<MedRecordsModel> {
      return null;
   }

   public suspend fun getStudentDetail(requestBody: RequestBody): Result<ISprintDetailBean> {
      return null;
   }

   public suspend fun getStudentSprintDetail(requestBody: RequestBody): Result<ISprintDetailBean> {
      return null;
   }
}
