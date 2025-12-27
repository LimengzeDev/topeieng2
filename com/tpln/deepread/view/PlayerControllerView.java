package com.tpln.deepread.view

import android.content.Context
import android.os.Handler
import android.util.AttributeSet
import android.view.GestureDetector
import android.view.MotionEvent
import android.view.View
import android.view.View.OnClickListener
import android.widget.CheckBox
import android.widget.CompoundButton
import android.widget.ExpandableListView
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.RadioGroup
import android.widget.SeekBar
import android.widget.TextView
import android.widget.ExpandableListView.OnChildClickListener
import android.widget.ExpandableListView.OnGroupClickListener
import androidx.constraintlayout.widget.ConstraintLayout
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.deepread.adapter.ExPandableListViewAdapter
import com.tpln.deepread.bean.MenuListData
import java.util.ArrayList

class PlayerControllerView : ConstraintLayout, OnClickListener {
   private final var adapter: ExPandableListViewAdapter?
   private final val delayTime: Long
   private final val delayTimeOnMenuClick: Long
   private final val gestureDetector: GestureDetector
   private final val goneRunnable: Runnable
   public final var mCanSeekToNotWatch: Boolean
      internal set
   public final var mChildClickListener: com.tpln.deepread.view.PlayerControllerView.OnPlayerControllerViewClickListener?
      internal set
   private final val mControlSpeed: CheckBox
      private final get() {
         return null;
      }

   private final var mCurrentPosition: Int
   private final var mCurrentTime: Int
   private final val mEmptyView: View
      private final get() {
         return null;
      }

   private final val mFavoriteBt: ImageView
      private final get() {
         return null;
      }

   private final val mHandler: Handler
      private final get() {
         return null;
      }

   private final val mIconList: View
      private final get() {
         return null;
      }

   public final var mIsFavorite: Boolean
      internal set
   public final var mIsSeekIng: Boolean
      internal set
   private final var mIsSpeedMode: Boolean
   private final var mLastProgress: Int
   private final var mMaxWatchPosition: Long
   private final var mMenuData: ArrayList<MenuListData>
   private final var mMenuIsShow: Boolean
   private final val mOnChildClickListener: OnChildClickListener
   private final val mOnGroupClickListener: OnGroupClickListener
   private final val mPlayView2: ImageView
      private final get() {
         return null;
      }

   private final val mProgressTv: TextView
      private final get() {
         return null;
      }

   private final val mSeekbar: SeekBar
      private final get() {
         return null;
      }

   private final val mSpeedRadioGroup: RadioGroup
      private final get() {
         return null;
      }

   private final val menuLayout: FrameLayout
      private final get() {
         return null;
      }





   private fun autoChangeVisibleStatue() {
   }

   @JvmStatic
   fun `goneRunnable$lambda-0`(var0: PlayerControllerView) {
   }

   private fun init(context: Context) {
   }

   private fun initClickListener() {
   }

   @JvmStatic
   fun `initClickListener$lambda-1`(var0: PlayerControllerView, var1: View, var2: MotionEvent): Boolean {
      return false;
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `initClickListener$lambda-2`(var0: PlayerControllerView, var1: CompoundButton, var2: Boolean) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `initClickListener$lambda-3`(var0: PlayerControllerView, var1: RadioGroup, var2: Int) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `mOnChildClickListener$lambda-5`(var0: PlayerControllerView, var1: ExpandableListView, var2: View, var3: Int, var4: Int, var5: Long): Boolean {
      return false;
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `mOnGroupClickListener$lambda-4`(var0: PlayerControllerView, var1: ExpandableListView, var2: View, var3: Int, var4: Long): Boolean {
      return false;
   }

   private fun resetGoneAction(delay: Long) {
   }

   private fun seekToPositionCheck(position: Int): Int {
      return 0;
   }

   private fun updateProgressText(currentTime: Int) {
   }

   private fun updateSeekBarTheme() {
   }

   public fun getCurrentPosition(): Int {
      return 0;
   }

   public fun hide() {
   }

   public fun locatingTarget(targetTime: Int, lastProgress: Int) {
   }

   @SensorsDataInstrumented
   public open fun onClick(p0: View?) {
   }

   public fun setMaxWatchPosition(position: Long) {
   }

   public fun setProgressMax(max: Int) {
   }

   public fun setTitles(title1: String?, title2: String?) {
   }

   public fun show() {
   }

   public fun showMenuView(currentTime: Int, lastProgress: Int) {
   }

   public fun updateFavoriteInitStatus(isFavorite: Boolean) {
   }

   public fun updateGoldNum() {
   }

   public fun updatePlayerStatus(isPlaying: Boolean) {
   }

   public fun updateProgress(time: Long) {
   }

   interface OnPlayerControllerViewClickListener {
      public abstract fun onBackClick() {
      }

      public abstract fun onChangeScreenClick() {
      }

      public abstract fun onDoubleClick() {
      }

      public abstract fun onFavoriteClick(isFavorite: Boolean) {
      }

      public abstract fun onMenuClick() {
      }

      public abstract fun onMenuSelect(time: Int) {
      }

      public abstract fun onPlayClick() {
      }

      public abstract fun onSeekEnd(position: Int) {
      }

      public abstract fun onSeekTo(position: Int) {
      }

      public abstract fun onSpeedItemClick(speed: Int) {
      }
   }
}
