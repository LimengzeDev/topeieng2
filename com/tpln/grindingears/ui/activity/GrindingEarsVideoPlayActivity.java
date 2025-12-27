package com.tpln.grindingears.ui.activity

import android.annotation.SuppressLint
import android.content.BroadcastReceiver
import android.database.ContentObserver
import android.net.Uri
import android.os.Bundle
import android.view.KeyEvent
import android.view.View
import android.widget.RadioButton
import android.widget.RadioGroup
import com.alibaba.android.arouter.facade.annotation.Route
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.core.utils.ScreenStatusListener
import com.tpln.core.utils.net.NetChangeWatcher
import com.tpln.grindingears.bean.GEStudentConfigModel
import com.tpln.grindingears.bean.GEVideoDetail
import com.tpln.grindingears.bean.GEVideoInfo
import com.tpln.grindingears.bean.GeBaseListDataModel
import com.tpln.grindingears.databinding.ActivityGrindingEarsVideoPlayBinding
import com.tpln.grindingears.task.IMedTask
import com.tpln.grindingears.task.TaskInfo
import com.tpln.grindingears.ui.fragment.MedHorizontalFragment
import com.tpln.grindingears.utils.VideoTimer
import com.tpln.grindingears.viewmodel.GEVideoPlayViewModel
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.player.ali.utils.AliyunScreenMode
import com.tpln.view.dialog.DialogEnCommonInput
import com.tpln.view.dialog.EnCommonTipsDialog
import me.jessyan.autosize.internal.CancelAdapt

@Route(name = "视频详情", path = "/GrindingEars/detail")
class GrindingEarsVideoPlayActivity : UiStateActivity<ActivityGrindingEarsVideoPlayBinding>, CancelAdapt {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val BRIGHTNESS_ADJ_URI: Uri
   private final val BRIGHTNESS_MODE_URI: Uri
   private final val BRIGHTNESS_URI: Uri
   private final val BrightnessObserver: ContentObserver?
   public final val MIN_CLICK_DELAY_TIME: Int
   private final val PLANNER_ACTION_FINISH_ORDERLY_TASK: String
   public final val TAG: String
   private final var audioId: Long
   private final var audioLocked: Int
   private final var currentMode: AliyunScreenMode?
   private final var currentUserId: String?
   private final var filmID: Long
   private final var filmKind: Long
   private final var horType: Int
   private final var introduction: String?
   private final var isFirstLoad: Boolean
   private final var isGroupClick: Boolean
   private final var isInit: Boolean
   private final var isLoop: Boolean
   private final var isOpenShiTing: Boolean
   private final var isPageComplete: Boolean
   private final var isPlanner: Boolean
   private final var isRegistered: Boolean
   private final var isScreenOff: Boolean
   private final var lastAudioId: Long
   private final var lastClickTime: Long
   private final var mCurrentPage: Int
   private final val mHandleTimer: VideoTimer
   public final var mNetChangeWatcher: NetChangeWatcher
      internal set
   private final val mPlannerReceiver: BroadcastReceiver
   private final var medHorizontalFragment: MedHorizontalFragment?
   private final var medInfo: GEVideoInfo?
   private final var medTask: IMedTask?
   public final var netwifiDialog: EnCommonTipsDialog?
      internal set
   private final val pageSize: Int
   private final var pageType: Int
   private final var playPage: Int
   private final var playSelection: Int
   private final val screenStatusListener: ScreenStatusListener
   private final var selectGroupMap: MutableMap<Int, Int>
   private final var selectPosition: Int
   private final var serialDetailMap: MutableMap<Int, MutableList<GEVideoInfo>>
   private final var timeRequestType: Int
   private final var totalPage: Int
   private final var totalRows: Long
   private final var videoDuration: Long
   private final val viewModel: GEVideoPlayViewModel
      private final get() {
         return null;
      }



   private fun closeVideoTipQuest() {
   }

   private fun containsChinese(input: String): Boolean {
      return false;
   }

