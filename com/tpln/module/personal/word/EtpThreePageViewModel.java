package com.tpln.module.personal.word

import com.tpln.module.personal.word.entry.Classify
import com.tpln.mvvm.viewmodel.PageViewModel
import com.tpln.network.entity.Result
import okhttp3.RequestBody

class EtpThreePageViewModel(wordRepository: WordRepository) : PageViewModel<java.util.List<? extends Classify>> {
   private final val wordRepository: WordRepository

   fun EtpThreePageViewModel() {
   }


   public fun cancelCollectWord(targetWord: String?, module: Int, classSort: Int, callBack: (Boolean?) -> Unit) {
   }

   public override fun getPageSize(): Int {
      return 0;
   }

   public override suspend fun remoteApiByPost(requestBody: RequestBody): Result<List<Classify>> {
      return null;
   }
}
