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
import com.tpln.mvvm.repo.BaseRepository
import com.tpln.network.entity.Result
import okhttp3.RequestBody

class VideoRepository : BaseRepository<VideoService> {
   public suspend fun addOral(requestBody: RequestBody): Result<DubUploadModel> {
      return null;
   }

   public suspend fun attentionUpdate(requestBody: RequestBody): Result<Int> {
      return null;
   }

   public suspend fun favoriteUpdate(requestBody: RequestBody): Result<Int> {
      return null;
   }

   public suspend fun getAttentionList(requestBody: RequestBody): Result<SpokenIpeiyinRankData> {
      return null;
   }

   public suspend fun getGold(requestBody: RequestBody): Result<DubIpeiyinGoldModel> {
      return null;
   }

   public suspend fun getOral(requestBody: RequestBody): Result<SpokenReadStatusModel> {
      return null;
   }

   public suspend fun getOralAuth(requestBody: RequestBody): Result<DubAuthModel> {
      return null;
   }

   public suspend fun getPeiYinHeaderInfo(requestBody: RequestBody): Result<EbookTitleModel> {
      return null;
   }

   public suspend fun getRank(requestBody: RequestBody): Result<SpokenIpeiyinRankData> {
      return null;
   }

   public suspend fun getSegmentById(requestBody: RequestBody): Result<SegDubResModel> {
      return null;
   }

   public suspend fun recordNum(requestBody: RequestBody): Result<SpokenIpeiyinRecordNumModel> {
      return null;
   }

   public suspend fun report(requestBody: RequestBody): Result<Void> {
      return null;
   }

   public suspend fun settlementReading(sourceModule: Int, audioVisualVersion: String, uuid: String, requestBody: RequestBody): Result<
         SettlementReadingResultModel
      > {
      return null;
   }

   public suspend fun startReading(sourceModule: Int, audioVisualVersion: String, requestBody: RequestBody): Result<String> {
      return null;
   }

   public suspend fun updateReadNum(requestBody: RequestBody): Result<Void> {
      return null;
   }

   public suspend fun updateZan(requestBody: RequestBody): Result<Int> {
      return null;
   }
}