   private fun convertFragmentListWithTotalRows(size: Long) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `convertFragmentListWithTotalRows$lambda-14`(var0: GrindingEarsVideoPlayActivity, var1: RadioGroup, var2: Int) {
   }

   @SuppressLint(["SetTextI18n", "ResourceType"])
   private fun convertRadioButtonWithPageIndex(i: Int, size: Long): RadioButton {
      return null;
   }

   private fun dillPlayerScreen() {
   }

   private fun dissWifiDialog() {
   }

   private fun excuteSelectVideo() {
   }

   private fun handlerBundleRestore(savedInstanceState: Bundle?) {
   }

   private fun handoffVideo() {
   }

   private fun inisetOnPlayModeClickListener() {
   }

   @JvmStatic
   fun `initObserve$lambda-1`(var0: GrindingEarsVideoPlayActivity, var1: java.lang.String) {
   }

   @JvmStatic
   fun `initObserve$lambda-12`(var0: GrindingEarsVideoPlayActivity, var1: GeBaseListDataModel) {
   }

   @JvmStatic
   fun `initObserve$lambda-2`(var0: GrindingEarsVideoPlayActivity, var1: GEStudentConfigModel) {
   }

   @JvmStatic
   fun `initObserve$lambda-4`(var0: GrindingEarsVideoPlayActivity, var1: GEStudentConfigModel) {
   }

   @JvmStatic
   fun `initObserve$lambda-5`(var0: GrindingEarsVideoPlayActivity, var1: java.lang.String) {
   }

   @JvmStatic
   fun `initObserve$lambda-8`(var0: GrindingEarsVideoPlayActivity, var1: GEVideoDetail) {
   }

   @JvmStatic
   fun `initObserve$lambda-9`(var0: GrindingEarsVideoPlayActivity, var1: GEVideoDetail) {
   }

   private fun initTaskImpl(taskInfo: TaskInfo, medInfo: GEVideoInfo) {
   }

   private fun initVideoPlay() {
   }

   @JvmStatic
   fun `initVideoPlay$lambda-17`(var0: GrindingEarsVideoPlayActivity) {
   }

   @JvmStatic
   fun `initVideoPlay$lambda-19`(var0: GrindingEarsVideoPlayActivity) {
   }

   private fun isMainPlaner(): Boolean {
      return false;
   }

   private fun layoutGroup(i: Int, size: Long) {
   }

   private fun loadPage() {
   }

   private fun openShiTing() {
   }

   @JvmStatic
   fun `openShiTing$lambda-0`(var0: GrindingEarsVideoPlayActivity) {
   }

   private fun registPlannerReceiver() {
   }

   private fun registerOberver() {
   }

   private fun sendMedPlaySecondTime(finalTimeCount: Int, isFinishOnce: Boolean, currentTime: Long, stuLearningTimes: Int) {
   }

   private fun setFavorite(isSelect: Boolean) {
   }

   private fun showFragment(index: Int, horType: Int, selectPosition: Int, datas: MutableList<GEVideoInfo>) {
   }

   private fun stopVideo() {
   }

   private fun unregisterOberver() {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun bindAction() {
   }

   public open fun bindVm(): GEVideoPlayViewModel {
      return null;
   }

   public open fun getDialogLoadingIcon(): Int {
      return 0;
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

   public fun initWifiDilagConfig(): DialogEnCommonInput {
      return null;
   }

   public open fun isShowEmptyButton(): Boolean {
      return true;
   }

   public open fun isShowProtection(): Boolean {
      return true;
   }

   public open fun onBackPressed() {
   }

   protected open fun onCreate(savedInstanceState: Bundle?) {
   }

   @SuppressLint(["MissingSuperCall"])
   protected open fun onDestroy() {
   }

   public open fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
      return false;
   }

   protected open fun onPause() {
   }

   @SuppressLint(["MissingSuperCall"])
   protected open fun onResume() {
   }

   protected open fun onStop() {
   }
}
