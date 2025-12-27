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
import com.tpln.dub.video.model.EbookBookListPublishData
import com.tpln.mvvm.repo.BaseRepository
import com.tpln.network.entity.Result
import okhttp3.RequestBody

class StudyCircleRepository : BaseRepository<StudyCircleService> {
   public suspend fun attentionUpdate(requestBody: RequestBody): Result<Int> {
      return null;
   }

   public suspend fun eBookSpecial(requestBody: RequestBody): Result<List<EBookSepicallModel>> {
      return null;
   }

   public suspend fun eBookView(requestBody: RequestBody): Result<EbookViewModel> {
      return null;
   }

   public suspend fun ebookDelete(requestBody: RequestBody): Result<Void> {
      return null;
   }

   public suspend fun ebookFavorite(requestBody: RequestBody): Result<Int> {
      return null;
   }

   public suspend fun ebookFavoriteList(requestBody: RequestBody): Result<EbookFavouriteListData> {
      return null;
   }

   public suspend fun ebookGuanZhuList(requestBody: RequestBody): Result<EbookGuanZhuData> {
      return null;
   }

   public suspend fun ebookGuanZhuListZan(requestBody: RequestBody): Result<String> {
      return null;
   }

   public suspend fun ebookPublish(requestBody: RequestBody): Result<Void> {
      return null;
   }

   public suspend fun ebookPublishList(requestBody: RequestBody): Result<EbookBookListPublishData> {
      return null;
   }

   public suspend fun ebookRecommendList(requestBody: RequestBody): Result<EbookGuanZhuData> {
      return null;
   }

   public suspend fun getEbookListCount(requestBody: RequestBody): Result<EbookListCountModel> {
      return null;
   }

   public suspend fun getOwnAchievement(requestBody: RequestBody): Result<DubAchievementInfo> {
      return null;
   }

   public suspend fun getPeiYinHeaderInfo(requestBody: RequestBody): Result<EbookTitleModel> {
      return null;
   }

   public suspend fun getRaceInfo(): Result<GameModel> {
      return null;
   }

   public suspend fun listAttention(requestBody: RequestBody): Result<EbookMainGuanzhuData> {
      return null;
   }

   public suspend fun listFans(requestBody: RequestBody): Result<EbookMainGuanzhuData> {
      return null;
   }

   public suspend fun registerTime(requestBody: RequestBody): Result<RegistrationTimeTalentsShowModel> {
      return null;
   }
}
