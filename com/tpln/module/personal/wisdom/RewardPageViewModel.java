package com.tpln.module.personal.wisdom

import com.tpln.module.personal.wisdom.entry.RewardItem
import com.tpln.mvvm.viewmodel.PageViewModel
import com.tpln.network.entity.Result
import okhttp3.RequestBody

class RewardPageViewModel(rewardRepository: RewardRepository) : PageViewModel<java.util.List<? extends RewardItem>> {
   private final val rewardRepository: RewardRepository

   fun RewardPageViewModel() {
   }


   public override fun getPageSize(): Int {
      return 0;
   }

   public override suspend fun remoteApiByPost(requestBody: RequestBody): Result<List<RewardItem>> {
      return null;
   }
}
