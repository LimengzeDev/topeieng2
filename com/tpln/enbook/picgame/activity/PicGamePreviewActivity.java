package com.tpln.enbook.picgame.activity

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Handler
import android.os.Message
import android.view.MotionEvent
import android.view.View
import android.widget.ImageView
import androidx.fragment.app.Fragment
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil
import com.tpln.enbook.databinding.EnbookActivityPicgamePreviewBinding
import com.tpln.enbook.readBook.EnBookViewModel
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import java.lang.ref.WeakReference
import java.util.ArrayList
import java.util.HashMap

@Route(name = "图片闯关预览", path = "/enbook/pic_game_pre_aar")
class PicGamePreviewActivity : UiStateActivity<EnbookActivityPicgamePreviewBinding> {
   private final var TAG: String
   private final var bIsReading: Boolean
   private final var bookContentList: ArrayList<HashMap<String, String>>?
   private final var bookID: String
   private final var bookJson: String?
   public final var bookKind: Int
      internal set
   private final var bookName: String
   private final var bookPwd: String
   private final var bookVersion: String
   public final var currentPage: Int
      internal set
   private final var currentSentence: Int
   private final var displayContentList: MutableList<HashMap<String, String>>?
   private final var downPath: String
   private final var firstTreasureAnswerHow: Boolean
   private final var firstTreasureAnswerRight: Boolean
   private final var firstTreasureAnswerRule: Boolean
   private final var firstTreasureAnswerWrong: Boolean
   private final var firstTreasurePreview: Boolean
   private final var firstTreasureSuccess: Boolean
   private final var firstTreasureTimes: Boolean
   private final var fragments: MutableList<Fragment>
   private final var getCurrentBookId: String
   private final var handler: com.tpln.enbook.picgame.activity.PicGamePreviewActivity.MyHandler
   private final var iStartTime: Long
   private final var imagePath: String
   private final var imageType: String
   private final var initTime: Long
   private final var isClickStartOrEnd: Boolean
   private final var isFirst: Boolean
   private final var isMiddleShow: Boolean
   private final var isNeedStop: Boolean
   private final var isThroughReward: String?
   private final var lastIndexInList: Int
   private final var level: Int
   private final var mViewModel: EnBookViewModel?
   private final val mediaPlayerUtil: MediaPlayerUtil
   private final var mp3Duration: Long
   private final var mp3List: ArrayList<String>
   private final var passValue: Int
   private final var picGameJson: String?
   private final var readOver: Boolean
   private final var resolveCount: Int
   private final var sentence: String
   private final var sentenceIndexList: String
   private final var startDo: Boolean
   private final var studyProgress: Int
   public final var sumMp3List: ArrayList<ArrayList<*>>
      internal set
   private final var treasureTimes: Int
   private final var unBookPath: String?
   private final var validTime: Long


   private fun addMp3ListData(sentencesIndex: String?) {
   }

   private fun assignViews() {
   }

   private fun btnShowOrHide(view: ImageView) {
   }

   private fun downloadBook(downPath: String, bookId: String, bookVersion: String, level: Int, bookName: String, bookPwd: String) {
   }

   private fun getReadBookPath(bookId: String, bookVersion: String, bookPwd: String, downPath: String, level: Int, bookName: String): String {
      return null;
   }

   private fun getUnixTime(): Long {
      return 0L;
   }

   private fun loadDataBook() {
   }

   @SuppressLint(["ClickableViewAccessibility"])
   private fun loadPageData() {
   }

   @JvmStatic
   fun `loadPageData$lambda-3$lambda-2`(var0: PicGamePreviewActivity, var1: View, var2: MotionEvent): Boolean {
      return false;
   }

   private fun play() {
   }

   @JvmStatic
   fun `play$lambda-10$lambda-7`(var0: PicGamePreviewActivity) {
   }

   private fun playNextMp3() {
   }

   private fun procReadOver() {
   }

   private fun readUserAgreementFromAsset(assetName: String, bookPath: String, bookVersion: String) {
   }

   private fun removeReadedBook(bookVersion: String): Int {
      return 0;
   }

   private fun removeReadedBookZIP(bookVersion: String): Int {
      return 0;
   }

   private fun toCloseDialog(step: String) {
   }

   public open fun bindVm(): BaseViewModel? {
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

   protected open fun onDestroy() {
   }

   protected open fun onPause() {
   }

   protected open fun onResume() {
   }

   public fun setStartReading(bIsStart: Boolean) {
   }

   class MyHandler(activity: PicGamePreviewActivity) : Handler {
      public final var mActivity: WeakReference<PicGamePreviewActivity>?
         internal set


      public open fun handleMessage(msg: Message) {
      }
   }
}
