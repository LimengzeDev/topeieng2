package com.tpln.deepread.model

import androidx.lifecycle.MutableLiveData
import com.tpln.deepread.bean.DrListBean
import com.tpln.deepread.bean.DrOptionBookDetail
import com.tpln.deepread.bean.IntensiveMessageVo
import com.tpln.deepread.repository.DrOptionRankRepository
import com.tpln.mvvm.viewmodel.BaseViewModel
import java.util.ArrayList

class DrListViewModel(reporitry: DrOptionRankRepository) : BaseViewModel {
   @JvmStatic
   public DrListViewModel.Companion Companion = new DrListViewModel.Companion(null);
   @JvmStatic
   private java.lang.String GET_DETAIL_READ_LEVEL_BY_LEVEL = "get_detail_read_level_by_level";
   @JvmStatic
   private java.lang.String GET_DETAIL_READ_LEVEL_LIST = "get_detail_read_level_list";
   @JvmStatic
   private java.lang.String GET_DETAIL_READ_LIST_BY_ID = "get_detail_read_list_by_id";
   @JvmStatic
   private java.lang.String GET_INTENSIVE_PAGE = "get_intensive_page";
   @JvmStatic
   private java.lang.String GET_MAIN_PAGE = "get_main_page";
   @JvmStatic
   private java.lang.String GET_OPTION_DETAIL = "get_option_detail";
   @JvmStatic
   private java.lang.String UN_LOCK_PAGE = "un_lock_page";

   public final var currentMaxLevel: Int
      internal set
   public final val drBookDeailLiveData: MutableLiveData<DrOptionBookDetail>
   public final val drListLiveData: MutableLiveData<ArrayList<IntensiveMessageVo>>
   public final var drallTitlelist: ArrayList<IntensiveMessageVo>
      internal set
   public final var drlistfist: ArrayList<DrListBean>
      internal set
   public final val errorLiveData: MutableLiveData<String>
   public final var isListTop: Boolean
      internal set
   public final var lastReadIndex: Int
      internal set
   public final var mcurrentBookLevel: Int
      internal set
   private final val reporitry: DrOptionRankRepository

   fun DrListViewModel() {
   }


   public fun doUnLockAction(bookLevel: Int) {
   }

   public fun getDetailReadLeveList() {
   }

   public fun getDetailReadListById(bookId: String) {
   }

   public fun getDetailReadListByLevel(level: String) {
   }

   public fun getIntensiveByLevel(currentBookLevel: Int, isDown: Boolean) {
   }

   public fun getOptionBookDeail(detailreadBookId: String) {
   }

   public fun parseData(t: Any): ArrayList<IntensiveMessageVo> {
      return null;
   }

   public fun parseDateList(oldList: ArrayList<DrListBean>): ArrayList<IntensiveMessageVo> {
      return null;
   }

   public fun postintensiveMainPage(currentBookLevel: Int) {
   }

   companion object Companion private constructor() {
      public final val GET_DETAIL_READ_LEVEL_BY_LEVEL: String
      public final val GET_DETAIL_READ_LEVEL_LIST: String
      public final val GET_DETAIL_READ_LIST_BY_ID: String
      public final val GET_INTENSIVE_PAGE: String
      public final val GET_MAIN_PAGE: String
      public final val GET_OPTION_DETAIL: String
      public final val UN_LOCK_PAGE: String

   }
}
