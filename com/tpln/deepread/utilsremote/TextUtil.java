package com.tpln.deepread.utilsremote

import android.text.SpannableStringBuilder

object TextUtil private constructor() {
   @JvmStatic
   public TextUtil INSTANCE = new TextUtil();

   public final val KTextEmpty: String = ""
   public const val KTextNull: String = "null"


   @Throws(java/util/regex/PatternSyntaxException::class)
   public fun cnSymbolToEnSymbol(str: String): String {
      return null;
   }

   public fun getIsLowerCase(text: String, position: Int): Boolean {
      return false;
   }

   public fun getSpanBgColors(builder: SpannableStringBuilder?, text: String?, startIndex: Int, endIndex: Int, color: Int): SpannableStringBuilder {
      return null;
   }

   public fun getSpanColor(builder: SpannableStringBuilder?, text: String?, startIndex: Int, endIndex: Int, color: Int): SpannableStringBuilder {
      return null;
   }

   public fun getSpanColorSize(builder: SpannableStringBuilder?, text: String?, startIndex: Int, endIndex: Int, color: Int, sizePx: Int): SpannableStringBuilder {
      return null;
   }

   public fun getSpanColors(builder: SpannableStringBuilder?, text: String?, startIndex: Int, endIndex: Int, color: Int): SpannableStringBuilder {
      return null;
   }

   public fun getSpanColorsAndUnderLine(builder: SpannableStringBuilder?, text: String?, startIndex: Int, endIndex: Int, color: Int): SpannableStringBuilder {
      return null;
   }

   public fun getSpanHigtLightColors(builder: SpannableStringBuilder?, text: String?, startIndex: Int, endIndex: Int, color: Int): SpannableStringBuilder {
      return null;
   }

   public fun getSpanSize(builder: SpannableStringBuilder?, text: String?, startIndex: Int, endIndex: Int, sizeDp: Int): SpannableStringBuilder {
      return null;
   }

   public fun isBlank(cs: CharSequence?): Boolean {
      return false;
   }

   public fun isEmpty(str: CharSequence?): Boolean {
      return false;
   }

   public fun isNotBlank(cs: CharSequence?): Boolean {
      return false;
   }

   public fun toDBC(input: String): String {
      return null;
   }

   public fun toString(`object`: Any): String {
      return null;
   }
}
