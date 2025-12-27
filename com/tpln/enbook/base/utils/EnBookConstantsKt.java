package com.tpln.enbook.base.utils

import android.app.ActivityManager
import android.app.ActivityManager.RunningTaskInfo
import android.content.Context
import android.text.TextUtils
import androidx.fragment.app.FragmentActivity
import com.tpln.core.storage.TPS
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.PadType
import com.tpln.core.utils.ResourceUtils
import com.tpln.enbook.R
import java.util.Objects
import kotlin.jvm.internal.Intrinsics

public final var crashCourseBookId: String = ""
   internal set
public final var isBookCrashCourse: Boolean
   internal set

public fun TPSKV.getChineseToEnglishFirstGuide(): Boolean {
   Intrinsics.g(var0, "<this>");
   return TPS.INSTANCE.get("enBook_kv_chinese_to_english_first_guide", java.lang.Boolean.FALSE) as java.lang.Boolean;
}

public fun TPSKV.getChineseToEnglishFirstGuideQuickest(): Boolean {
   Intrinsics.g(var0, "<this>");
   return TPS.INSTANCE.get("enBook_kv_chinese_to_english_first_guide_quickest", java.lang.Boolean.FALSE) as java.lang.Boolean;
}

public fun TPSKV.getChineseToEnglishGuide(): Boolean {
   Intrinsics.g(var0, "<this>");
   return TPS.INSTANCE.get("enBook_kv_chinese_to_english_guide", java.lang.Boolean.FALSE) as java.lang.Boolean;
}

public fun TPSKV.getChineseToEnglishGuideQuickest(): Boolean {
   Intrinsics.g(var0, "<this>");
   return TPS.INSTANCE.get("enbook_kv_chinese_to_english_guide_quickest", java.lang.Boolean.FALSE) as java.lang.Boolean;
}

public fun getFromFavorite(fromModuleType: Int): Int {
   if (var0 != 2 && var0 != 3) {
      if (var0 == 4) {
         return 0;
      }

      if (var0 != 5) {
         return 0;
      }
   }

   return 1;
}

public fun getModuleType(fromModuleType: Int): Int {
   var var1: Byte = 5;
   if (var0 != 1) {
      var1 = 5;
      if (var0 != 2) {
         var1 = 2;
      }
   }

   return var1;
}

public fun getSourceType(): Int {
   var var2: TPSKV = TPSKV.INSTANCE;
   var var1: Int = TPSKV.INSTANCE.getIsCrashCourse();
   var var0: Byte = 1;
   if (var1 == 2 || var2.getIsCrashCourse() == 3 || var2.getIsCrashCourse() != 4 && var2.getIsCrashCourse() == 5) {
      var0 = 2;
   }

   return var0;
}

public fun getTestNetSwitch(): Boolean {
   var var0: Boolean;
   if (TPSKV.INSTANCE.getTestNetworkSwitch() && !AppManagerKt.isInternationChannel()) {
      var0 = true;
   } else {
      var0 = false;
   }

   return var0;
}

public fun getTopActivity(context: Context): FragmentActivity? {
   Intrinsics.g(var0, "context");
   var var2: Any = var0.getSystemService("activity");
   Objects.requireNonNull(var2, "null cannot be cast to non-null type android.app.ActivityManager");
   var2 = var2 as ActivityManager;
   var var3: java.lang.String = var0.getPackageName();
   var var4: java.util.Iterator = var2.getRunningTasks(Integer.MAX_VALUE).iterator();

   while (true) {
      if (!var4.hasNext()) {
         return null;
      }

      var var5: RunningTaskInfo = var4.next() as RunningTaskInfo;
      var var10: java.lang.String;
      if (var5.topActivity != null) {
         var10 = var5.topActivity.getPackageName();
      } else {
         var10 = null;
      }

      if (Intrinsics.b(var3, var10)) {
         var var10000: Exception;
         label48: {
            try {
               var15 = var5.topActivity;
            } catch (Exception var8) {
               var10000 = var8;
               break label48;
            }

            var var11: java.lang.String = null;
            if (var15 != null) {
               try {
                  var11 = var15.getClassName();
               } catch (Exception var7) {
                  var10000 = var7;
                  break label48;
               }
            }

            try {
               return Class.forName(var11).newInstance() as FragmentActivity;
            } catch (Exception var6) {
               var10000 = var6;
            }
         }

         var10000.printStackTrace();
      }
   }
}

