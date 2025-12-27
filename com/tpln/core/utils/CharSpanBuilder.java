package com.tpln.core.utils

import android.annotation.SuppressLint
import android.content.Context
import android.text.SpannableString
import android.widget.TextView

class CharSpanBuilder(context: Context, text: CharSequence) : SpannableString {
   private final val context: Context
   internal final val rangeList: MutableList<Pair<Int, Int>>
      internal final get() {
         return null;
      }

   internal final val spanMode: Int
   private final var textColor: Int


   private fun applySpan(span: Int): CharSpanBuilder {
      return null;
   }

   private fun indexesOf(src: String, target: String): MutableList<Int> {
      return null;
   }

   public fun all(target: String): CharSpanBuilder {
      return null;
   }

   public fun applySpan(span: Any): CharSpanBuilder {
      return null;
   }

   public fun between(startText: String, endText: String): CharSpanBuilder {
      return null;
   }

   public fun bold(): CharSpanBuilder {
      return null;
   }

   public fun boldItalic(): CharSpanBuilder {
      return null;
   }

   @SuppressLint(["ResourceAsColor"])
   public fun bullet(dp: Int, colorRes: Int?): CharSpanBuilder {
      return null;
   }

   public fun first(target: String): CharSpanBuilder {
      return null;
   }

   public fun font(font: String): CharSpanBuilder {
      return null;
   }

   public fun italic(): CharSpanBuilder {
      return null;
   }

   public fun last(target: String): CharSpanBuilder {
      return null;
   }

   public fun normal(): CharSpanBuilder {
      return null;
   }

   public inline fun onClick(textView: TextView, crossinline onTextClickListener: () -> Unit): CharSpanBuilder {
      return null;
   }

   public fun range(from: Int, to: Int): CharSpanBuilder {
      return null;
   }

   public fun ranges(ranges: MutableList<Pair<Int, Int>>): CharSpanBuilder {
      return null;
   }

   public fun scaleSize(proportion: Int): CharSpanBuilder {
      return null;
   }

   public fun size(dp: Int): CharSpanBuilder {
      return null;
   }

   public fun strikethrough(): CharSpanBuilder {
      return null;
   }

   public fun subscript(): CharSpanBuilder {
      return null;
   }

   public fun superscript(): CharSpanBuilder {
      return null;
   }

   public fun textColor(colorRes: Int): CharSpanBuilder {
      return null;
   }

   public fun underline(): CharSpanBuilder {
      return null;
   }
}
