package com.tpln.deepread.fragment

import android.animation.AnimatorSet
import android.os.Bundle
import android.os.Handler
import android.text.SpannableStringBuilder
import android.util.LongSparseArray
import android.view.View
import android.widget.TextView
import com.aliyun.player.source.VidAuth
import com.tpln.deepread.activity.base.BaseDrMainActivity
import com.tpln.deepread.alarm.OnTimerListener
import com.tpln.deepread.bean.DeepReadData
import com.tpln.deepread.bean.MidReward
import com.tpln.deepread.bean.ProgressListData
import com.tpln.deepread.bean.StateAnswer
import com.tpln.deepread.databinding.DrFragmentVideoBinding
import com.tpln.deepread.impl.OnQuestionListener
import com.tpln.deepread.model.DrViewModel
import com.tpln.deepread.question.QuestionFactory
import com.tpln.deepread.utils.DeepReadProgressUtils
import com.tpln.mvvm.fragment.UiStateFragment
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.player.ali.widget.AliyunVodPlayerView
import com.tpln.player.ali.widget.AliyunVodPlayerView.OnRePlayClickListener
import com.tpln.player.ali.widget.AliyunVodPlayerView.OnTimeExpiredErrorListener
import kotlin.jvm.internal.Intrinsics

class DrVideoFragment : UiStateFragment<DrFragmentVideoBinding> {
   @JvmStatic
   public DrVideoFragment.Companion Companion = new DrVideoFragment.Companion(null);
   @JvmStatic
   private java.lang.String TAG;

   private final var animSet: AnimatorSet?
   public final var autoOrientation: Boolean
      internal set
   private final var bookID: String
   private final var countTime: Int
   public final var currentTime: Int
      internal set
   private final var dataSparseArray: LongSparseArray<ProgressListData>?
   private final var deepReadData: DeepReadData?
   private final var deepReadProgressUtils: DeepReadProgressUtils
   private final var drMainActivity: BaseDrMainActivity<*>?
   private final var errorsNum: Int
   private final var exerciseType: String?
   private final var isAnswer: Boolean
   private final var isCanSeek: Boolean
   private final var isFavorite: Int
   private final var isLocatingTarget: Boolean
   private final var isRepeat: Boolean
   private final var items: Int
   private final var keyMemory: String
   public final var lastProgress: Int
      internal set
   private final var mCurrentIsQuize: Boolean
   public final var mCurrentPlayFlag: Int
      internal set
   private final var mEntrance: Boolean
   private final val mHandler: Handler
   public final var mIsScreenChange: Boolean
      internal set
   private final var mLastVideoPlayIsPlaying: Boolean
   private final val mOnPreparedListener: <unrepresentable>
   private final val mOnQuestionListener: OnQuestionListener
   private final val mOnRePlayClickListener: OnRePlayClickListener
   private final val mOnTimerListener: OnTimerListener
   public final var mOutTimeExpiredErrorListener: OnTimeExpiredErrorListener
      internal set
   private final var mPassGuide: Boolean
   private final var mTitle1: String
   private final var mTitle2: String
   private final var playDomainInternation: String?
   private final var progressType: Int
   private final var questionFactory: QuestionFactory?
   private final var requestType: Int
   private final var speedNum: Int
   private final var stateAnswer: StateAnswer?
   private final var studentID: String?
   private final var txStartTime: Long
   private final var txView: View?
   private final var vidAuth: VidAuth?
   private final var videoAuth: String?
   private final var videoID: String?
   private final var videoSpeedIsShow: Boolean
   private final var videoTotalDuration: Int
   private final var videoView: AliyunVodPlayerView?
   public final val viewModel: DrViewModel
      public final get() {
         return null;
      }


   @JvmStatic
   fun {
      var var0: java.lang.String = DrVideoFragment.class.getSimpleName();
      Intrinsics.f(var0, "DrVideoFragment::class.java.simpleName");
      TAG = var0;
   }


   private fun addGoldCoinsAnim(goldNum: Int, view: TextView) {
   }

   private fun clearStatus() {
   }

