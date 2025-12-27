package com.tpln.dub.video.viewmode

import androidx.lifecycle.LiveData
import com.tpln.dub.book.model.DubAuthModel
import com.tpln.dub.book.model.DubIpeiyinGoldModel
import com.tpln.dub.book.model.DubUploadModel
import com.tpln.dub.book.model.TotalStatisticsInfo
import com.tpln.dub.studycircle.model.EbookTitleModel
import com.tpln.dub.studycircle.model.SpokenIpeiyinRecordNumModel
import com.tpln.dub.video.model.SpokenIpeiyinRankData
import com.tpln.dub.video.model.SpokenReadStatusModel
import com.tpln.dub.video.net.VideoRepository
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result

open class VideoViewMode(videoRepository: VideoRepository) : BaseViewModel {
   @JvmStatic
   public java.lang.String ADD_ORAL = "addOral";
   @JvmStatic
   public java.lang.String ATTENTION_UPDATE = "attentionUpdate";
   @JvmStatic
   public VideoViewMode.Companion Companion = new VideoViewMode.Companion(null);
   @JvmStatic
   public java.lang.String FAVORITE_UPDATE = "favoriteUpdate";
   @JvmStatic
   public java.lang.String GET_ATTENTION_LIST = "getAttentionList";
   @JvmStatic
   public java.lang.String GET_GOLD = "getGold";
   @JvmStatic
   public java.lang.String GET_ORAL = "getOral";
   @JvmStatic
   public java.lang.String GET_ORALAUTH = "getOralAuth";
   @JvmStatic
   public java.lang.String GET_RANK = "getRank";
   @JvmStatic
   public java.lang.String OTHERS_PEIYIN_HEADER_INFO = "OTHERS_PEIYIN_HEADER_INFO";
   @JvmStatic
   public java.lang.String READING_OPERATION = "readingOperation";
   @JvmStatic
   public java.lang.String RECORD_NUM = "recordNum";
   @JvmStatic
   public java.lang.String REPORT = "report";
   @JvmStatic
   public java.lang.String START_READING = "startReading";
   @JvmStatic
   public java.lang.String START_READING_FOR_JUMP = "startReadingForJump";
   @JvmStatic
   public java.lang.String UPDATE_READNUM = "updateReadNum";
   @JvmStatic
   public java.lang.String UPDATE_ZAN = "updateZan";
   @JvmStatic
   public java.lang.String UPDATE_ZAN_BOTTOM = "updateZanBottom";

   private final val videoRepository: VideoRepository

   open fun VideoViewMode() {
   }


   private fun getCommonParams(): com.tpln.dub.video.viewmode.VideoViewMode.CommonParams {
      return null;
   }

   public fun addOral(
      isPublish: String?,
      bookID: String?,
      time: String?,
      objectName: String?,
      wordNum: String?,
      coverUrl: String?,
      oralName: String?,
      sentenceIndexs: String?,
      isFromMath: Boolean?,
      totalStatisticsInfo: TotalStatisticsInfo?,
      ebookKind: String?
   ) {
   }

   public fun addOralData(): LiveData<Result<DubUploadModel>> {
      return null;
   }

   public fun addSegOral(
      isPublish: String?,
      bookID: String?,
      time: String?,
      objectName: String?,
      wordNum: String?,
      coverUrl: String?,
      oralName: String?,
      sentenceIndexs: String?,
      isFromMath: Boolean?,
      totalStatisticsInfo: TotalStatisticsInfo?,
      ebookKind: String?,
      mp4BgUrl: String?
   ) {
   }

   public fun attentionUpdate(studentID: String?, isAttention: String?) {
   }

   public fun attentionUpdateData(): LiveData<Result<Int>> {
      return null;
   }

   public fun favoriteUpdate(
      studentEbookID: String?,
      audioHour: String?,
      audioMinute: String?,
      audioSecond: String?,
      coverUrl: String?,
      ebookKind: String?,
      ebookName: String?,
      isFavorite: String?,
      readNum: String?,
      thumbUpNum: String?,
      wordNum: String?,
      studentID: String?
   ) {
   }

