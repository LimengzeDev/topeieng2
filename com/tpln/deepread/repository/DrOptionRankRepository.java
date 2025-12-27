package com.tpln.deepread.repository

import com.tpln.deepread.api.DrOptionRankService
import com.tpln.deepread.bean.BookState
import com.tpln.deepread.bean.DrCountryRankModel
import com.tpln.deepread.bean.DrLevelState
import com.tpln.deepread.bean.DrListBean
import com.tpln.deepread.bean.DrOptionBookDetail
import com.tpln.deepread.bean.DrSelfRankModel
import com.tpln.deepread.bean.Medal
import com.tpln.mvvm.repo.BaseRepository
import com.tpln.network.entity.Result
import java.util.ArrayList
import okhttp3.RequestBody

class DrOptionRankRepository : BaseRepository<DrOptionRankService> {
   public suspend fun doUnLockAction(body: RequestBody): Result<Any> {
      return null;
   }

   public suspend fun getCountryRank(body: RequestBody): Result<DrCountryRankModel> {
      return null;
   }

   public suspend fun getDetailReadLeveList(body: RequestBody): Result<ArrayList<DrLevelState>> {
      return null;
   }

   public suspend fun getDetailReadListById(bookId: String): Result<ArrayList<DrListBean>> {
      return null;
   }

   public suspend fun getDetailReadListByLevel(level: String): Result<ArrayList<BookState>> {
      return null;
   }

   public suspend fun getEmblemList(body: RequestBody): Result<MutableList<Medal>> {
      return null;
   }

   public suspend fun getIntensiveByLevel(body: RequestBody): Result<DrListBean> {
      return null;
   }

   public suspend fun getOptionBookDeail(detailreadBookId: String): Result<DrOptionBookDetail> {
      return null;
   }

   public suspend fun getSelfRank(body: RequestBody): Result<DrSelfRankModel> {
      return null;
   }

   public suspend fun postintensiveMainPage(body: RequestBody): Result<ArrayList<DrListBean>> {
      return null;
   }
}
