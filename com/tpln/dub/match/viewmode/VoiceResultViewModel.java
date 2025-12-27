package com.tpln.dub.match.viewmode

import androidx.lifecycle.LiveData
import com.tpln.dub.match.bean.DubFeatsMode
import com.tpln.dub.match.bean.VoiceResultModel
import com.tpln.dub.match.net.VoiceResultRepository
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result

class VoiceResultViewModel(voiceResultRepository: VoiceResultRepository) : BaseViewModel {
   @JvmStatic
   public VoiceResultViewModel.Companion Companion = new VoiceResultViewModel.Companion(null);
   @JvmStatic
   private java.lang.String USER_VIDEO_LIMIT_STATUS = "user_video_limit_status";
   @JvmStatic
   private java.lang.String VOICE_RESULT_DATA_DIALOG_DUB = "voice_result_data_dialog_dub";
   @JvmStatic
   private java.lang.String VOICE_RESULT_DATA_SETTLEMENT = "voice_result_data_settlement";

   public final val voiceResultRepository: VoiceResultRepository

   fun VoiceResultViewModel() {
   }


   public fun getDubFeats(studentEbookId: String) {
   }

   public fun getDubFeatsData(): LiveData<Result<DubFeatsMode>> {
      return null;
   }

   public fun getVoiceResult(studentEbookId: String) {
   }

   public fun getVoiceResultData(): LiveData<Result<VoiceResultModel>> {
      return null;
   }

   public fun uploadVideoLookSeconds(seconds: Int) {
   }

   public fun uploadVideoLookSecondsData(): LiveData<Result<Boolean>> {
      return null;
   }

   companion object Companion private constructor() {
      private const val USER_VIDEO_LIMIT_STATUS: String
      private const val VOICE_RESULT_DATA_DIALOG_DUB: String
      private const val VOICE_RESULT_DATA_SETTLEMENT: String

   }
}
