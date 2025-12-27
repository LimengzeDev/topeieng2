package com.tpln.module.personal.word

import androidx.lifecycle.LiveData
import com.tpln.module.personal.word.entry.WordModule
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result

class WordViewModel(wordRepository: WordRepository) : BaseViewModel {
   @JvmStatic
   public WordViewModel.Companion Companion = new WordViewModel.Companion(null);
   @JvmStatic
   public java.lang.String GET_HOME_WORD_LIST_DATA = "GET_HOME_WORD_LIST_DATA";

   private final val wordRepository: WordRepository

   fun WordViewModel() {
   }


   public fun cancelCollectWord(targetWord: String, module: Int, classSort: Int, callBack: (Boolean?) -> Unit) {
   }

   public fun getHomeWordList() {
   }

   public fun getHomeWordListData(): LiveData<Result<List<WordModule>>> {
      return null;
   }

   companion object Companion private constructor() {
      public const val GET_HOME_WORD_LIST_DATA: String

   }
}
