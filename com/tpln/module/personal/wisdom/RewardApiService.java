package com.tpln.module.personal.wisdom

import com.tpln.module.personal.PageBean
import com.tpln.module.personal.wisdom.entry.RewardItem
import com.tpln.module.personal.wisdom.entry.WisdomInfo
import com.tpln.network.entity.BaseModel
import okhttp3.RequestBody
import retrofit2.http.POST

interface RewardApiService {
   @POST("/tope-student-web/studentReward/getStudentRewardInfo")
   public abstract suspend fun getStudentRewardInfo(): BaseModel<WisdomInfo> {
   }

   @POST("/tope-student-web/studentReward/getStudentRewardLog")
   public abstract suspend fun getStudentRewardLog(body: RequestBody): BaseModel<PageBean<RewardItem>> {
   }
}
