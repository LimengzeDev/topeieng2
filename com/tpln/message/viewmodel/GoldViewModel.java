package com.tpln.message.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.tpln.message.model.NameValuePairs
import com.tpln.message.repository.MessageRepository
import com.tpln.message.util.SingleLiveData
import com.tpln.mvvm.viewmodel.PageViewModel
import com.tpln.network.entity.Result
import com.tpln.network.entity.Result.Success
import okhttp3.RequestBody

class GoldViewModel(msgRepository: MessageRepository) : PageViewModel<java.util.List<? extends NameValuePairs>> {
   private final val _errorState: SingleLiveData<Any>
   private final val _gold: SingleLiveData<Success<Unit>>
   private final val _goldSum: SingleLiveData<Success<Int>>
   public final val allGold: LiveData<Success<Unit>>
   public final val errorState: LiveData<Any>
   private final val msgRepository: MessageRepository
   private final val responseError: MutableLiveData<Pair<Boolean, String?>>
   public final val unreceivedGoldNum: LiveData<Success<Int>>

   fun GoldViewModel() {
   }


   public override fun getPageSize(): Int {
      return 0;
   }

   public fun goldReceive(rewardDetailID: String, callBack: (Boolean?) -> Unit) {
   }

   public override suspend fun remoteApiByPost(requestBody: RequestBody): Result<List<NameValuePairs>> {
      return null;
   }

   public fun requestAllGold() {
   }

   public fun unreceivedGoldSum() {
   }
}
