package com.tpln.message.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.tpln.message.model.MainMesssageData
import com.tpln.message.repository.MessageRepository
import com.tpln.message.util.SingleLiveData
import com.tpln.mvvm.viewmodel.PageViewModel
import com.tpln.network.entity.Result
import com.tpln.network.entity.Result.Success
import okhttp3.RequestBody

class MsgViewModel(msgRepository: MessageRepository) : PageViewModel<java.util.List<? extends MainMesssageData>> {
   private final val _errorState: SingleLiveData<Any>
   private final val _masked: SingleLiveData<Success<Unit>>
   public final val errorState: LiveData<Any>
   public final val masked: LiveData<Success<Unit>>
   private final val msgRepository: MessageRepository
   public final val responseError: MutableLiveData<Pair<Boolean, String?>>

   fun MsgViewModel() {
   }


   public fun getMaskRead(messageReceiveID: String?) {
   }

   public override fun getPageSize(): Int {
      return 0;
   }

   public override suspend fun remoteApiByPost(requestBody: RequestBody): Result<List<MainMesssageData>> {
      return null;
   }
}
