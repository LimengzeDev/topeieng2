package com.tpln.mailbox.api

import com.tpln.mailbox.model.CalendarResponse
import com.tpln.mailbox.model.ContactBean
import com.tpln.mailbox.model.DiaryHistoryResponse
import com.tpln.mailbox.model.LetterGold
import com.tpln.mailbox.model.LetterTalkContent
import com.tpln.mailbox.model.LetterTalkModel
import com.tpln.mailbox.model.OssAuthModel
import com.tpln.network.entity.BaseModel
import okhttp3.RequestBody
import retrofit2.http.POST

interface MailRequestService {
   @POST("/english-student-web/heartTalk/delete")
   public abstract suspend fun deleteLetter(requestBody: RequestBody): BaseModel<DiaryHistoryResponse> {
   }

   @POST("/english-student-web/heartTalk/getLast")
   public abstract suspend fun getLastTalkContent(): BaseModel<LetterTalkModel> {
   }

   @POST("/english-student-web/heartTalk/get")
   public abstract suspend fun getLetterDetail(requestBody: RequestBody): BaseModel<LetterTalkContent> {
   }

   @POST("/english-student-web/goldRewardDetail/immediateGoldReward")
   public abstract suspend fun getLetterGold(requestBody: RequestBody): BaseModel<LetterGold> {
   }

   @POST("/english-student-web/heartTalk/list")
   public abstract suspend fun getLetterList(requestBody: RequestBody): BaseModel<DiaryHistoryResponse> {
   }

   @POST("/english-student-web/heartTalk/getOssAuth")
   public abstract suspend fun getOssAuth(): BaseModel<OssAuthModel> {
   }

   @POST("/english-student-web/heartTalk/listAddressee")
   public abstract suspend fun getParentList(): BaseModel<List<ContactBean>> {
   }

   @POST("/english-student-web/heartTalk/listTalkDate")
   public abstract suspend fun getSearchTalk(requestBody: RequestBody?): BaseModel<CalendarResponse> {
   }

   @POST("/english-student-web/heartTalk/insert")
   public abstract suspend fun postLetterInsert(requestBody: RequestBody?): BaseModel<Any> {
   }

   @POST("/english-student-web/heartTalk/update")
   public abstract suspend fun takeLetterUpdate(requestBody: RequestBody?): BaseModel<Any> {
   }
}
