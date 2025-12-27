package com.tpln.dub.studycircle.viewmode

import androidx.lifecycle.LiveData
import com.tpln.dub.match.bean.DubAchievementInfo
import com.tpln.dub.match.bean.GameModel
import com.tpln.dub.studycircle.model.EBookSepicallModel
import com.tpln.dub.studycircle.model.EbookFavouriteListData
import com.tpln.dub.studycircle.model.EbookGuanZhuData
import com.tpln.dub.studycircle.model.EbookListCountModel
import com.tpln.dub.studycircle.model.EbookMainGuanzhuData
import com.tpln.dub.studycircle.model.EbookTitleModel
import com.tpln.dub.studycircle.model.EbookViewModel
import com.tpln.dub.studycircle.model.RegistrationTimeTalentsShowModel
import com.tpln.dub.studycircle.net.StudyCircleRepository
import com.tpln.dub.video.model.EbookBookListPublishData
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.BaseModel
import com.tpln.network.entity.Result

class StudyCircleViewMode(studyCircleRepository: StudyCircleRepository) : BaseViewModel {
   @JvmStatic
   public java.lang.String ATTENTION_UPDATE = "attentionUpdate";
   @JvmStatic
   public StudyCircleViewMode.Companion Companion = new StudyCircleViewMode.Companion(null);
   @JvmStatic
   public java.lang.String EBOOK_DELETE = "EBOOK_DELETE";
   @JvmStatic
   public java.lang.String EBOOK_FAVORITE = "EBOOK_FAVORITE";
   @JvmStatic
   public java.lang.String EBOOK_FAVORITE_LIST = "EBOOK_FAVORITE_LIST";
   @JvmStatic
   public java.lang.String EBOOK_GUANZHU_LIST = "EBOOK_GUANZHU_LIST";
   @JvmStatic
   public java.lang.String EBOOK_GUANZHU_LIST_ZAN = "EBOOK_GUANZHU_LIST_ZAN";
   @JvmStatic
   public java.lang.String EBOOK_LIST_COUNT = "EBOOK_LIST_COUNT";
   @JvmStatic
   public java.lang.String EBOOK_PUBLISH = "EBOOK_PUBLISH";
   @JvmStatic
   public java.lang.String EBOOK_PUBLISH_LIST = "EBOOK_PUBLISH_LIST";
   @JvmStatic
   public java.lang.String EBOOK_SPEICAL = "EBOOK_SPEICAL";
   @JvmStatic
   public java.lang.String EBOOK_VIEW = "EBOOK_VIEW";
   @JvmStatic
   public java.lang.String GET_RACE_INFO = "getRaceInfo";
   @JvmStatic
   public java.lang.String LIST_ATTENTION = "listattention";
   @JvmStatic
   public java.lang.String LIST_FANS_DATA = "listFansData";
   @JvmStatic
   public java.lang.String OTHERS_PEIYIN_HEADER_INFO = "OTHERS_PEIYIN_HEADER_INFO";
   @JvmStatic
   public java.lang.String OTHER_ATTENTION_UPDATE = "otherAttentionUpdate";
   @JvmStatic
   public java.lang.String OTHER_EBOOK_LIST_COUNT = "OTHER_EBOOK_LIST_COUNT";
   @JvmStatic
   public java.lang.String OWN_ACHIEVEMENT = "OWN_ACHIEVEMENT";
   @JvmStatic
   public java.lang.String PEIYIN_HEADER_INFO = "PEIYIN_HEADER_INFO";
   @JvmStatic
   public java.lang.String RACE_INFO = "RACE_INFO";
   @JvmStatic
   public java.lang.String REGISTER_TIME = "REGISTER_TIME";

   private final val studyCircleRepository: StudyCircleRepository

   fun StudyCircleViewMode() {
   }


   public fun attentionUpdate(params: MutableMap<String, String?>) {
   }

   public fun attentionUpdateData(): LiveData<Result<Int>> {
      return null;
   }

   public fun getAchievementData(): LiveData<Result<DubAchievementInfo>> {
      return null;
   }

   public fun getEBookSpecial(params: MutableMap<String, Any>) {
   }

   public fun getEBookSpecialData(): LiveData<Result<List<EBookSepicallModel>>> {
      return null;
   }

   public fun getEbookDelete(params: MutableMap<String, Any>) {
   }