public fun isShowEyeSetting(): Boolean {
   if (AppManagerKt.getDeviceType() === PadType.I4) {
      return true;
   } else {
      return TPSKV.INSTANCE.getPadType() == 2;
   }
}

public fun setBookReadModel(readModel: Int) {
   var var2: EnBookConstants = EnBookConstants.INSTANCE;
   var var1: java.lang.String;
   if (var0 != 3) {
      if (var0 != 4) {
         if (var0 != 5) {
            var1 = java.lang.String.valueOf(ResourceUtils.getString(R.string.enbook_model_btn_tip1_1));
         } else {
            var1 = java.lang.String.valueOf(ResourceUtils.getString(R.string.enbook_model_btn_tip4_1));
         }
      } else {
         var1 = java.lang.String.valueOf(ResourceUtils.getString(R.string.enbook_model_btn_tip2));
      }
   } else {
      var1 = java.lang.String.valueOf(ResourceUtils.getString(R.string.enbook_model_btn_tip3));
   }

   var2.setBookReadModel(var1);
}

public fun setBookType(bookTheme: String) {
   Intrinsics.g(var0, "bookTheme");
   if (!TextUtils.isEmpty(var0)) {
      var var2: java.lang.String;
      var var3: EnBookConstants;
      var3 = EnBookConstants.INSTANCE;
      var2 = var0;
      label23:
      if (AppManagerKt.isInternationChannel()) {
         if (!StringsKt.P(var0, "（", false, 2, null)) {
            var2 = var0;
            if (!StringsKt.P(var0, "(", false, 2, null)) {
               break label23;
            }
         }

         var var4: Array<java.lang.String>;
         if (StringsKt.P(var0, "（", false, 2, null)) {
            var var1: Array<Any> = StringsKt.D0(var0, new java.lang.String[]{"（"}, false, 0, 6, null).toArray(new java.lang.String[0]);
            Intrinsics.e(var1, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            var4 = var1 as java.lang.String[];
         } else {
            var var5: Array<Any> = StringsKt.D0(var0, new java.lang.String[]{"("}, false, 0, 6, null).toArray(new java.lang.String[0]);
            Intrinsics.e(var5, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            var4 = var5 as java.lang.String[];
         }

         var2 = var0;
         if (var4.length > 1) {
            var2 = var4[0];
         }
      }

      var3.setBookType(var2);
   } else {
      EnBookConstants.INSTANCE.setBookType(var0);
   }
}

public fun TPSKV.setChineseToEnglishFirstGuide(flag: Boolean) {
   Intrinsics.g(var0, "<this>");
   TPS.INSTANCE.set("enBook_kv_chinese_to_english_first_guide", var1);
}

public fun TPSKV.setChineseToEnglishFirstGuideQuickest(flag: Boolean) {
   Intrinsics.g(var0, "<this>");
   TPS.INSTANCE.set("enBook_kv_chinese_to_english_first_guide_quickest", var1);
}

public fun TPSKV.setChineseToEnglishGuide(flag: Boolean) {
   Intrinsics.g(var0, "<this>");
   TPS.INSTANCE.set("enBook_kv_chinese_to_english_guide", var1);
}

public fun TPSKV.setChineseToEnglishGuideQuickest(flag: Boolean) {
   Intrinsics.g(var0, "<this>");
   TPS.INSTANCE.set("enbook_kv_chinese_to_english_guide_quickest", var1);
}

public fun setEnBookVoiceScoreData(score: Int) {
   var var1: TPSKV = TPSKV.INSTANCE;
   var var2: java.lang.String = com.tpln.enbook.base.global.EnBookTPSKVKt.getEnBookVoiceScore(TPSKV.INSTANCE);
   if (TextUtils.isEmpty(var2)) {
      com.tpln.enbook.base.global.EnBookTPSKVKt.setEnBookVoiceScore(var1, java.lang.String.valueOf(var0));
   } else {
      var var3: StringBuilder = new StringBuilder();
      var3.append(var2);
      var3.append(',');
      var3.append(var0);
      com.tpln.enbook.base.global.EnBookTPSKVKt.setEnBookVoiceScore(var1, var3.toString());
   }
}

