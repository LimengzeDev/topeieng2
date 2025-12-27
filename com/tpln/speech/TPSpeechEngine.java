package com.tpln.speech

import android.os.Handler
import com.tencent.aai.AAIClient
import com.tencent.aai.auth.AbsCredentialProvider
import com.tencent.aai.listener.AudioRecognizeResultListener
import com.tencent.aai.listener.AudioRecognizeStateListener
import com.tencent.aai.listener.AudioRecognizeTimeoutListener
import com.tencent.aai.model.AudioRecognizeRequest
import com.tencent.aai.model.type.AudioRecognizeConfiguration
import com.tpln.core.router.provider.SpeechEngineCallback
import com.tpln.speech.interfaces.TPSpeechEngineInitListener
import java.io.DataOutputStream
import java.util.HashMap
import java.util.concurrent.ExecutorService

open class TPSpeechEngine private constructor() {
   @JvmStatic
   public TPSpeechEngine.Companion Companion = new TPSpeechEngine.Companion(null);
   @JvmStatic
   private TPSpeechEngineInitListener mInitListener;
   @Volatile
   @JvmStatic
   private TPSpeechEngine mInstance;

   public final var aaiClient: AAIClient?
      internal set
   private final val audioRecognizeResultlistener: AudioRecognizeResultListener
   private final val audioRecognizeStateListener: AudioRecognizeStateListener
   public final val audioRecognizeTimeoutListener: AudioRecognizeTimeoutListener
   public final val convertNumMode: Int
   public final var credentialProvider: AbsCredentialProvider?
      internal set
   public final var currentRequestId: Int
      internal set
   public final var dataOutputStream: DataOutputStream?
      internal set
   private final var engineRunning: Boolean
   public final var fileName: String?
      internal set
   public final var filePath: String?
      internal set
   public final val filterDirty: Int
   public final val filterModal: Int
   public final val filterPunc: Int
   public final var handler: Handler
      internal set
   public final var initState: Int
      internal set
   public final var isSaveAudioRecordFiles: Boolean
      internal set
   private final var localVoiceFunType: TPSpeechFunType
   private final var mBookId: String?
   private final var mCurrentIndex: Int
   public final var mDisableRepeatStart: Boolean
      internal set
   public final var mExecutorService: ExecutorService?
      internal set
   public final var mIsRecording: Boolean
      internal set
   private final var mListener: HashMap<String, SpeechEngineCallback?>
   public final val openSilentDetectTimeOut: Boolean
   public final val openVad: Int
   private final var userId: String


   private fun callback(speechType: TPSpeechEngineType, value: Any?, code: Int, message: String?) {
   }

   @JvmStatic
   fun `callback$lambda-7`(var0: TPSpeechEngine, var1: TPSpeechEngineType, var2: Any, var3: java.lang.String) {
   }

   @JvmStatic
   fun `cancelAudioRecognize$lambda-4`(var0: TPSpeechEngine) {
   }

   private fun convertVoiceFile() {
   }

   private fun dismissLoading() {
   }

   @JvmStatic
   fun `dismissLoading$lambda-1`() {
   }

   private fun initEngine() {
   }

   private fun showLoading() {
   }

   @JvmStatic
   fun `showLoading$lambda-0`() {
   }

   @JvmStatic
   fun `startAudioRecognize$lambda-2`(var0: TPSpeechEngine, var1: AudioRecognizeRequest, var2: AudioRecognizeConfiguration) {
   }

   @JvmStatic
   fun `stopAudioRecognize$lambda-3`(var0: TPSpeechEngine) {
   }

   public open fun cancelAudioRecognize() {
   }

   public fun deleteVoiceFile() {
   }

   public open fun disableRepeatStart() {
   }

   public open fun isRecording(): Boolean {
      return false;
   }

   public fun remove() {
   }

   public fun setListener(listener: SpeechEngineCallback?): TPSpeechEngine {
      return null;
   }

   public open fun startAudioRecognize() {
   }

   public open fun stopAudioRecognize() {
   }

   public open fun updateWavPath(speechFunType: TPSpeechFunType, bookId: String?): TPSpeechEngine {
      return null;
   }

   companion object Companion private constructor() {
      private final var mInitListener: TPSpeechEngineInitListener?
      public final var mInstance: TPSpeechEngine?
         internal set


      public fun getInstance(): TPSpeechEngine {
         return null;
      }

      public fun getInstance(initListener: TPSpeechEngineInitListener?): TPSpeechEngine {
         return null;
      }
   }
}