   public fun favoriteUpdateData(): LiveData<Result<Int>> {
      return null;
   }

   public fun getAttentionList(oralId: String?, ebookKind: String?, attentionCurrentPage: Int) {
   }

   public fun getAttentionListData(): LiveData<Result<SpokenIpeiyinRankData>> {
      return null;
   }

   public fun getGold() {
   }

   public fun getGoldData(): LiveData<Result<DubIpeiyinGoldModel>> {
      return null;
   }

   public fun getOral(oralID: String?) {
   }

   public fun getOralAuth() {
   }

   public fun getOralAuthData(): LiveData<Result<DubAuthModel>> {
      return null;
   }

   public fun getOralData(): LiveData<Result<SpokenReadStatusModel>> {
      return null;
   }

   public fun getOthersPeiYinHeaderInfo(params: MutableMap<String, Any?>) {
   }

   public fun getOthersPeiYinHeaderInfoData(): LiveData<Result<EbookTitleModel>> {
      return null;
   }

   public fun getRank(oralId: String?, ebookKind: String?) {
   }

   public fun getRankData(): LiveData<Result<SpokenIpeiyinRankData>> {
      return null;
   }

   public fun getStartDubData(): LiveData<Result<String>> {
      return null;
   }

   public fun getStartDubDataForJump(): LiveData<Result<String>> {
      return null;
   }

   public fun recordNum() {
   }

   public fun recordNumData(): LiveData<Result<SpokenIpeiyinRecordNumModel>> {
      return null;
   }

   public fun report(studentEbookID: String?, content: String?, reportedStudentId: String?, ebookKind: String?) {
   }

   public fun reportData(): LiveData<Result<Void>> {
      return null;
   }

   public fun settlementReading(dataJson: String?) {
   }

   public fun startFollowRead(map: Map<String, Any?>) {
   }

   public fun startFollowReadForJump(map: Map<String, Any?>) {
   }

   public fun updateReadNum(readNum: String?, studentEbookID: String?, studentID: String?) {
   }

   public fun updateReadNumData(): LiveData<Result<Void>> {
      return null;
   }

   public fun updateZan(studentEbookID: String, isThumbUp: String, studentID: String) {
   }

   public fun updateZanBottom(studentEbookID: String?, isThumbUp: String?, studentID: String?) {
   }

   public fun updateZanBottomData(): LiveData<Result<Int>> {
      return null;
   }

   public fun updateZanData(): LiveData<Result<Int>> {
      return null;
   }

   data class CommonParams(sourceModule: Int, audioVisualVersion: String) {
      public final val audioVisualVersion: String
      public final val sourceModule: Int


      public operator fun component1(): Int {
         return 0;
      }

      public operator fun component2(): String {
         return null;
      }

      public fun copy(sourceModule: Int, audioVisualVersion: String): com.tpln.dub.video.viewmode.VideoViewMode.CommonParams {
         return null;
      }

      public override operator fun equals(other: Any?): Boolean {
         return false;
      }

      public override fun hashCode(): Int {
         return 0;
      }

      public override fun toString(): String {
         return null;
      }
   }

   companion object Companion private constructor() {
      public const val ADD_ORAL: String
      public const val ATTENTION_UPDATE: String
      public const val FAVORITE_UPDATE: String
      public const val GET_ATTENTION_LIST: String
      public const val GET_GOLD: String
      public const val GET_ORAL: String
      public const val GET_ORALAUTH: String
      public const val GET_RANK: String
      public const val OTHERS_PEIYIN_HEADER_INFO: String
      public const val READING_OPERATION: String
      public const val RECORD_NUM: String
      public const val REPORT: String
      public const val START_READING: String
      public const val START_READING_FOR_JUMP: String
      public const val UPDATE_READNUM: String
      public const val UPDATE_ZAN: String
      public const val UPDATE_ZAN_BOTTOM: String

   }
}
