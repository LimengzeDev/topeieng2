package com.tpln.verification.widget

import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Bitmap
import android.util.AttributeSet
import android.view.View
import android.widget.FrameLayout
import android.widget.SeekBar
import android.widget.SeekBar.OnSeekBarChangeListener
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented

class DragImageView : FrameLayout, OnSeekBarChangeListener {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val animeTime: Int
   private final var block: Bitmap?
   private final var cover: Bitmap?
   private final var dragListenner: com.tpln.verification.widget.DragImageView.DragListenner?
   private final val flashTime: Int
   private final val resetRun: Runnable
   private final var sb: SeekBar?
   private final val showTipsTime: Int
   private final var timeTemp: Long
   private final var timeUse: Float




   private fun blockHideAnime() {
   }

   private fun flashShowAnime() {
   }

   private fun init() {
   }

   @JvmStatic
   fun `reset$lambda-3`(var0: DragImageView, var1: Int, var2: ValueAnimator) {
   }

   @JvmStatic
   fun `resetRun$lambda-1`(var0: DragImageView) {
   }

   @JvmStatic
   fun `resetRun$lambda-1$lambda-0`(var0: DragImageView, var1: Int, var2: ValueAnimator) {
   }

   private fun setLocation(cover_wph: Float, cover_w: Int) {
   }

   @JvmStatic
   fun `setLocation$lambda-2`(var0: Int, var1: Float, var2: DragImageView) {
   }

   private fun tips2ShowAnime(isShow: Boolean) {
   }

   private fun tipsShowAnime(isShow: Boolean) {
   }

   private fun twinkleImage(view: View?) {
   }

   @JvmStatic
   fun `twinkleImage$lambda-4`(var0: DragImageView, var1: View, var2: ValueAnimator) {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public fun fail() {
   }

   public fun ok() {
   }

   public open fun onProgressChanged(seekBar: SeekBar, progress: Int, fromUser: Boolean) {
   }

   public open fun onStartTrackingTouch(seekBar: SeekBar) {
   }

   @SensorsDataInstrumented
   public open fun onStopTrackingTouch(seekBar: SeekBar) {
   }

   public fun reset() {
   }

   public fun setDragListenner(dragListenner: com.tpln.verification.widget.DragImageView.DragListenner) {
   }

   public fun setSBUnMove(isMove: Boolean) {
   }

   public fun setSbThumb(id: Int) {
   }

   public fun setTips(tips: String) {
   }

   public fun setUp(cover: Bitmap, block: Bitmap) {
   }

   interface DragListenner {
      public abstract fun onDrag(position: Double) {
      }
   }
}
