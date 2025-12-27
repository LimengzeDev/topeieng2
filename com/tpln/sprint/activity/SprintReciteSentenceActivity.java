package com.tpln.sprint.activity

import android.graphics.Typeface
import android.media.MediaPlayer
import android.view.KeyEvent
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.core.router.provider.LexiconProvider
import com.tpln.core.utils.timing.TimingObserver
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.question.entity.ListenReadEntity
import com.tpln.sprint.databinding.SprintItemReciteSentenceBinding
import com.tpln.sprint.databinding.SprintReciteSentenceActivityLayoutBinding
import com.tpln.sprint.viewmodel.SprintReciteTrainModel
import com.tpln.view.adapter.BaseRVSimpleAdapter
import com.tpln.xsengine.interfaces.TPXsEngineListener

@Route(name = "i冲刺 复述段落", path = "/sprint/reciteSentence")
class SprintReciteSentenceActivity : UiStateActivity<SprintReciteSentenceActivityLayoutBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var clickPosition: Int
   private final var headingId: String
   private final var isAllmood: Boolean
   private final var isEvaluation: Boolean
   private final var isSettlement: Int
   private final var ivEnd: ImageView?
   private final var ivPlay: ImageView?
   private final var ivStart: ImageView?
   private final var lexiconContent: String
   private final var lexiconPosition: Int
   private final var lexiconProvider: LexiconProvider?
   private final var mIsRecord: Boolean
   private final val mTPXsEngineListener: TPXsEngineListener
   private final var mediaPlayer: MediaPlayer?
   private final var sentenceNumber: Long
   private final var serverName: String
   private final val sprintReciteSentenceAdapter: BaseRVSimpleAdapter<ListenReadEntity, SprintItemReciteSentenceBinding>
      private final get() {
         return null;
      }

   private final var startTime: Long
   private final var sumTime: Long
   private final var textContent: String
   private final var timingObserver: TimingObserver?
   private final var typeFace: Typeface?
   private final val viewModel: SprintReciteTrainModel
      private final get() {
         return null;
      }

   private final var wordCount: Long
   private final var wordNumber: Long


   private fun backDialogShow() {
   }

   private fun playAudio(
      position: Int,
      audioPath: String,
      content: TextView,
      ivPlay: ImageView,
      ivPlayStart: ImageView,
      ivPlayEnd: ImageView,
      replaceMoodText: String?,
      moodWords: List<String>?
   ) {
   }

   @JvmStatic
   fun `playAudio$lambda-8$lambda-4`(
      var0: SprintReciteSentenceActivity,
      var1: ImageView,
      var2: ImageView,
      var3: ImageView,
      var4: Int,
      var5: java.lang.String,
      var6: MediaPlayer,
      var7: MediaPlayer
   ) {
   }

   @JvmStatic
   fun `playAudio$lambda-8$lambda-6`(var0: SprintReciteSentenceActivity, var1: ImageView, var2: TextView, var3: MediaPlayer) {
   }

   @JvmStatic
   fun `playAudio$lambda-8$lambda-6$lambda-5`(var0: ImageView, var1: TextView) {
   }

   @JvmStatic
   fun `playAudio$lambda-8$lambda-7`(var0: SprintReciteSentenceActivity, var1: MediaPlayer, var2: Int, var3: Int): Boolean {
      return false;
   }

   private fun playBeep() {
   }

   @JvmStatic
   fun `playBeep$lambda-10`(var0: SprintReciteSentenceActivity, var1: MediaPlayer) {
   }

   @JvmStatic
   fun `playBeep$lambda-11`(var0: SprintReciteSentenceActivity, var1: MediaPlayer) {
   }

   @JvmStatic
   fun `playBeep$lambda-12`(var0: SprintReciteSentenceActivity, var1: MediaPlayer, var2: Int, var3: Int): Boolean {
      return false;
   }

   private fun sendTimeData() {
   }

   private fun startEvaluation() {
   }

   private fun stopXsEngineOutResult() {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun bindVm(): BaseViewModel {
      return null;
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun initArgus() {
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
   }

   public open fun isKeepScreenOn(): Boolean {
      return true;
   }

   public open fun keepScreenOnSpaceTime(): Long {
      return 0L;
   }

   protected open fun onDestroy() {
   }

   public open fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
      return false;
   }

   protected open fun onPause() {
   }

   protected open fun onStop() {
   }

   public open fun resumeRemoteData() {
   }
}
