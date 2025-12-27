package com.tpln.module.personal.wisdom

import androidx.lifecycle.LiveData
import com.tpln.module.personal.PageBean
import com.tpln.module.personal.wisdom.entry.RewardItem
import com.tpln.module.personal.wisdom.entry.WisdomInfo
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result

class RewardViewModel(rewardRepository: RewardRepository) : BaseViewModel {
   @JvmStatic
   public RewardViewModel.Companion Companion = new RewardViewModel.Companion(null);
   @JvmStatic
   public java.lang.String GET_STUDENT_REWARD_INFO = "GET_STUDENT_REWARD_INFO";
   @JvmStatic
   public java.lang.String GET_STUDENT_REWARD_LOG = "GET_STUDENT_REWARD_LOG";

   private final val rewardRepository: RewardRepository

   fun RewardViewModel() {
   }


   public fun getStudentRewardInfo() {
   }

   public fun getStudentRewardLog(rewardType: Int) {
   }

   public fun studentRewardInfo(): LiveData<Result<WisdomInfo>> {
      return null;
   }

   public fun studentRewardLog(): LiveData<Result<PageBean<RewardItem>>> {
      return null;
   }

   companion object Companion private constructor() {
      public const val GET_STUDENT_REWARD_INFO: String
      public const val GET_STUDENT_REWARD_LOG: String

   }
}
