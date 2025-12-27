package com.tpln.dub.studycircle.activity

import android.annotation.SuppressLint
import android.content.Intent
import android.view.View
import android.view.View.OnClickListener
import android.widget.LinearLayout
import androidx.fragment.app.Fragment
import com.alibaba.android.arouter.facade.annotation.Route
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.dub.BaseDubActivity
import com.tpln.dub.databinding.DubActivityEbookOtherMainBinding
import com.tpln.dub.match.bean.DubAchievementInfo
import com.tpln.dub.studycircle.adapter.OtherMainFragmentAdapter
import com.tpln.dub.studycircle.model.EbookListCountModel
import com.tpln.dub.studycircle.model.EbookTitleModel
import com.tpln.dub.studycircle.viewmode.StudyCircleViewMode
import com.tpln.dub.widget.DeleteOrPublishDialog
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import java.util.ArrayList

@Route(name = "i配音他人配音主页", path = "/dub/circle/ebookothermain")
class EbookOtherMainActivity : BaseDubActivity<DubActivityEbookOtherMainBinding>, OnClickListener {
   open public java.util.Map<Integer, View> _$_findViewCache;

   public final var currentPosition: Int
      internal set
   private final val data: Unit
      private final get() {
         return null;
      }

   public final val dialog: DeleteOrPublishDialog?
      public final get() {
         return null;
      }

   private final val fragments: ArrayList<Fragment>
   private final var isAttention: String?
   private final var isFirst: Boolean
   private final var mContainer: LinearLayout?
   private final var mDialog: DeleteOrPublishDialog?
   private final val mViewModel: StudyCircleViewMode
      private final get() {
         return null;
      }

   private final var otherMainFragmentAdapter: OtherMainFragmentAdapter?
   private final var strAttentionId: String


   private fun assignViews() {
   }

   private fun bindAchiInfo(data: DubAchievementInfo?) {
   }

   private fun bindData(data: EbookTitleModel?) {
   }

   private fun bindWorkCount(model: EbookListCountModel?) {
   }

   private fun getGuanzhu() {
   }

   @JvmStatic
   fun `initObserve$lambda-15`(var0: EbookOtherMainActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-16`(var0: EbookOtherMainActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-17`(var0: EbookOtherMainActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-18`(var0: EbookOtherMainActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-19`(var0: EbookOtherMainActivity, var1: Result) {
   }

   private fun showData() {
   }

   private fun showError() {
   }

   private fun showNone() {
   }

   private fun updateAllCount() {
   }

   @SuppressLint(["UseCompatLoadingForDrawables"])
   private fun updateTabStyle(selected: Int) {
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

   public open fun onBackPressed() {
   }

   @SensorsDataInstrumented
   public open fun onClick(v: View) {
   }

   protected open fun onDestroy() {
   }

   protected open fun onNewIntent(intent: Intent?) {
   }

   protected open fun onResume() {
   }

   public open fun setTag(): String {
      return null;
   }
}
