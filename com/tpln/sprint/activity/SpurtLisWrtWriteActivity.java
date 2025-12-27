package com.tpln.sprint.activity

import android.content.Intent
import android.graphics.Typeface
import android.view.MotionEvent
import android.view.View
import com.alibaba.android.arouter.facade.annotation.Route
import com.luck.picture.lib.entity.LocalMedia
import com.tpln.core.databinding.ViewNavigationBarBinding
import com.tpln.core.router.provider.StatisticService
import com.tpln.core.utils.ScreenStatusListener
import com.tpln.mvvm.activity.UiBarStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import com.tpln.sprint.activity.image.LocalMediaImg
import com.tpln.sprint.bean.Paragraph
import com.tpln.sprint.bean.SprintUpdateReturnBean
import com.tpln.sprint.databinding.SprintItemPic2Binding
import com.tpln.sprint.databinding.SpurtLayoutListwritWriteBinding
import com.tpln.sprint.utils.EnsprintTimer
import com.tpln.sprint.utils.writeresult.compress.DiffResult
import com.tpln.sprint.viewmodel.ListWritViewModel
import com.tpln.view.adapter.adapterHelper.BaseQuickAdapter
import com.tpln.view.adapter.adapterHelper.viewholder.BaseDataBindingHolder
import com.tpln.view.dialog.LoadingDialog
import java.util.ArrayList
import kotlinx.coroutines.CoroutineScope

@Route(name = "听写训练默写界面", path = "/listenwrit/write")
class SpurtLisWrtWriteActivity : UiBarStateActivity<SpurtLayoutListwritWriteBinding> {
   @JvmStatic
   public int COMMIT = 0;
   @JvmStatic
   public int COMMITTING = 1;
   @JvmStatic
   public int COMMIT_SECOND = 2;
   @JvmStatic
   public int CORRECTING = 3;
   @JvmStatic
   public SpurtLisWrtWriteActivity.Companion Companion = new SpurtLisWrtWriteActivity.Companion(null);
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var buttonType: Int
   private final var diffResult: DiffResult?
   private final val dp10: Int
   private final var escapeSeconds: Int
   private final var guideInfoContent: String
   private final lateinit var header: ViewNavigationBarBinding
   private final var isAddOne: Boolean
   public final var isShowDialog: Boolean
      internal set
   private final var item: Paragraph?
   private final val loadingDialog: LoadingDialog
      private final get() {
         return null;
      }

   private final val mScreenStatusListener: ScreenStatusListener
      private final get() {
         return null;
      }

   private final val mStatisticService: StatisticService?
   private final var picList: ArrayList<LocalMediaImg>
   private final val scope: CoroutineScope
   private final val sprintPicAdapter: BaseQuickAdapter<LocalMediaImg, BaseDataBindingHolder<SprintItemPic2Binding>>
      private final get() {
         return null;
      }

   private final var sprintUpdateReturnBean: SprintUpdateReturnBean?
   private final var timer: EnsprintTimer?
   private final var typeFace: Typeface?
   private final val viewModel: ListWritViewModel
      private final get() {
         return null;
      }



   private fun backHome() {
   }

   private fun backPreview() {
   }

   private fun backUpdate(userWrite: String?) {
   }

   private fun commitPic() {
   }

   private fun deleteByPath(localMedia: LocalMedia) {
   }

   private fun deletePic(position: Int) {
   }

   private suspend fun initCompareDiffStr(rightText: String): DiffResult {
      return null;
   }

   @JvmStatic
   fun `initObserve$lambda-8`(var0: SpurtLisWrtWriteActivity, var1: Result) {
   }

   @JvmStatic
   fun `initView$lambda-12$lambda-10`(var0: View, var1: MotionEvent): Boolean {
      return false;
   }

   @JvmStatic
   fun `initView$lambda-14$lambda-13`(var0: SpurtLisWrtWriteActivity, var1: BaseQuickAdapter, var2: BaseQuickAdapter, var3: View, var4: Int) {
   }

   private fun noPass() {
   }

   private fun pass() {
   }

   private fun sendHomeBus() {
   }

   private fun sendPreviewBus() {
   }

   private fun setBtnText(strId: Int) {
   }

   private fun setStartTime() {
   }

   private fun stopTimer() {
   }

   private fun toNext(nextUnit: Int, subjectType: Int) {
   }

   private fun toNextUnit() {
   }

   private fun toWriteResult(type: Int) {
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

   public open fun isShowRight(): Boolean {
      return true;
   }

   protected open fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
   }

   public open fun onBackClick() {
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

   protected open fun onStart() {
   }

   protected open fun onStop() {
   }

   public fun onSubmit(v: View) {
   }

   public open fun providerHeaderBinding(headerBinding: ViewNavigationBarBinding) {
   }

   public open fun setNavigationBarBgRes(): Int {
      return 0;
   }

   public open fun setRightDrawable(): Int {
      return 0;
   }

   public open fun setTextColor(): Int {
      return 0;
   }

   public open fun setTextTitle(): Int {
      return 0;
   }

   companion object Companion private constructor() {
      public const val COMMIT: Int
      public const val COMMITTING: Int
      public const val COMMIT_SECOND: Int
      public const val CORRECTING: Int

   }
}
