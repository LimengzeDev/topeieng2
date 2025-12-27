package com.tpln.verification.widget

import android.content.Context
import android.graphics.Bitmap
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageView
import com.tpln.verification.model.Point

class WordImageView : FrameLayout {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var cover: Bitmap?
   private final val flashTime: Int
   private final val mList: MutableList<Point>
   private final var size: Int
   private final var wordListenner: com.tpln.verification.widget.WordImageView.WordListenner?
   private final var word_fl_content: FrameLayout?
   private final var word_iv_cover: ImageView?
   private final var word_v_flash: View?




   private fun addTextView(event: MotionEvent) {
   }

   @JvmStatic
   fun `fail$lambda-2`(var0: WordImageView) {
   }

   private fun flashShowAnime() {
   }

   private fun init() {
   }

   @JvmStatic
   fun `ok$lambda-1`(var0: WordImageView) {
   }

   private fun setLocation(cover_wph: Float) {
   }

   @JvmStatic
   fun `setLocation$lambda-0`(var0: WordImageView, var1: Float) {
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

   public open fun onTouchEvent(event: MotionEvent): Boolean {
      return false;
   }

   public fun reset() {
   }

   public fun setSize(size: Int) {
   }

   public fun setUp(cover: Bitmap) {
   }

   public fun setWordListenner(wordListenner: com.tpln.verification.widget.WordImageView.WordListenner) {
   }

   interface WordListenner {
      public abstract fun onWordClick(cryptedStr: String) {
      }
   }
}
