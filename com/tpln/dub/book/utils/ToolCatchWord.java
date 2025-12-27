package com.tpln.dub.book.utils

import android.content.Context
import android.text.style.ClickableSpan
import android.widget.TextView
import androidx.fragment.app.FragmentActivity

class ToolCatchWord(ctx: Context?) {
   @JvmStatic
   public ToolCatchWord.Companion Companion = new ToolCatchWord.Companion(null);
   @JvmStatic
   private boolean issearchword = true;

   private final val TAG: String
   private final var isHighLight: Boolean
   private final var mContext: Context?


   private fun getClickableSpan(text: String, start: Int, wordIndex: Int, sentencesIndex: String?): ClickableSpan {
      return null;
   }

   private fun getClickableSpanKnowledge(text: String, start: Int, wordIndex: Int, sentencesIndex: String, position: Int, activity: FragmentActivity): ClickableSpan {
      return null;
   }

   private fun sendNotice(s: String?, text: String, start: Int, wordIndex: Int, sentencesIndex: String?) {
   }

   private fun sendNoticeKnowledge(s: String?, text: String, start: Int, wordIndex: Int, sentencesIndex: String, position: Int) {
   }

   public fun getEachWord(textView: TextView, text: String, sentencesIndex: String?) {
   }

   public fun getEachWordKnowledge(textView: TextView, text: String, sentencesIndex: String, position: Int, activity: FragmentActivity) {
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
