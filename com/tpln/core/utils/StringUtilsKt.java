package com.tpln.core.utils

import android.app.Application
import android.content.ClipboardManager
import android.content.res.Resources
import android.text.SpannableStringBuilder
import android.text.TextUtils
import android.text.style.AbsoluteSizeSpan
import android.text.style.BackgroundColorSpan
import android.text.style.ForegroundColorSpan
import android.text.style.StyleSpan
import android.text.style.UnderlineSpan
import java.math.BigDecimal
import java.util.regex.Matcher
import java.util.regex.Pattern
import kotlin.jvm.internal.Intrinsics

public fun calculateWordCount(text: String?): Int {
   var var3: Int;
   if (var0 != null) {
      var3 = var0.length();
   } else {
      var3 = 0;
   }

   var var1: Int = 0;
   if (var0 != null) {
      var0 = StringsKt.E(var0, ", ", ",", false, 4, null);
      var1 = 0;
      if (var0 != null) {
         var0 = StringsKt.E(var0, ",", ", ", false, 4, null);
         var1 = 0;
         if (var0 != null) {
            var var9: Int = 0;
            var1 = 0;

            while (var1 < var3) {
               var var5: Int = var1;
               var var10: Int = var9;
               if (Character.isLetter(var0.charAt(var1))) {
                  while (true) {
                     var10 = var1 + 1;
                     if (var1 + 1 >= var3 || var0.charAt(var1 + 1) == ' ') {
                        var10 = var9 + 1;
                        var5 = var1;
                        break;
                     }

                     var1 = var10;
                  }
               }

               var1 = var5 + 1;
               var9 = var10;
            }

            var1 = var9;
         }
      }
   }

   return var1;
}

@Throws(java/util/regex/PatternSyntaxException::class)
public fun cnSymbolToEnSymbol(text: String): String {
   Intrinsics.g(var0, "text");
   var0 = Pattern.compile("[『』]").matcher(new Regex("！").replace(new Regex("】").replace(new Regex("【").replace(var0, "["), "]"), "!")).replaceAll("");
   Intrinsics.f(var0, "m.replaceAll(\"\")");
   var var2: Int = var0.length() - 1;
   var var1: Int = 0;
   var var3: Boolean = false;

   while (var1 <= var2) {
      var var4: Int;
      if (!var3) {
         var4 = var1;
      } else {
         var4 = var2;
      }

      var var9: Boolean;
      if (Intrinsics.i(var0.charAt(var4), 32) <= 0) {
         var9 = true;
      } else {
         var9 = false;
      }

      if (!var3) {
         if (!var9) {
            var3 = true;
         } else {
            var1++;
         }
      } else {
         if (!var9) {
            break;
         }

         var2--;
      }
   }

   return var0.subSequence(var1, var2 + 1).toString();
}

public fun convertBigNumber(number: String?, isChinese: Boolean): String {
   var var2: Double;
   if (var0 != null) {
      var2 = java.lang.Double.parseDouble(var0);
   } else {
      var2 = 0.0;
   }

   label83: {
      if (var2 > 10000.0) {
         var2 = var2 / (double)10000;

         var var20: StringBuilder;
         try {
            var2 = new BigDecimal(var2).setScale(1, 0).doubleValue();
            var20 = new StringBuilder();
            var20.append(var2);
         } catch (Exception var10) {
            break label83;
         }

         if (var1) {
            var0 = "w";
         } else {
            var0 = "万";
         }

         try {
            var20.append(var0);
            var0 = var20.toString();
         } catch (Exception var9) {
            break label83;
         }
      } else {
         label82: {
            label81: {
               var var5: StringBuilder;
               try {
                  if (!TextUtils.isEmpty(var0)) {
                     break label81;
                  }

                  var5 = new StringBuilder();
                  var5.append('0');
               } catch (Exception var11) {
                  break label83;
               }

               if (var1) {
                  var0 = "w";
               } else {
                  var0 = "万";
               }

               try {
                  var5.append(var0);
                  var0 = var5.toString();
                  break label82;
               } catch (Exception var8) {
                  break label83;
               }
            }

            try {
               var0 = new BigDecimal(var0).stripTrailingZeros().toPlainString();
            } catch (Exception var7) {
               break label83;
            }
         }
      }

      try {
         Intrinsics.f(var0, "{\n        if (d > 10000)…       }\n\n        }\n    }");
         return var0;
      } catch (Exception var6) {
      }
   }

   var var21: StringBuilder = new StringBuilder();
   var21.append('0');
   if (var1) {
      var0 = "w";
   } else {
      var0 = "万";
   }

   var21.append(var0);
   return var21.toString();
}