   public fun getEbookDeleteData(): LiveData<Result<BaseModel<Void>>> {
      return null;
   }

   public fun getEbookFavorite(params: MutableMap<String, Any>) {
   }

   public fun getEbookFavoriteData(): LiveData<Result<BaseModel<Int>>> {
      return null;
   }

   public fun getEbookFavoriteList(params: MutableMap<String, Any>) {
   }

   public fun getEbookFavoriteListData(): LiveData<Result<EbookFavouriteListData>> {
      return null;
   }

   public fun getEbookGuanZhuList(params: MutableMap<String, Any>) {
   }

   public fun getEbookGuanZhuListData(): LiveData<Result<EbookGuanZhuData>> {
      return null;
   }

   public fun getEbookGuanZhuListZan(params: MutableMap<String, Any?>) {
   }

   public fun getEbookGuanZhuListZanData(): LiveData<Result<String>> {
      return null;
   }

   public fun getEbookListCount() {
   }

   public fun getEbookListCountData(): LiveData<Result<EbookListCountModel>> {
      return null;
   }

   public fun getEbookPublish(params: MutableMap<String, Any>) {
   }

   public fun getEbookPublishData(): LiveData<Result<BaseModel<Void>>> {
      return null;
   }

   public fun getEbookPublishList(params: MutableMap<String, Any>) {
   }

   public fun getEbookPublishListData(): LiveData<Result<EbookBookListPublishData>> {
      return null;
   }

   public fun getEbookRecommendList(params: MutableMap<String, Any>) {
   }

   public fun getEbookView(params: MutableMap<String, Any?>) {
   }

   public fun getEbookViewData(): LiveData<Result<EbookViewModel>> {
      return null;
   }

   public fun getOtherEbookListCount(studentId: String) {
   }

   public fun getOtherEbookListCountData(): LiveData<Result<EbookListCountModel>> {
      return null;
   }

   public fun getOthersPeiYinHeaderInfo(params: MutableMap<String, Any?>) {
   }

   public fun getOthersPeiYinHeaderInfoData(): LiveData<Result<EbookTitleModel>> {
      return null;
   }

   public fun getOwnAchievement(studentId: String) {
   }

   public fun getPeiYinHeaderInfo() {
   }

   public fun getPeiYinHeadrData(): LiveData<Result<EbookTitleModel>> {
      return null;
   }

   public fun getRaceInfo() {
   }

   public fun getRaceInfoData(): LiveData<Result<GameModel>> {
      return null;
   }

   public fun getRegiserTime() {
   }

   public fun getRegiserTimeData(): LiveData<Result<RegistrationTimeTalentsShowModel>> {
      return null;
   }

   public fun listAttention(strAttentionId: String?, pageSize: Int, currentPageNum: Int) {
   }

   public fun listAttentionData(): LiveData<Result<EbookMainGuanzhuData>> {
      return null;
   }

   public fun listFans(strAttentionId: String?, pageSize: Int, currentPageNum: Int) {
   }

   public fun listFansData(): LiveData<Result<EbookMainGuanzhuData>> {
      return null;
   }

   public fun otherAttentionUpdate(params: MutableMap<String, Any?>) {
   }

   public fun otherAttentionUpdateData(): LiveData<Result<Int>> {
      return null;
   }

   companion object Companion private constructor() {
      public const val ATTENTION_UPDATE: String
      public const val EBOOK_DELETE: String
      public const val EBOOK_FAVORITE: String
      public const val EBOOK_FAVORITE_LIST: String
      public const val EBOOK_GUANZHU_LIST: String
      public const val EBOOK_GUANZHU_LIST_ZAN: String
      public const val EBOOK_LIST_COUNT: String
      public const val EBOOK_PUBLISH: String
      public const val EBOOK_PUBLISH_LIST: String
      public const val EBOOK_SPEICAL: String
      public const val EBOOK_VIEW: String
      public const val GET_RACE_INFO: String
      public const val LIST_ATTENTION: String
      public const val LIST_FANS_DATA: String
      public const val OTHERS_PEIYIN_HEADER_INFO: String
      public const val OTHER_ATTENTION_UPDATE: String
      public const val OTHER_EBOOK_LIST_COUNT: String
      public const val OWN_ACHIEVEMENT: String
      public const val PEIYIN_HEADER_INFO: String
      public const val RACE_INFO: String
      public const val REGISTER_TIME: String

   }
}
