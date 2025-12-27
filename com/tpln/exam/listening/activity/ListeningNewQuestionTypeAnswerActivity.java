package com.tpln.exam.listening.activity

import android.os.CountDownTimer
import android.view.View
import android.widget.TextView
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.core.router.provider.SmartGoHomeService
import com.tpln.core.router.provider.StatisticService
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil
import com.tpln.exam.databinding.ActivityListeningNewquestiontypeAnswerBinding
import com.tpln.exam.listening.bean.ListenEntity
import com.tpln.exam.listening.bean.QuestionJson
import com.tpln.exam.listening.callback.OnTimeOutCallback
import com.tpln.exam.listening.callback.ScreenObserver
import com.tpln.exam.listening.callback.ScreenStateListener
import com.tpln.exam.listening.dialog.TipsTwoBtnDialog
import com.tpln.exam.listening.viewmodel.ListeningAnswerViewModel
import com.tpln.exam.listening.widget.TpTimerView
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import com.tpln.question.entity.QuestionEntity
import java.util.Timer
import java.util.TimerTask

@Route(name = "听力新题型答题页", path = "/exam/listeningNewQuestionTypeAnswer")
class ListeningNewQuestionTypeAnswerActivity : UiStateActivity<ActivityListeningNewquestiontypeAnswerBinding>, OnTimeOutCallback, ScreenStateListener {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var answerQuestionEntity: MutableList<QuestionEntity>?
   private final var dialogShow: Boolean
   private final var endCountDownTimer: CountDownTimer?
   private final var endSurplusTime: Long
   private final var errorDialog: TipsTwoBtnDialog?
   private final var exitDialog: TipsTwoBtnDialog?
   private final var isAdvancedRetell: Int
   private final var isPlayed: Boolean
   private final var isScreenOn: Boolean
   private final var isShenTiTime: Boolean
   public final var listenEntity: ListenEntity?
      internal set
   private final var listenProgress: Int
   private final var listenProgressId: String
   private final var mScreenObserver: ScreenObserver?
   private final val mStatisticService: StatisticService
   private final var mediaPlayerUtil: MediaPlayerUtil
   private final var mp3Path: String?
   private final var newquestionType: Int
   private final var questionJsons: List<QuestionJson>?
   private final var questionProgress: Int
   private final var remainTime: Long?
   private final var resourcesType: String
   private final val smartService: SmartGoHomeService
   private final var startTask: TimerTask?
   private final var startTime: Long?
   private final var startTimer: Timer?
   private final var studentId: String
   private final var submitAnswer: TextView?
   private final var task: TimerTask?
   private final var timeView: TpTimerView?
   private final var timer: Timer?
   private final var titleString: String?
   private final var toastTimer: CountDownTimer?
   private final var totalTime: Long
   private final var tvStartTime: TextView?
   private final var tvSurplusTime: TextView?
   public final val viewModel: ListeningAnswerViewModel
      public final get() {
         return null;
      }

   private final var voiceStartTime: Int


   private fun backPresse() {
   }

   private fun examiningTime() {
   }

   @JvmStatic
   fun `initObserve$lambda-2$lambda-1`(var0: ListeningNewQuestionTypeAnswerActivity, var1: Result) {
   }

   private fun onPrepared() {
   }

   private fun playMp3() {
   }

   private fun resetTimes() {
   }

   private fun startAndEndTime() {
   }

   private fun stopAlltimes() {
   }

   private fun submitAnswer() {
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

   public open fun onBackPressed() {
   }

   protected open fun onDestroy() {
   }

   protected open fun onPause() {
   }

   protected open fun onResume() {
   }

   public open fun onScreenOff() {
   }

   public open fun onScreenOn() {
   }

   public open fun onTimeOut() {
   }

   public open fun onUserPresent() {
   }

   public fun saveQuestionResult(choiceOption: QuestionJson) {
   }
}