@JvmSynthetic
fun `convertBigNumber$default`(var0: java.lang.String, var1: Boolean, var2: Int, var3: Any): java.lang.String {
   if ((var2 and 2) != 0) {
      var1 = false;
   }

   return convertBigNumber(var0, var1);
}

public fun copy(content: String) {
   Intrinsics.g(var0, "content");
   var var5: Application = AppManagerKt.getApplication();
   var var7: Any;
   if (var5 != null) {
      var7 = (ClipboardManager)var5.getSystemService("clipboard");
   } else {
      var7 = null;
   }

   var7 = var7;
   if (var7 != null) {
      var var2: Int = var0.length() - 1;
      var var1: Int = 0;
      var var3: Boolean = false;

      while (var1 <= var2) {
         var var4: Int;
         if (!var3) {
            var4 = var1;
         } else {
            var4 = var2;
         }

         var var6: Boolean;
         if (Intrinsics.i(var0.charAt(var4), 32) <= 0) {
            var6 = true;
         } else {
            var6 = false;
         }

         if (!var3) {
            if (!var6) {
               var3 = true;
            } else {
               var1++;
            }
         } else {
            if (!var6) {
               break;
            }

            var2--;
         }
      }

      var7.setText(var0.subSequence(var1, var2 + 1).toString());
   }
}

public fun getFirstMatcherIndex(content: String?, aimContent: String): Int {
   Intrinsics.g(var1, "aimContent");
   var var4: StringBuilder = new StringBuilder();
   var4.append("\\b");
   var4.append(var1);
   var4.append("\\b");
   var var6: Pattern = Pattern.compile(var4.toString());
   var var2: Int = -1;
   if (var0 != null) {
      var var5: Matcher = var6.matcher(var0);
      var2 = -1;
      if (var5.find()) {
         var2 = var5.start();
      }
   }

   return var2;
}

public fun getIsLowerCase(text: String, position: Int): Boolean {
   Intrinsics.g(var0, "text");
   var var3: Int = var0.length();
   var var4: Boolean = true;
   var var2: Int = var1;
   if (var1 >= var3) {
      var2 = var0.length() - 1;
   }

   var1 = var2;
   if (var2 < 0) {
      var1 = 0;
   }

   var var6: Char = var0.charAt(var1);
   if ('a' > var6 || var6 >= '{') {
      var4 = false;
   }

   return var4;
}

public fun getSpanBgColors(builder: SpannableStringBuilder?, text: String?, startIndex: Int, endIndex: Int, color: Int): SpannableStringBuilder {
   var var5: SpannableStringBuilder = var0;
   if (var0 == null) {
      var5 = new SpannableStringBuilder(var1);
   }

   if (var4 != 0) {
      var5.setSpan(new BackgroundColorSpan(var4), var2, var3, 33);
   }

   return var5;
}

public fun getSpanColor(builder: SpannableStringBuilder?, text: String?, startIndex: Int, endIndex: Int, color: Int): SpannableStringBuilder {
   return getSpanColorSize(var0, var1, var2, var3, var4, 0);
}

public fun getSpanColorSize(builder: SpannableStringBuilder?, text: String?, startIndex: Int, endIndex: Int, color: Int, sizePx: Int): SpannableStringBuilder {
   var var6: SpannableStringBuilder = var0;
   if (var0 == null) {
      var6 = new SpannableStringBuilder(var1);
   }

   if (var4 != 0) {
      label21: {
         var var7: Application = AppManagerKt.getApplication();
         if (var7 != null) {
            var var8: Resources = var7.getResources();
            if (var8 != null) {
               var4 = var8.getColor(var4);
               break label21;
            }
         }

         var4 = 0;
      }

      var6.setSpan(new ForegroundColorSpan(var4), var2, var3 + 1, 33);
   }

   if (var5 != 0) {
      var6.setSpan(new AbsoluteSizeSpan(var5), var2, var3 + 1, 33);
   }

   return var6;
}

public fun getSpanColors(builder: SpannableStringBuilder?, text: String?, startIndex: Int, endIndex: Int, color: Int): SpannableStringBuilder {
   var var7: SpannableStringBuilder = var0;
   if (var0 == null) {
      var7 = new SpannableStringBuilder(var1);
   }

   var var6: Int = var7.length();
   var var5: Int = var3 + 1;
   if (var3 + 1 <= var6) {
      var3 = var5;
   }

   var5 = var2;
   if (var2 > var6) {
      var5 = var6 - 1;
   }

   if (var3 > var6) {
      var2 = var6;
   } else {
      var2 = var3;
   }

   if (var4 != 0) {
      var7.setSpan(new ForegroundColorSpan(var4), var5, var2, 33);
   }

   var7.setSpan(new StyleSpan(3), var5, var2, 33);
   return var7;
}