   private fun conversionSingleLineSize(fistText: String, sendText: String): SpannableStringBuilder? {
      return null;
   }

   private fun getRightRate(): Int {
      return 0;
   }

   private fun handleStateContent(proData: ProgressListData) {
   }

   private fun handleStateContentExerciseType(exerciseType: String, deepReadData: DeepReadData) {
   }

   private fun handleStateContentType(contentType: Int, deepReadData: DeepReadData, startTime: Int) {
   }

   private fun handleSubmit(isTimeEnd: Boolean) {
   }

   @JvmStatic
   fun `handleSubmit$lambda-12`(var0: DrVideoFragment) {
   }

   private fun initPlayerController() {
   }

   private fun initVideoLayoutViews() {
   }

   @JvmStatic
   fun `initVideoLayoutViews$lambda-8`(var0: DrVideoFragment) {
   }

   @JvmStatic
   fun `initVideoLayoutViews$lambda-9`(var0: DrVideoFragment) {
   }

   private fun isShowMainBottomRead(duration: Long) {
   }

   @JvmStatic
   fun `mOnRePlayClickListener$lambda-11`(var0: DrVideoFragment) {
   }

   @JvmStatic
   fun `mOutTimeExpiredErrorListener$lambda-10`(var0: DrVideoFragment) {
   }

   private fun prepareFun() {
   }

   private fun reTryHandleState(isTimeEnd: Boolean) {
   }

   private fun removeActCover() {
   }

   private fun setResult(isRight: Boolean) {
   }

   private fun setSpeedNum(type: Int) {
   }

   private fun submitData(isTimeEnd: Boolean) {
   }

   @JvmStatic
   fun `submitData$lambda-13`(var0: DrVideoFragment) {
   }

   @JvmStatic
   fun `submitData$lambda-14`(var0: DrVideoFragment) {
   }

   @JvmStatic
   fun `submitData$lambda-15`(var0: DrVideoFragment) {
   }

   private fun updateGoldNum(midReward: MidReward) {
   }

   @JvmStatic
   fun `updateGoldNum$lambda-17`(var0: DrVideoFragment, var1: Int) {
   }

   @JvmStatic
   fun `updateGoldNum$lambda-18`(var0: DrVideoFragment) {
   }

   private fun videoShowChange(isShow: Boolean) {
   }

   @JvmStatic
   fun `videoStart$lambda-16`(var0: DrVideoFragment) {
   }

   public open fun bindVm(): BaseViewModel? {
      return null;
   }

   public fun changeLandScreen() {
   }

   public fun changePlayerScreenMode() {
   }

   public fun changeProtRaitScreen() {
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public fun getSaveProgress(type: Int, intensiveEntrance: Boolean, loadingSource: Int?) {
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
   }

   public fun locatingTarget(time: Long) {
   }

   public open fun onDestroy() {
   }

   public open fun onDestroyView() {
   }

   public open fun onDetach() {
   }

   public open fun onResume() {
   }

   public open fun onStop() {
   }

   public open fun onViewCreated(view: View, savedInstanceState: Bundle?) {
   }

   public fun refreshFavorite(isFavorite: Int) {
   }

   public fun requestGoldNum(requestType: Int) {
   }

   public fun setAuthInfo(Auth: String?) {
   }

   public fun setCoverTitles(title1: String?, title2: String?) {
   }

   public fun setEntrance(isEntrance: Boolean) {
   }

   public fun setItems(items: Int) {
   }

   public fun setPassGuide(isGuide: Boolean) {
   }

   public fun setVideoAuth(
      bookID: String,
      isFavorite: Int,
      videoID: String?,
      videoAuth: String?,
      isCanSeek: Boolean,
      currentTime: Int,
      lastTime: Int,
      mplayDomainInternation: String?,
      isFromScreenChange: Boolean
   ) {
   }

   public fun showQuiz(type: Int) {
   }

   public fun videoPause() {
   }

   public fun videoStart() {
   }

   companion object Companion private constructor() {
      private final val TAG: String

   }
}
