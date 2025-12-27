package com.tpln.dub.video.net

import com.tpln.dub.book.model.DubAuthModel
import com.tpln.dub.book.model.DubIpeiyinGoldModel
import com.tpln.dub.book.model.DubUploadModel
import com.tpln.dub.seg.mode.SegDubResModel
import com.tpln.dub.seg.mode.SettlementReadingResultModel
import com.tpln.dub.studycircle.model.EbookTitleModel
import com.tpln.dub.studycircle.model.SpokenIpeiyinRecordNumModel
import com.tpln.dub.video.model.SpokenIpeiyinRankData
import com.tpln.dub.video.model.SpokenReadStatusModel
import com.tpln.network.entity.BaseModel
import okhttp3.RequestBody
import retrofit2.http.POST

interface VideoService {
   @POST("english-ebook-web/studentEbook/addOral")
   public abstract suspend fun addOral(requestBody: RequestBody): BaseModel<DubUploadModel> {
   }

   @POST("english-ebook-web/studentAttention/update")
   public abstract suspend fun attentionUpdate(requestBody: RequestBody): BaseModel<Int> {
   }

   @POST("english-ebook-web/studentEbookFavorite/update")
   public abstract suspend fun favoriteUpdate(requestBody: RequestBody): BaseModel<Int> {
   }

   @POST("english-ebook-web/studentEbook/attention")
   public abstract suspend fun getAttentionList(requestBody: RequestBody): BaseModel<SpokenIpeiyinRankData> {
   }

   @POST("english-gold-web/goldRewardDetail/immediateGoldReward")
   public abstract suspend fun getGold(requestBody: RequestBody): BaseModel<DubIpeiyinGoldModel> {
   }

   @POST("english-oral-web/oral/get")
   public abstract suspend fun getOral(requestBody: RequestBody): BaseModel<SpokenReadStatusModel> {
   }

   @POST("english-ebook-web/studentEbook/getoralAuth")
   public abstract suspend fun getOralAuth(requestBody: RequestBody): BaseModel<DubAuthModel> {
   }

   @POST("english-ebook-web/studentAttention/get")
   public abstract suspend fun getPeiYinHeaderInfo(requestBody: RequestBody): BaseModel<EbookTitleModel> {
   }

   @POST("english-ebook-web/studentEbook/getStudentEbookRank")
   public abstract suspend fun getRank(requestBody: RequestBody): BaseModel<SpokenIpeiyinRankData> {
   }

   @POST("english-audio-visual-web/episodeSegment/getById")
   public abstract suspend fun getSegmentById(requestBody: RequestBody): BaseModel<SegDubResModel> {
   }

   @POST("english-audio-visual-web/episodeSegment/getById")
   public abstract suspend fun getSegmentByIdNew(audioVisualVersion: String, requestBody: RequestBody): BaseModel<SegDubResModel> {
   }

   @POST("english-ebook-web/studentEbook/recordNum")
   public abstract suspend fun recordNum(requestBody: RequestBody): BaseModel<SpokenIpeiyinRecordNumModel> {
   }

   @POST("english-ebook-web/studentReportEbook/insert")
   public abstract suspend fun report(requestBody: RequestBody): BaseModel<Void> {
   }

   @POST("english-audio-visual-web/studentReading/settlementReading")
   public abstract suspend fun settlementReading(sourceModule: Int, uuid: String, audioVisualVersion: String, requestBody: RequestBody): BaseModel<
         SettlementReadingResultModel
      > {
   }

   @POST("english-audio-visual-web/studentReading/startReading")
   public abstract suspend fun startReading(sourceModule: Int, audioVisualVersion: String, requestBody: RequestBody): BaseModel<String> {
   }

   @POST("english-ebook-web/studentEbook/updateReadNum")
   public abstract suspend fun updateReadNum(requestBody: RequestBody): BaseModel<Void> {
   }

   @POST("english-ebook-web/studentEbookUp/update")
   public abstract suspend fun updateZan(requestBody: RequestBody): BaseModel<Int> {
   }
}
