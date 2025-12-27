package com.tpln.module.personal.wisdom

import com.tpln.module.personal.PageBean
import com.tpln.module.personal.wisdom.entry.RewardItem
import com.tpln.module.personal.wisdom.entry.WisdomInfo
import com.tpln.mvvm.repo.BaseRepository
import com.tpln.network.entity.Result
import okhttp3.RequestBody

class RewardRepository : BaseRepository<RewardApiService> {
   public suspend fun getStudentRewardInfo(): Result<WisdomInfo> {
      return null;
   }

   public suspend fun getStudentRewardLog(body: RequestBody): Result<PageBean<RewardItem>> {
      return null;
   }
}
