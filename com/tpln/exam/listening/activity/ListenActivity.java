package com.tpln.exam.listening.activity

import android.annotation.SuppressLint
import android.view.View
import com.alibaba.android.arouter.facade.annotation.Route
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.core.router.provider.EngineResultCallback
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil
import com.tpln.exam.databinding.ActivityListenBinding
import com.tpln.exam.listening.bean.ListenEntity
import com.tpln.exam.listening.bean.Mp3Bean
import com.tpln.exam.listening.dialog.TipsOneBtnDialog
import com.tpln.exam.listening.dialog.TipsTwoBtnDialog
import com.tpln.exam.listening.utils.CountTimeUtil
import com.tpln.exam.listening.utils.tts.SystemTextToSeechModel
import com.tpln.exam.listening.viewmodel.ListeningViewmodel
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result

@Route(name = "聆听页,目前只有i突破用，应试听力没有", path = "/exam/listen")
class ListenActivity : UiStateActivity<ActivityListenBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   public final val LISTEN_DURATIONL: Long
   public final var callback: EngineResultCallback?
      internal set
   private final var canBack: Boolean
   private final var currentIndex: Int
   private final var errorDialog: TipsTwoBtnDialog?
   private final var exitDialog: TipsTwoBtnDialog?
   public final var lastClickTime: Long
      internal set
   public final var lastPlayStatus: Boolean
      internal set
   private final var listenEntity: ListenEntity?
   private final var listenProgressId: String
   private final var listenReadPassScoreVue: Int
   private final var listeningId: String
   private final var listeningTimesVue: Int
   private final val mCountTimer: CountTimeUtil
   private final var mListenTime: Long
   private final var maxTime: Long
   private final var mediaPlayerUtil: MediaPlayerUtil
   private final var mp3List: MutableList<Mp3Bean>?
   public final var needPause: Boolean
      internal set
   private final var playStatu: Int?
   private final var playingBean: Mp3Bean?
   private final var provinceId: String
   private final var resourcesType: String
   private final var retellPassScoreVue: Int
   private final var retellTimesVue: Int
   private final var seniorRetellPassScoreVue: Int
   private final var seniorRetellTimesVue: Int
   private final var skipDialog: TipsTwoBtnDialog?
   private final var skipDialogFromISprint: TipsOneBtnDialog?
   private final var startDuration: Long
   private final var startValidTime: Long
   private final var studentId: String
   private final var textToSeechModel: SystemTextToSeechModel?
   private final var totalNum: String
   private final val viewModel: ListeningViewmodel
      private final get() {
         return null;
      }



   private fun changeImg() {
   }

   @JvmStatic
   fun `initObserve$lambda-1`(var0: ListenActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-2`(var0: ListenActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-4`(var0: ListenActivity, var1: Result) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `initView$lambda-5`(var0: ListenActivity, var1: View) {
   }

   private fun needPauseMp3() {
   }

   private fun onCompleted() {
   }

   @SuppressLint(["SetTextI18n"])
   private fun play() {
   }

   private fun preparePlayNext(next: Boolean): Boolean {
      return false;
   }

   private fun startOrPause() {
   }

   private fun uploadListenData() {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun bindVm(): BaseViewModel? {
      return null;
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun initData() {
   }

   @SuppressLint(["SetTextI18n"])
   public open fun initObserve() {
   }

   public open fun initView() {
   }

   public open fun isKeepScreenOn(): Boolean {
      return true;
   }

   public open fun isShowRetryButton(): Boolean {
      return true;
   }

   public open fun keepScreenOnSpaceTime(): Long {
      return 0L;
   }

   public open fun onBackPressed() {
   }

   protected open fun onDestroy() {
   }

   protected open fun onPause() {
   }

   public open fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
   }

   protected open fun onResume() {
   }
}
