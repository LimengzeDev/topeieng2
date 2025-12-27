package com.tpln.dub.studycircle.net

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
import com.tpln.dub.utils.WebUrlBean
import com.tpln.dub.video.model.EbookBookListPublishData
import com.tpln.network.entity.BaseModel
import okhttp3.RequestBody
import retrofit2.http.POST

interface StudyCircleService {
   @POST("english-ebook-web/studentAttention/update")
   public abstract suspend fun attentionUpdate(requestBody: RequestBody): BaseModel<Int> {
   }

   @POST("english-ebook-web/studentEbook/getOptimization")
   public abstract suspend fun eBookSpecial(requestBody: RequestBody): BaseModel<List<EBookSepicallModel>> {
   }

   @POST("english-ebook-web/studentEbook/get")
   public abstract suspend fun eBookView(requestBody: RequestBody): BaseModel<EbookViewModel> {
   }

   @POST("english-ebook-web/studentEbook/delete")
   public abstract suspend fun ebookDelete(requestBody: RequestBody): BaseModel<Void> {
   }

   @POST("english-ebook-web/studentEbookFavorite/update")
   public abstract suspend fun ebookFavorite(requestBody: RequestBody): BaseModel<Int> {
   }

   @POST("english-ebook-web/studentEbookFavorite/list")
   public abstract suspend fun ebookFavoriteList(requestBody: RequestBody): BaseModel<EbookFavouriteListData> {
   }

   @POST("english-ebook-web/studentAttention/listAttentionEBook")
   public abstract suspend fun ebookGuanZhuList(requestBody: RequestBody): BaseModel<EbookGuanZhuData> {
   }

   @POST("english-ebook-web/studentEbookUp/update")
   public abstract suspend fun ebookGuanZhuListZan(requestBody: RequestBody): BaseModel<String> {
   }

   @POST("english-ebook-web/studentEbook/publish")
   public abstract suspend fun ebookPublish(requestBody: RequestBody): BaseModel<Void> {
   }

   @POST("english-ebook-web/studentEbook/list")
   public abstract suspend fun ebookPublishList(requestBody: RequestBody): BaseModel<EbookBookListPublishData> {
   }

   @POST("english-ebook-web/studentEbookActivity/recommendListPage")
   public abstract suspend fun ebookRecommendList(requestBody: RequestBody): BaseModel<EbookGuanZhuData> {
   }

   @POST("english-ebook-web/studentEbook/count")
   public abstract suspend fun getEbookListCount(requestBody: RequestBody): BaseModel<EbookListCountModel> {
   }

   @POST("/english-race-web/style/getAchievementByStudentId")
   public abstract suspend fun getOwnAchievement(requestBody: RequestBody): BaseModel<DubAchievementInfo> {
   }

   @POST("english-ebook-web/studentAttention/get")
   public abstract suspend fun getPeiYinHeaderInfo(requestBody: RequestBody): BaseModel<EbookTitleModel> {
   }

   @POST("/english-race-web/race/getRaceInfo")
   public abstract suspend fun getRaceInfo(): BaseModel<GameModel> {
   }

   @POST("/tope-student-web/h5Url/get")
   public abstract suspend fun getWebUrl(): BaseModel<WebUrlBean> {
   }

   @POST("english-ebook-web/studentAttention/listAttention")
   public abstract suspend fun listAttention(requestBody: RequestBody): BaseModel<EbookMainGuanzhuData> {
   }

   @POST("english-ebook-web/studentAttention/listFans")
   public abstract suspend fun listFans(requestBody: RequestBody): BaseModel<EbookMainGuanzhuData> {
   }

   @POST("/english-race-web/style/getRegistrationTime")
   public abstract suspend fun registerTime(requestBody: RequestBody): BaseModel<RegistrationTimeTalentsShowModel> {
   }
}
