package com.readapp.its.activity

import android.annotation.SuppressLint
import android.media.AudioManager
import android.view.KeyEvent
import android.view.View
import android.view.View.OnClickListener
import com.readapp.its.fragment.MediaSetFragment
import com.readapp.its.helper.upload.UploadParams
import com.readapp.its.model.ItsGetAuthMode
import com.readapp.its.model.PaperAction
import com.readapp.its.receiver.EngBroadcastReceiver
import com.readapp.its.viewmodel.ItsViewModel
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.refactor.databinding.ActivityExamDetailBinding
import com.tpln.view.dialog.LoadingDialog
import java.util.ArrayList

class ItsExamDetailActivityKt : UiStateActivity<ActivityExamDetailBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   public final val ACTION_TYPE_CURRENT: Int
   public final val ACTION_TYPE_NEXT: Int
   public final val ACTION_TYPE_PREVIOUS: Int
   private final val NET_RECORD: Int
   private final val TYPE_DO_EXAM_NO: Int
   private final val TYPE_DO_EXAM_RESULT: Int
   private final val TYPE_DO_EXAM_YES: Int
   private final var actionType: Int
   private final var audioManager: AudioManager?
   private final var doExamType: Int
   private final var hearSpeakID: String?
   private final var isReordAnim: Boolean
   private final var isUploadFinish: Boolean
   private final val itsModel: ItsViewModel
      private final get() {
         return null;
      }

   private final val listUpload: MutableList<UploadParams>
   private final val listener: OnClickListener
   private final val loadingDialog: LoadingDialog
      private final get() {
         return null;
      }

   private final var mCurrentWhat: Int
   private final var mIsResetTest: Boolean
   private final var mapCache: MutableMap<Int, PaperAction>
   private final var mediaPlayerUtil: MediaPlayerUtil?
   private final var mediaSetFragment: MediaSetFragment?
   private final var pageType: Int
   private final var position: Int
   private final var receiver: EngBroadcastReceiver?
   private final var recordPosition: Int


   @Throws(java/lang/Exception::class)
   private fun answerResult(isUpload: Boolean) {
   }

   private fun checkPermissions() {
   }

   @Throws(java/lang/Exception::class)
   private fun doContinue() {
   }

   private fun doUploadResult() {
   }

   private fun excuteAudio(paperAction: PaperAction) {
   }

   @JvmStatic
   fun `excuteAudio$lambda-24$lambda-23`(var0: ItsExamDetailActivityKt, var1: PaperAction) {
   }

   private fun excuteScript() {
   }

   private fun excuteVideo(paperAction: PaperAction) {
   }

   @JvmStatic
   fun `excuteVideo$lambda-21$lambda-20`(var0: ActivityExamDetailBinding) {
   }

   private fun excuteWait(paperAction: PaperAction) {
   }

   private fun excuteWeb() {
   }

   private fun executePaperAction() {
   }

   private fun executePratise(paperAction: PaperAction) {
   }

   private fun executeRecord(paperAction: PaperAction) {
   }

   @JvmStatic
   fun `executeRecord$lambda-28$lambda-27`(var0: ActivityExamDetailBinding, var1: PaperAction, var2: ItsExamDetailActivityKt) {
   }

   private fun executeRecordInt(paperAction: PaperAction) {
   }

   private fun executeRecordStart(paperAction: PaperAction) {
   }

   private fun exit() {
   }

   private fun hideMediaSet() {
   }

   private fun init() {
   }

   @JvmStatic
   fun `init$lambda-1`(var0: ItsExamDetailActivityKt) {
   }

   @JvmStatic
   fun `init$lambda-1$lambda-0`(var0: ItsExamDetailActivityKt, var1: java.util.List) {
   }

   @JvmStatic
   fun `initObserve$lambda-31`(var0: ItsExamDetailActivityKt, var1: ItsGetAuthMode) {
   }

   @JvmStatic
   fun `initView$lambda-5$lambda-4$lambda-3`(var0: ActivityExamDetailBinding, var1: PaperAction, var2: ItsExamDetailActivityKt) {
   }

   @SuppressLint(["SetTextI18n"])
   private fun kongzhi(v: View) {
   }

   @JvmStatic
   fun `kongzhi$lambda-10$lambda-9`(var0: java.lang.String) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `listener$lambda-8`(var0: ItsExamDetailActivityKt, var1: View) {
   }

   private fun loadAll(msg: MutableList<PaperAction>) {
   }

   private fun mediaPlayController(v: View) {
   }

   private fun registerTransactionObserver() {
   }

   private fun requestupload() {
   }

   private fun showBackDialog(content: String) {
   }

   private fun showMediaSet() {
   }

   private fun showNetErrorDialog() {
   }

   @SuppressLint(["SetTextI18n"])
   private fun synActionCountTimer(arrayList: ArrayList<*>) {
   }

   private fun synActionCountTimerFinish() {
   }

   private fun synActionRecordFinish(uploadParams: UploadParams) {
   }

   private fun unRegisterTransactionObserver() {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun bindVm(): BaseViewModel {
      return null;
   }

   public fun getDuration(): Int {
      return 0;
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

   public open fun isShowProtection(): Boolean {
      return false;
   }

   protected open fun onDestroy() {
   }

   public open fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
      return false;
   }

   protected open fun onPause() {
   }

   protected open fun onResume() {
   }

   public fun release() {
   }
}
