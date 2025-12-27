package com.tpln.deepread.view

import android.content.Context
import android.util.AttributeSet
import android.widget.FrameLayout
import com.tpln.deepread.alarm.OnTimerListener
import com.tpln.deepread.databinding.LayoutOptionAlarmBinding
import io.reactivex.disposables.Disposable

class OptionAlarmView @JvmOverloads  public constructor(context: Context, attrs: AttributeSet?) : FrameLayout {
   @JvmStatic
   public OptionAlarmView.Companion Companion = new OptionAlarmView.Companion(null);
   @JvmStatic
   private int TIP_TIME_ANIM = 11;

   private final var binding: LayoutOptionAlarmBinding
   private final var listener: OnTimerListener?
   private final var mDisposable: Disposable?
   private final var mParse: Boolean
   private final var time: Int
   private final var tvTime: Int

   @JvmOverloads
   fun OptionAlarmView(var1: Context) {
   }


   private fun getClockTime(time: Int): String {
      return null;
   }

   private fun setNewTime() {
   }

   private fun setTime(time: Int) {
   }

   private fun startAnimation() {
   }

   private fun startTime() {
   }

   @JvmStatic
   fun `startTime$lambda-0`(var0: OptionAlarmView, var1: java.lang.Long) {
   }

   public fun clean() {
   }

   public fun isTimeEnd(): Boolean {
      return false;
   }

   public fun setOnTimerListener(listener: OnTimerListener?) {
   }

   public fun startTime2(time: Int) {
   }

   public fun stop() {
   }

   companion object Companion private constructor() {
      private const val TIP_TIME_ANIM: Int

   }
}
