package com.tpln.deepread.model

import com.tpln.deepread.repository.DrOptionRankRepository
import com.tpln.mvvm.viewmodel.BaseViewModel

class DrOptionRankModel(drRepository: DrOptionRankRepository) : BaseViewModel {
   @JvmStatic
   public DrOptionRankModel.Companion Companion = new DrOptionRankModel.Companion(null);
   @JvmStatic
   public java.lang.String DETAIL_READ_BOOK_ID = "detailreadBookId";
   @JvmStatic
   public java.lang.String GET_COUNTRY_RANK = "get_country_rank";
   @JvmStatic
   public java.lang.String GET_EMBLEM_LIST = "GET_EMBLEM_LIST";
   @JvmStatic
   public java.lang.String GET_SELF_RANK = "get_self_rank";

   private final val drRepository: DrOptionRankRepository

   fun DrOptionRankModel() {
   }


   public fun getCountryRank(pageNo: Int, pageSize: Int) {
   }

   public fun getEmblemList() {
   }

   public fun getSelfRank() {
   }

   companion object Companion private constructor() {
      public const val DETAIL_READ_BOOK_ID: String
      public const val GET_COUNTRY_RANK: String
      public const val GET_EMBLEM_LIST: String
      public const val GET_SELF_RANK: String

   }
}
