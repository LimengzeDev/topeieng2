package com.tpln.deepread.api

import com.tpln.deepread.bean.BookState
import com.tpln.deepread.bean.DrCountryRankModel
import com.tpln.deepread.bean.DrLevelState
import com.tpln.deepread.bean.DrListBean
import com.tpln.deepread.bean.DrOptionBookDetail
import com.tpln.deepread.bean.DrSelfRankModel
import com.tpln.deepread.bean.Medal
import com.tpln.network.entity.BaseModel
import java.util.ArrayList
import okhttp3.RequestBody
import retrofit2.http.Headers
import retrofit2.http.POST

interface DrOptionRankService {
   @Headers(["apiServiceBusName:user"])
   @POST("english-book-web/intensiveBook/intensiveBookUnLock")
   public abstract suspend fun doUnLockAction(requestBody: RequestBody?): BaseModel<Any> {
   }

   @Headers(["apiServiceBusName:user"])
   @POST("english-book-web/intensiveRead/intensiveRank")
   public abstract suspend fun getCountryRank(requestBody: RequestBody?): BaseModel<DrCountryRankModel> {
   }

   @Headers(["apiServiceBusName:user"])
   @POST("english-book-web/intensiveBook/getDetailReadLeveList")
   public abstract suspend fun getDetailReadLeveList(requestBody: RequestBody?): BaseModel<ArrayList<DrLevelState>> {
   }

   @Headers(["apiServiceBusName:user"])
   @POST("english-book-web/intensiveBook/getDetailReadListById/{bookId}")
   public abstract suspend fun getDetailReadListById(bookId: String?): BaseModel<ArrayList<DrListBean>> {
   }

   @Headers(["apiServiceBusName:user"])
   @POST("english-book-web/intensiveBook/getDetailReadListByLevel/{level}")
   public abstract suspend fun getDetailReadListByLevel(level: String?): BaseModel<ArrayList<BookState>> {
   }

   @Headers(["apiServiceBusName:user"])
   @POST("english-book-web/intensiveRead/medalList")
   public abstract suspend fun getEmblemList(requestBody: RequestBody?): BaseModel<MutableList<Medal>> {
   }

   @Headers(["apiServiceBusName:user"])
   @POST("english-book-web/intensiveBook/getIntensiveByLevel")
   public abstract suspend fun getIntensiveByLevel(requestBody: RequestBody?): BaseModel<DrListBean> {
   }

   @Headers(["apiServiceBusName:user"])
   @POST("english-book-web/intensiveBook/getByIntensiveBookId/{intensiveBookId}")
   public abstract suspend fun getOptionBookDetail(detailreadBookId: String?): BaseModel<DrOptionBookDetail> {
   }

   @Headers(["apiServiceBusName:user"])
   @POST("english-book-web/intensiveRead/personRank")
   public abstract suspend fun getSelfRank(requestBody: RequestBody?): BaseModel<DrSelfRankModel> {
   }

   @Headers(["apiServiceBusName:user"])
   @POST("english-book-web/intensiveBook/intensiveMainPage")
   public abstract suspend fun postintensiveMainPage(requestBody: RequestBody?): BaseModel<ArrayList<DrListBean>> {
   }
}
