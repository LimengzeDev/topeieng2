package com.tpln.enbook.picgame.activity

import android.annotation.SuppressLint
import android.app.Dialog
import android.content.BroadcastReceiver
import android.os.Bundle
import android.view.KeyEvent
import android.view.View
import android.view.View.OnClickListener
import androidx.collection.ArraySet
import com.alibaba.android.arouter.facade.annotation.Route
import com.opensource.svgaplayer.SVGAParser
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil
import com.tpln.core.utils.timing.TimingObserver
import com.tpln.enbook.databinding.EnbookActivityPicGameBinding
import com.tpln.enbook.picgame.bean.InsertModel
import com.tpln.enbook.picgame.bean.PicGameNew
import com.tpln.enbook.picgame.fragment.PicGameFragment
import com.tpln.enbook.picgame.fragment.PicGameOverFragment
import com.tpln.enbook.readBook.EnBookViewModel
import com.tpln.enbook.readBook.bean.PicGameModel
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel

@Route(name = "图片闯关", path = "/enbook/pic_game_aar")
class PicGameActivity : UiStateActivity<EnbookActivityPicGameBinding> {
   @JvmStatic
   public PicGameActivity.Companion Companion = new PicGameActivity.Companion(null);
   @JvmStatic
   private java.lang.String TAG = PicGameActivity.class.getSimpleName();
   @JvmStatic
   public int TYPE_NET_ERROR_NORMAL = 1000;
   @JvmStatic
   public int TYPE_NET_ERROR_RESULT = 2000;
   private java.lang.String[] splitTv;

   private final val KEY_TIME_COUNT_DOWN: String
   private final val SYN_ACTION_GAME_RETRY: String
   private final val SYN_ACTION_MP3_PLAY_END: String
   private final var aFailSize: Int
   private final var aRightSize: Int
   public final var answerCurreentRound: MutableList<Int>
      internal set
   public final var answerRemind: MutableList<Int>?
      internal set
   private final var bookId: String
   private final var bookJsonList: MutableList<PicGameModel>
   private final var bookLevel: Int
   private final var countDownTime: Long
   private final var currentList: ArraySet<PicGameModel>?
   private final var currentPosition: Int
   private final var currentPositionNum: Int
   private final var currentSize: Int
   private final var finishDialog: Dialog?
   private final var firstToThreeDialog: Dialog?
   private final var firstTreasureAnswerHow: Boolean
   private final var firstTreasureAnswerRight: Boolean
   private final var firstTreasureAnswerRule: Boolean
   private final var firstTreasureAnswerWrong: Boolean
   private final var firstTreasureSuccess: Boolean
   private final var firstTreasureTimes: Boolean
   private final var gameFragment: PicGameFragment?
   private final var gameOverFragment: PicGameOverFragment?
   private final var initTime: Long
   private final var isThroughReward: String
   private final var json: String?
   private final var mCountDownTime: Long
   private final val mOnClickListener: OnClickListener
   private final var mViewModel: EnBookViewModel?
   private final var mediaPlayerType: Int
   private final var mediaPlayerUtil: MediaPlayerUtil?
   private final var mp3Position: Int
   private final var netType: Int
   private final var parser: SVGAParser?
   private final var passValue: Int
   private final var perviewTime: Long
   private final var picGameModel: PicGameModel?
   private final var picGameNew: PicGameNew?
   private final var qSize: Int
   private final var readSecond: Int
   private final val receiver: BroadcastReceiver
   private final var rightDialog: Dialog?
   private final var score: Float
   private final var splitTv: Array<String>?
   private final var startTime: Long
   private final val timingObserver: TimingObserver
      private final get() {
         return null;
      }

   private final var treasureTimes: Int
   private final var wrongDialog: Dialog?


   private fun actionGameRetry() {
   }

   private fun actionMp3PlayEnd() {
   }

   private fun answerListener() {
   }

   @SuppressLint(["InflateParams"])
   private fun answerRight() {
   }

   @SuppressLint(["InflateParams"])
   private fun answerWrong(picModel: PicGameModel) {
   }

   private fun createCountDownTime() {
   }

   private fun executePicGame() {
   }

   @SuppressLint(["InflateParams"])
   private fun firstToThreeOrFour() {
   }

   @JvmStatic
   fun `initObserve$lambda-2`(var0: PicGameActivity, var1: InsertModel) {
   }

   @JvmStatic
   fun `initObserve$lambda-3`(var0: PicGameActivity, var1: InsertModel) {
   }

   private fun loadSvga(resource: String) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `mOnClickListener$lambda-17`(var0: PicGameActivity, var1: View) {
   }

   private fun mergeSamePicPath(list: MutableList<PicGameModel>) {
   }

   private fun obtainAchievement() {
   }

   private fun playEndFirstAnswerHow() {
   }

   private fun playEndFirstAnswerRight() {
   }

   private fun playEndFirstAnswerRule() {
   }

   private fun playEndFirstAnswerWrong() {
   }

   private fun playEndFirstToFour() {
   }

   private fun setIsClick(click: Boolean) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `showFinishDialog$lambda-26`(var0: PicGameActivity, var1: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `showFinishDialog$lambda-27`(var0: PicGameActivity, var1: View) {
   }

   private fun showGameEnd(isPass: Int) {
   }

   private fun showGameOver(score: Int, showType: Int, nextOperation: Int, changeModuleType: Boolean?, nextModuleName: String?) {
   }

   private fun showPicGame(currentList: ArraySet<PicGameModel>?) {
   }

   private fun splitMp3() {
   }

   private fun startMediaPlayer(url: String?) {
   }

   private fun startTiming() {
   }

   private fun stopTiming() {
   }

   private fun toCloseDialog(step: String) {
   }

   public open fun bindVm(): BaseViewModel? {
      return null;
   }

   public fun covertShowType(score: Int): Int {
      return 0;
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public fun init() {
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
   }

   protected open fun onCreate(savedInstanceState: Bundle?) {
   }

   protected open fun onDestroy() {
   }

   public open fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean {
      return false;
   }

   protected open fun onPause() {
   }

   protected open fun onResume() {
   }

   @SuppressLint(["InflateParams"])
   public fun showFinishDialog(isPause: Boolean) {
   }

   companion object Companion private constructor() {
      public final val TAG: String
      public const val TYPE_NET_ERROR_NORMAL: Int
      public const val TYPE_NET_ERROR_RESULT: Int

   }
}
