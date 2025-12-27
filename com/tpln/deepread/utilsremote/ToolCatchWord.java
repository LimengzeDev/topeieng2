package com.tpln.deepread.utilsremote

import android.content.Context
import android.text.style.ClickableSpan
import android.widget.TextView

class ToolCatchWord(ctx: Context?) {
   @JvmStatic
   public ToolCatchWord.Companion Companion = new ToolCatchWord.Companion(null);
   @JvmStatic
   private boolean issearchword = true;

   private final val MIN_CLICK_DELAY_TIME: Int
   private final val TAG: String
   private final var isHighLight: Boolean
   private final var lastClickTime: Long
   private final var mContext: Context?


   private fun getClickableSpan(text: String, start: Int, wordIndex: Int, sentencesIndex: String?): ClickableSpan {
      return null;
   }

   private fun getTvClickableSpan(start: Int, wordIndex: Int): ClickableSpan {
      return null;
   }

   private fun sendNotice(s: String?, text: String, start: Int, wordIndex: Int, sentencesIndex: String?) {
   }

   public fun getEachWord(textView: TextView, text: String, sentencesIndex: String?) {
   }

   public fun getTvEachWord(textView: TextView) {
   }

   public fun isFastClick(): Boolean {
      return false;
   }

   public fun setNoHighLight(b: Boolean) {
   }

   companion object Companion private constructor() {
      public final var issearchword: Boolean
         internal set


      public fun extractWork(source: String): String {
         return null;
      }

      public fun getIndices(s: String, c: Char): Array<Int> {
         return null;
      }
   }
}
