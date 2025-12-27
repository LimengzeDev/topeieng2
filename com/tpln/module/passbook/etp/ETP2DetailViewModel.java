package com.tpln.module.passbook.etp

import com.tope365.readapp.maincomponent.model.bean.Etp2PkDetailRecordItem
import com.tpln.mvvm.viewmodel.PageViewModel
import com.tpln.network.entity.Result
import okhttp3.RequestBody

class ETP2DetailViewModel(repository: ETP2DetailRepository) : PageViewModel<java.util.List<? extends Etp2PkDetailRecordItem>> {
   private final val emptyDrawable: Int?
   private final val emptyText: Int?
   private final val repository: ETP2DetailRepository

   fun ETP2DetailViewModel() {
   }


   public override fun getPageSize(): Int {
      return 0;
   }

   public override suspend fun remoteApiByPost(requestBody: RequestBody): Result<List<Etp2PkDetailRecordItem>> {
      return null;
   }
}
