package com.tpln.dub.book.net

import com.tpln.dub.book.model.DubAuthModel
import com.tpln.dub.book.model.DubGetHtmlModel
import com.tpln.dub.book.model.DubIpeiyinGoldModel
import com.tpln.dub.book.model.DubUploadModel
import com.tpln.dub.book.model.UpLoadInsert
import com.tpln.network.entity.BaseModel
import okhttp3.RequestBody
import retrofit2.http.POST

interface DubBookService {
   @POST("english-book-web/studentFavoriteBook/insert")
   public abstract suspend fun favoriteBook(requestBody: RequestBody): BaseModel<Void> {
   }

   @POST("english-ebook-web/studentEbook/getbookAuth")
   public abstract suspend fun getBookAuth(requestBody: RequestBody): BaseModel<DubAuthModel> {
   }

   @POST("english-book-web/book/getHtmlPath")
   public abstract suspend fun getBookHtmlPath(requestBody: RequestBody): BaseModel<DubGetHtmlModel> {
   }

   @POST("english-gold-web/goldRewardDetail/immediateGoldReward")
   public abstract suspend fun goldReward(requestBody: RequestBody): BaseModel<DubIpeiyinGoldModel> {
   }

   @POST("english-book-web/uploadReadLog/insert")
   public abstract suspend fun updateReadLog(requestBody: RequestBody): BaseModel<UpLoadInsert> {
   }

   @POST("english-book-web/uploadNewReadLog/insert")
   public abstract suspend fun updateReadLogNew(requestBody: RequestBody): BaseModel<UpLoadInsert> {
   }

   @POST("english-ebook-web/studentEbook/addEbook")
   public abstract suspend fun uploadResult(requestBody: RequestBody): BaseModel<DubUploadModel> {
   }
}