public fun getSpanColorsAndUnderLine(builder: SpannableStringBuilder?, text: String?, startIndex: Int, endIndex: Int, color: Int): SpannableStringBuilder {
   var var7: SpannableStringBuilder = var0;
   if (var0 == null) {
      var7 = new SpannableStringBuilder(var1);
   }

   var var6: Int = var7.length();
   var var5: Int = var3 + 1;
   if (var3 + 1 <= var6) {
      var3 = var5;
   }

   var5 = var2;
   if (var2 > var6) {
      var5 = var6 - 1;
   }

   if (var3 > var6) {
      var2 = var6;
   } else {
      var2 = var3;
   }

   var7.setSpan(new UnderlineSpan(), var5, var2, 33);
   if (var4 != 0) {
      var7.setSpan(new ForegroundColorSpan(var4), var5, var2, 33);
   }

   return var7;
}

public fun getSpanHigtLightColors(builder: SpannableStringBuilder?, text: String?, startIndex: Int, endIndex: Int, color: Int): SpannableStringBuilder {
   var var5: SpannableStringBuilder = var0;
   if (var0 == null) {
      var5 = new SpannableStringBuilder(var1);
   }

   if (var4 != 0) {
      var5.setSpan(new ForegroundColorSpan(var4), var2, var3, 33);
   }

   return var5;
}

public fun getSpanSize(builder: SpannableStringBuilder?, text: String?, startIndex: Int, endIndex: Int, sizeDp: Int): SpannableStringBuilder {
   return getSpanColorSize(var0, var1, var2, var3, 0, var4);
}

public fun isAllNumber(text: String?): Boolean {
   var var2: Pattern = Pattern.compile("[0-9]*");
   var var1: Boolean;
   if (var0 != null) {
      var1 = var2.matcher(var0).matches();
   } else {
      var1 = false;
   }

   return var1;
}

public fun isBlank(cs: CharSequence?): Boolean {
   if (var0 != null) {
      var var1: Boolean;
      if (var0.length() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (!var1) {
         for (int var2 = 0; var2 < var0.length(); var2++) {
            if (!Character.isWhitespace(var0.charAt(var2))) {
               return false;
            }
         }
      }
   }

   return true;
}

public fun isLetter(text: String?): Boolean {
   var var2: Pattern = Pattern.compile("[a-zA-Z]+");
   var var1: Boolean;
   if (var0 != null) {
      var1 = var2.matcher(var0).matches();
   } else {
      var1 = false;
   }

   return var1;
}

public fun isNotBlank(cs: CharSequence?): Boolean {
   return isBlank(var0) xor true;
}

public fun isPWD(pass: String?): Boolean {
   var var2: Pattern = Pattern.compile("^[a-zA-Z0-9]{6,16}$");
   var var1: Boolean;
   if (var0 != null) {
      var1 = var2.matcher(var0).matches();
   } else {
      var1 = false;
   }

   return var1;
}

public fun isPWD8To16(pass: String?): Boolean {
   var var1: Boolean;
   if (TextUtils.isEmpty(var0)) {
      var1 = false;
   } else {
      var var2: Pattern = Pattern.compile("^(?![0-9]+$)(?![a-zA-Z]+$)[0-9A-Za-z]{8,16}$");
      Intrinsics.d(var0);
      var1 = var2.matcher(var0).matches();
   }

   return var1;
}

public fun isUserName(name: String?): Boolean {
   var var2: Pattern = Pattern.compile("^[a-zA-Z0-9]+$");
   var var1: Boolean;
   if (var0 != null) {
      var1 = var2.matcher(var0).matches();
   } else {
      var1 = false;
   }

   return var1;
}

public fun toDBC(input: String): String? {
   Intrinsics.g(var0, "input");
   var var4: CharArray = var0.toCharArray();
   Intrinsics.f(var4, "this as java.lang.String).toCharArray()");
   var var3: Int = var4.length;

   for (int var1 = 0; var1 < var3; var1++) {
      if (var4[var1] == 12288) {
         var4[var1] = ' ';
      } else {
         var var5: Boolean;
         if ('！' <= var4[var1] && var4[var1] < '｟') {
            var5 = true;
         } else {
            var5 = false;
         }

         if (var5) {
            var4[var1] -= 'ﻠ';
         }
      }
   }

   return new java.lang.String(var4);
}

