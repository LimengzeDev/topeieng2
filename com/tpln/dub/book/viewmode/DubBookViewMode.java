package com.tpln.dub.book.viewmode

import androidx.lifecycle.LiveData
import com.tpln.dub.book.model.DubAuthModel
import com.tpln.dub.book.model.DubGetHtmlModel
import com.tpln.dub.book.model.DubIpeiyinGoldModel
import com.tpln.dub.book.model.DubUploadModel
import com.tpln.dub.book.model.UpLoadInsert
import com.tpln.dub.book.net.DubBookRepository
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import com.tpln.network.entity.Result.Success

class DubBookViewMode(dubBookRepository: DubBookRepository) : BaseViewModel {
   @JvmStatic
   public DubBookViewMode.Companion Companion = new DubBookViewMode.Companion(null);
   @JvmStatic
   public java.lang.String FAVORITE_BOOK = "favoriteBook";
   @JvmStatic
   public java.lang.String GET_BOOK_AUTH = "getBookAuth";
   @JvmStatic
   public java.lang.String GET_BOOK_HTML_PATH = "getBookHtmlPath";
   @JvmStatic
   public java.lang.String GOLD_REWARD = "goldReward";
   @JvmStatic
   public java.lang.String UPDATE_READLOG = "updateReadLog";
   @JvmStatic
   public java.lang.String UPLOAD_RESULT = "uploadResult";

   private final val dubBookRepository: DubBookRepository

   fun DubBookViewMode() {
   }


   public fun favoriteBook(bookId: String, success: ((Success<Void>) -> Unit)?, error: (String?) -> Unit) {
   }

   public fun getBookAuth() {
   }

   public fun getBookAuthData(): LiveData<Result<DubAuthModel>> {
      return null;
   }

   public fun getBookHtmlPath(bookId: String) {
   }

   public fun getBookHtmlPathData(): LiveData<Result<DubGetHtmlModel>> {
      return null;
   }

   public fun goldReward() {
   }

   public fun goldRewardData(): LiveData<Result<DubIpeiyinGoldModel>> {
      return null;
   }

   public fun updateReadLog(json: String, success: (Success<UpLoadInsert>) -> Unit, error: (String?) -> Unit) {
   }

   public fun uploadResult(map: MutableMap<String, Any?>) {
   }

   public fun uploadResultData(): LiveData<Result<DubUploadModel>> {
      return null;
   }

   companion object Companion private constructor() {
      public const val FAVORITE_BOOK: String
      public const val GET_BOOK_AUTH: String
      public const val GET_BOOK_HTML_PATH: String
      public const val GOLD_REWARD: String
      public const val UPDATE_READLOG: String
      public const val UPLOAD_RESULT: String

   }
}
