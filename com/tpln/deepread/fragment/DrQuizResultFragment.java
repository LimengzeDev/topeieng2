package com.tpln.deepread.fragment

import android.os.Bundle
import android.text.SpannableStringBuilder
import android.view.View
import android.view.View.OnClickListener
import com.google.gson.Gson
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.core.router.provider.StatisticService
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil
import com.tpln.deepread.activity.DrQuizDetailActivity
import com.tpln.deepread.bean.ChoiceItem
import com.tpln.deepread.bean.cache.DrQuizItem
import com.tpln.deepread.databinding.DrFragmentQuizResultBinding
import com.tpln.deepread.model.DrResultModel
import com.tpln.deepread.question.circlebar.OnCircleBarListener
import com.tpln.deepread.utilsremote.SynObserver.OnSynController
import com.tpln.deepread.viewtoremote.SentenceHintDialog
import com.tpln.mvvm.fragment.UiStateFragment
import com.tpln.mvvm.viewmodel.BaseViewModel
import kotlin.jvm.internal.Intrinsics
import org.json.JSONObject

class DrQuizResultFragment : UiStateFragment<DrFragmentQuizResultBinding> {
   @JvmStatic
   private java.lang.String CJ_EXCELLENT = "Excellent!";
   @JvmStatic
   private java.lang.String CJ_GOOD = "Good!";
   @JvmStatic
   public DrQuizResultFragment.Companion Companion = new DrQuizResultFragment.Companion(null);
   @JvmStatic
   public java.lang.String LIST_REFRESH = "list_refresh";
   @JvmStatic
   private java.lang.String TAG;
   @JvmStatic
   private int TYPE_EX = 0;
   @JvmStatic
   private int TYPE_GOOD = 1;
   @JvmStatic
   private int TYPE_SEC = 2;

   private final var audio: String?
   private final var bookID: String?
   private final var drQuizDetailActivity: DrQuizDetailActivity?
   private final var initTime: Long
   private final var items: Int
   private final var jsonObject: JSONObject?
   private final var letTime: Int
   private final var mEntrance: Boolean
   private final var mGson: Gson?
   private final var mImageReviewDialog: SentenceHintDialog?
   private final val mOnCircleBarListener: OnCircleBarListener
   private final val mOnClickListener: OnClickListener
   private final val mOnSynController: OnSynController
   private final var mPassGuide: Boolean
   private final val mStatisticService: StatisticService?
   private final var mediaPlayerUtil: MediaPlayerUtil?
   private final var oldRightRate: Int
   private final var quizAnswers: List<DrQuizItem>?
   private final var quizQuestions: List<ChoiceItem>?
   private final val quizTime: Int
   private final var rightRate: Int
   private final var studentID: String?
   public final val viewModel: DrResultModel
      public final get() {
         return null;
      }


   @JvmStatic
   fun {
      var var0: java.lang.String = DrQuizResultFragment.class.getSimpleName();
      Intrinsics.f(var0, "DrQuizResultFragment::class.java.simpleName");
      TAG = var0;
   }


   private fun dissImageReviewDialog() {
   }

   private fun initResultView() {
   }

   private fun ivVoce(isPlay: Boolean) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `mOnClickListener$lambda-5`(var0: DrQuizResultFragment, var1: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `onViewCreated$lambda-0`(var0: DrQuizResultFragment, var1: View) {
   }

   private fun reTryLetStartRead() {
   }

   private fun sendMsgToOptionList() {
   }

   private fun showDialog() {
   }

   private fun startMediaPlayer(path: String?) {
   }

   @JvmStatic
   fun `startMediaPlayer$lambda-2`(var0: DrQuizResultFragment, var1: java.lang.String) {
   }

   public open fun bindVm(): BaseViewModel {
      return null;
   }

   public fun exit() {
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
   }

   public open fun onDestroy() {
   }

   public open fun onDestroyView() {
   }

   public open fun onPause() {
   }

   public open fun onViewCreated(view: View, savedInstanceState: Bundle?) {
   }

   public fun setDatas(jsonObject: JSONObject?, studentID: String?, bookID: String?) {
   }

   public fun setEntrance(isEntrance: Boolean) {
   }

   public fun setOldRightRate(rate: Int) {
   }

   public fun setPassGuide(isGuide: Boolean) {
   }

   public fun setQuizAnswers(quizAnswers: List<DrQuizItem>?) {
   }

   public fun setQuizQuestions(quizQuestions: List<ChoiceItem>?) {
   }

   public fun showImgReview(path: String?) {
   }

   companion object Companion private constructor() {
      private const val CJ_EXCELLENT: String
      private const val CJ_GOOD: String
      public const val LIST_REFRESH: String
      private final val TAG: String
      private const val TYPE_EX: Int
      private const val TYPE_GOOD: Int
      private const val TYPE_SEC: Int


      public fun conversionSingleLineSize(fistText: String, sendText: String, firstSize: Int, secondSize: Int): SpannableStringBuilder {
         return null;
      }

      public fun conversionSingleLineSize(fistText: String, sendText: String, thridText: String, scoreType: Int): SpannableStringBuilder {
         return null;
      }
   }
}
