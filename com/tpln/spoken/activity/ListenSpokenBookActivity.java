package com.tpln.spoken.activity

import android.content.BroadcastReceiver
import android.content.Intent
import android.media.MediaPlayer
import android.os.Handler
import android.os.Message
import android.view.View
import android.view.View.OnClickListener
import android.widget.ImageView
import android.widget.RelativeLayout
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.core.utils.libffmpeg.ZipMode
import com.tpln.core.utils.libffmpeg.ZipMode.DialogListBean
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import com.tpln.spoken.adapter.GetLongClickListener
import com.tpln.spoken.adapter.ListenSpokenListViewAdapter
import com.tpln.spoken.api.SpokenViewModel
import com.tpln.spoken.databinding.ActivityOnlylistenSpokenBinding
import com.tpln.spoken.listener.DialogInterface
import com.tpln.view.dialog.BaseLoadingDialog
import java.io.File
import java.io.FileInputStream
import java.lang.ref.WeakReference

class ListenSpokenBookActivity : UiStateActivity<ActivityOnlylistenSpokenBinding>, OnClickListener, GetLongClickListener {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var HIDE_COLOR: Int
   private final val KAudioMp3: String
   private final val KIndexInList: String
   private final val KMesWhatZero: Int
   private final val KMp3: String
   private final val KText: String
   private final val KTimeBegin: String
   private final val KTimeEnd: String
   private final val KVideo: String
   private final val KVideoJson: String
   private final val KWav: String
   private final val KZip: String
   private final val KZipTemp: String
   private final var bIsReading: Boolean
   private final var baseLoadingDialog: BaseLoadingDialog?
   private final val bookContentList: MutableList<Map<String, String>>
   private final var bookName: String?
   private final var bookPwd: String
   private final var bookVersion: String
   private final var dialogListBeen: List<DialogListBean>?
   private final var displayContent: MutableMap<String, String>
   private final val displayContentList: MutableList<Map<String, String>>
   private final var downPath: String?
   private final var file: File?
   private final var fis: FileInputStream?
   private final var getCurrentBookId: String
   private final var getIsFavorite: Int
   private final val handler: Handler
   private final var isLoop: Boolean
   private final var isRecordTime: Boolean
   private final var iv_back: ImageView?
   private final var level: Int
   private final var listenTime: Long
   private final var mIsFirstSpoken: Boolean
   private final var mIsShowText: Boolean
   private final var mLayoutTitleRight: RelativeLayout?
   private final var mPlayPosition: Int
   private final var mRunnable: Runnable
   private final var mTitleRight: ImageView?
   private final var mUnBookPath: String
   private final var mediaPlayer: MediaPlayer?
   private final var receiver: BroadcastReceiver
   private final var spokenVideo_adapter: ListenSpokenListViewAdapter?
   private final val spokenViewModel: SpokenViewModel
      private final get() {
         return null;
      }

   private final var wordFrequency: Int
   private final var zipMode: ZipMode?


   private fun acquireWakeLock() {
   }

   private fun assignViews() {
   }

   private fun changeListenMode() {
   }

   private fun disProcess() {
   }

   private fun downloadBook(downPath: String?, bookId: String?, bookVersion: String, level: Int, bookName: String?, bookPwd: String) {
   }

   private fun getReadBookPath(bookId: String, bookVersion: String, bookPwd: String, downPath: String?, level: Int, bookName: String?): String? {
      return null;
   }

   private fun getSentenceNum(strWord: String, start: Int, text: String): Int {
      return 0;
   }

   private fun getVoicePath(video: String): String? {
      return null;
   }

   @JvmStatic
   fun `initObserve$lambda-1`(var0: ListenSpokenBookActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-2`(var0: ListenSpokenBookActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-3`(var0: ListenSpokenBookActivity, var1: Result) {
   }

   private fun loadDa() {
   }

   private fun loadDataBook() {
   }

   private fun pause() {
   }

   private fun play() {
   }

   @JvmStatic
   fun `play$lambda-11`(var0: ListenSpokenBookActivity, var1: MediaPlayer) {
   }

   @JvmStatic
   fun `play$lambda-12`(var0: ListenSpokenBookActivity, var1: MediaPlayer) {
   }

   @JvmStatic
   fun `play$lambda-13`(var0: ListenSpokenBookActivity, var1: MediaPlayer, var2: Int, var3: Int): Boolean {
      return false;
   }

   private fun playFavoriteAnim(isFavorite: Boolean) {
   }

   private fun positionHide(readingText: String?, position: Int, color: Int) {
   }

   private fun readUserAgreementFromAsset(assetName: String) {
   }

   @JvmStatic
   fun `readUserAgreementFromAsset$lambda-8$lambda-7`(var0: java.lang.String, var1: ListenSpokenBookActivity) {
   }

   private fun releaseWakeLock() {
   }

   private fun removeReadiedBook(bookDownLoadPath: String, bookVersion: String?): Int {
      return 0;
   }

   private fun removeReadiedBookZIP(bookDownLoadPath: String, bookVersion: String?): Int {
      return 0;
   }

   private fun setFavoriteStatus() {
   }

   private fun showDetailDialog() {
   }

   @JvmStatic
   fun `showDetailDialog$lambda-4`(var0: ListenSpokenBookActivity, var1: Any, var2: DialogInterface) {
   }

   private fun showExitDialog() {
   }

   @JvmStatic
   fun `showExitDialog$lambda-17`(var0: ListenSpokenBookActivity, var1: Any, var2: DialogInterface) {
   }

   @JvmStatic
   fun `showExitDialog$lambda-18`(var0: Any, var1: DialogInterface) {
   }

   private fun showProgressDialog(s: String) {
   }

   private fun start() {
   }

   private fun updateListenTime() {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun allSentence(allstr: String?) {
   }

   public open fun bindVm(): BaseViewModel {
      return null;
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

   protected open fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
   }

   public open fun onBackPressed() {
   }

   @SensorsDataInstrumented
   public open fun onClick(v: View) {
   }

   protected open fun onDestroy() {
   }

   protected open fun onPause() {
   }

   protected open fun onResume() {
   }

   public fun setStartReading(bIsStart: Boolean) {
   }

   public open fun setTag(): String {
      return null;
   }

   public fun stop() {
   }

   class MyHandler(activity: ListenSpokenBookActivity) : Handler {
      private final val weakReference: WeakReference<ListenSpokenBookActivity>


      public open fun handleMessage(msg: Message) {
      }
   }
}
