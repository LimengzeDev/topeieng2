package com.tpln.enbook.base.utils

import android.widget.ImageView
import android.widget.TextView
import com.tpln.core.utils.multilanguage.LanguageUtilKt
import kotlin.jvm.internal.Intrinsics

object LanguageType private constructor() {
   @JvmStatic
   public LanguageType INSTANCE = new LanguageType();


   @JvmStatic
   public fun setImgResource(img: ImageView?, res1: Int, res2: Int, res3: Int, res4: Int) {
      if (var0 != null) {
         var var5: Int = LanguageUtilKt.getCurrentLanguageType();
         if (var5 == com.tpln.core.utils.multilanguage.LanguageType.TH.getValue()) {
            var0.setImageResource(var4);
         } else if (var5 == com.tpln.core.utils.multilanguage.LanguageType.US.getValue()) {
            var0.setImageResource(var1);
         } else if (var5 == com.tpln.core.utils.multilanguage.LanguageType.TRADITIONAL_CHINESE.getValue()) {
            var0.setImageResource(var2);
         } else {
            var0.setImageResource(var3);
         }
      }
   }

   @JvmStatic
   public fun setTextLocal(textView: TextView) {
      Intrinsics.g(var0, "textView");
      var0.setTextLocale(LanguageUtilKt.getCurrentUserSettingLanguage());
   }
}
