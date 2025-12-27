package com.tpln.deepread.activity.base

import android.content.res.AssetFileDescriptor
import android.os.Handler
import android.os.Message
import android.view.OrientationEventListener
import android.view.View
import android.view.View.OnClickListener
import androidx.databinding.ViewDataBinding
import androidx.fragment.app.Fragment
import com.google.gson.Gson
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil
import com.tpln.deepread.activity.DrMainActivity
import com.tpln.deepread.bean.DeepReadData
import com.tpln.deepread.bean.ReadStatusModel
import com.tpln.deepread.dialog.EnglishBaseDialog
import com.tpln.deepread.dialog.OnDialogClickListener
import com.tpln.deepread.fragment.DrVideoFragment
import com.tpln.deepread.impl.OnDismissListener
import com.tpln.deepread.model.DrViewModel
import com.tpln.deepread.utilsremote.SynObserver.OnSynController
import com.tpln.deepread.view.MenuPopupWindow
import com.tpln.deepread.viewtoremote.SentenceHintDialog
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result.Success
import java.lang.ref.WeakReference
import kotlin.jvm.internal.Intrinsics

abstract class BaseDrMainActivity<T extends ViewDataBinding> : UiStateActivity<T> {
   @JvmStatic
   public BaseDrMainActivity.Companion Companion = new BaseDrMainActivity.Companion(null);
   @JvmStatic
   private java.lang.String TAG;

   private final var autoOrientation: Boolean
   public final var bookname: String?
      internal set
   private final var currentBookId: String?
   private final var englishBaseDialog: EnglishBaseDialog?
   private final var hasCover: Boolean
   private final var initTime: Long
   private final var isCanSeek: Boolean
   private final var keySentence: String?
   public final var mEntrance: Boolean
      internal set
   private final var mGson: Gson?
   private final var mImageReviewDialog: SentenceHintDialog?
   private final var mInitVideoStartProgress: Int
   private final var mMenuPopupWindow: MenuPopupWindow?
   private final val mOnClickListener: OnClickListener
   private final val mOnSynController: OnSynController
   private final val mOrientationHandler: com.tpln.deepread.activity.base.BaseDrMainActivity.MyHandler
      private final get() {
         return null;
      }

   private final var mPassGuide: Boolean
   public final var mRightRate: Int
      internal set
   private final var mediaPlayerUtil: MediaPlayerUtil?
   private final val mhandler: com.tpln.deepread.activity.base.BaseDrMainActivity.MyHandler
      private final get() {
         return null;
      }

   private final var orientationChangeListener: com.tpln.deepread.activity.base.BaseDrMainActivity.OrientationChangeListener?
   private final var readExtensiveFragment: Fragment?
   public final var readStatusModel: ReadStatusModel?
      internal set
   private final var studentID: String?
   private final var videoFragment: DrVideoFragment?
   private final var videoPlayAuth: String?
   public final val viewModel: DrViewModel
      public final get() {
         return null;
      }


   @JvmStatic
   fun {
      var var0: java.lang.String = DrMainActivity.class.getSimpleName();
      Intrinsics.f(var0, "DrMainActivity::class.java.getSimpleName()");
      TAG = var0;
   }

   private fun dealRightRate(readStatusModel: ReadStatusModel?) {
   }

   private fun getDrVideoPlayAuth(t: Success<*>, isScreenChange: Boolean) {
   }

   private fun getVideoInfo(videoId: String?) {
   }

   @JvmStatic
   fun `initView$lambda-5`(var0: BaseDrMainActivity) {
   }

   private fun loadAll() {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `mOnClickListener$lambda-7`(var0: BaseDrMainActivity, var1: View) {
   }

   @JvmStatic
   fun `onDestroy$lambda-11`(var0: BaseDrMainActivity) {
   }

   private fun onPadOrientationChange(isPortrait: Boolean) {
   }

   @JvmStatic
   fun `onPadOrientationChange$lambda-13`(var0: BaseDrMainActivity) {
   }

   @JvmStatic
   fun `onPadOrientationChange$lambda-14`(var0: BaseDrMainActivity) {
   }

   @JvmStatic
   fun `removeCover$lambda-12`(var0: BaseDrMainActivity) {
   }

   private fun setMmkvData() {
   }

   private fun showLoadingFragment() {
   }

   @JvmStatic
   fun `showPopOk$lambda-0`(var0: BaseDrMainActivity, var1: java.lang.String, var2: OnDismissListener) {
   }

   private fun startMediaPlayer(assetFileDescriptor: AssetFileDescriptor?) {
   }

   public open fun bindVm(): BaseViewModel? {
      return null;
   }

   public fun closeActivity() {
   }

   public fun dissImageReviewDialog() {
   }

   public fun exit() {
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public fun <V : View> getView(id: Int): V {
      return null;
   }

   public fun init() {
   }

   public open fun initArgus() {
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
   }

   public fun onBack(view: View?) {
   }

   public open fun onBackPressed() {
   }

   protected open fun onDestroy() {
   }

   public fun onMenuItemSelect(time: Int) {
   }

   protected open fun onPause() {
   }

   protected open fun onResume() {
   }

   public fun rePlay() {
   }

   public fun readExtensive(deepReadData: DeepReadData?, startTime: Int, isBottomReadDate: Boolean) {
   }

   public fun readExtensiveEnd() {
   }

   public fun removeCover() {
   }

   public open fun sensorsExposure() {
   }

   public fun setVoicePlay(isPlay: Boolean) {
   }

   public fun showDialog(desc: String?, leftText: String?, rightText: String?, mOnDialogClickListener: OnDialogClickListener?) {
   }

   public fun showImgReview(path: String?) {
   }

   public fun showPopOk(desc: String?, onDismissListener: OnDismissListener?) {
   }

   public fun updateExtensiveSentenceRead(currentSentenceIndex: Int) {
   }

   companion object Companion private constructor() {
      private final val TAG: String

   }

   class MyHandler(activity: BaseDrMainActivity<*>) : Handler {
      private final val mActivity: WeakReference<BaseDrMainActivity<*>>


      public open fun handleMessage(msg: Message) {
      }
   }

   inner class OrientationChangeListener : OrientationEventListener {
      BaseDrMainActivity<T> this$0;

      private final val landscape: Int
      private final var lastOrientationIs: Int
      private final val portrait: Int


      public open fun onOrientationChanged(p0: Int) {
      }
   }
}
