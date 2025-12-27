package com.tpln.deepread.fragment

import android.os.Bundle
import android.view.View
import android.view.View.OnClickListener
import androidx.recyclerview.widget.LinearLayoutManager
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.deepread.adapter.QuizDetailAdapter
import com.tpln.deepread.adapter.QuizDetailAdapter.OnItemChangeListener
import com.tpln.deepread.alarm.OnTimerListener
import com.tpln.deepread.bean.ChoiceItem
import com.tpln.deepread.databinding.DrFragmentQuizDetailBinding
import com.tpln.deepread.utilsremote.SynObserver.OnSynController
import com.tpln.deepread.viewtoremote.SentenceHintDialog
import com.tpln.mvvm.fragment.StateLessFragment
import kotlin.jvm.internal.Intrinsics

class DrQuizDetailFragment : StateLessFragment<DrFragmentQuizDetailBinding> {
   @JvmStatic
   public DrQuizDetailFragment.Companion Companion = new DrQuizDetailFragment.Companion(null);
   @JvmStatic
   private java.lang.String TAG;

   private final var bookID: String?
   private final var currentAlarmTime: Int
   private final var duration: Int
   public final var isLoading: Boolean
      internal set
   private final var lastExerciseID: String?
   private final var layoutManager: LinearLayoutManager?
   private final var mAdapter: QuizDetailAdapter?
   private final val mAdapterOnItemChangeListener: OnItemChangeListener
   private final var mDatas: List<ChoiceItem>?
   private final var mImageReviewDialog: SentenceHintDialog?
   private final val mOnClickListener: OnClickListener
   private final var mOnItemChangeListener: com.tpln.deepread.activity.DrQuizDetailActivity.OnItemChangeListener?
   private final val mOnSynController: OnSynController
   private final val mOnTimerListener: OnTimerListener
   private final var totalCount: Int

   @JvmStatic
   fun {
      var var0: java.lang.String = DrQuizDetailFragment.class.getSimpleName();
      Intrinsics.f(var0, "DrQuizDetailFragment::class.java.simpleName");
      TAG = var0;
   }


   private fun dissImageReviewDialog() {
   }

   private fun enabledSubmit(isEnabled: Boolean) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `mOnClickListener$lambda-1`(var0: DrQuizDetailFragment, var1: View) {
   }

   private fun registerScreen() {
   }

   private fun submitData() {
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

   public open fun onDestroyView() {
   }

   public open fun onResume() {
   }

   public open fun onViewCreated(view: View, savedInstanceState: Bundle?) {
   }

   public fun setDatas(bookID: String?, duration: Int, list: List<ChoiceItem>?) {
   }

   public fun setOnItemChangeListener(listener: com.tpln.deepread.activity.DrQuizDetailActivity.OnItemChangeListener?) {
   }

   public fun showImgReview(path: String?) {
   }

   companion object Companion private constructor() {
      private final val TAG: String

   }
}
