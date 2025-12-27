package com.tpln.module.personal.word

import com.tpln.bookassist.translate.TranslateEntity
import com.tpln.module.personal.word.entry.Word
import com.tpln.mvvm.viewmodel.PageViewModel
import com.tpln.network.entity.Result
import okhttp3.RequestBody

class EtpFivePageViewModel(wordRepository: WordRepository) : PageViewModel<java.util.List<? extends java.lang.String>> {
   private final val wordRepository: WordRepository

   fun EtpFivePageViewModel() {
   }


   public fun cancelCollectWord(targetWord: String, module: Int, classSort: Int, callBack: (Boolean?) -> Unit) {
   }

   public override fun getPageSize(): Int {
      return 0;
   }

   public override suspend fun remoteApiByPost(requestBody: RequestBody): Result<List<String>> {
      return null;
   }

   public fun wordEtpSearch(targetWord: String, callBack: (Word?) -> Unit) {
   }

   public fun wordSearch(targetWord: String, callBack: (TranslateEntity?) -> Unit) {
   }
}
