package com.tpln.dub.book.net

import com.tpln.dub.book.model.DubAuthModel
import com.tpln.dub.book.model.DubGetHtmlModel
import com.tpln.dub.book.model.DubIpeiyinGoldModel
import com.tpln.dub.book.model.DubUploadModel
import com.tpln.dub.book.model.UpLoadInsert
import com.tpln.mvvm.repo.BaseRepository
import com.tpln.network.entity.Result
import okhttp3.RequestBody

class DubBookRepository : BaseRepository<DubBookService> {
   public suspend fun favoriteBook(requestBody: RequestBody): Result<Void> {
      return null;
   }

   public suspend fun getBookAuth(requestBody: RequestBody): Result<DubAuthModel> {
      return null;
   }

   public suspend fun getBookHtmlPath(requestBody: RequestBody): Result<DubGetHtmlModel> {
      return null;
   }

   public suspend fun goldReward(requestBody: RequestBody): Result<DubIpeiyinGoldModel> {
      return null;
   }

   public suspend fun updateReadLog(requestBody: RequestBody): Result<UpLoadInsert> {
      return null;
   }

   public suspend fun updateReadLogNew(requestBody: RequestBody): Result<UpLoadInsert> {
      return null;
   }

   public suspend fun uploadResult(requestBody: RequestBody): Result<DubUploadModel> {
      return null;
   }
}
