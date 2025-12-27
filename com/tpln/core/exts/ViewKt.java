package com.tpln.core.exts

import android.animation.AnimatorSet
import android.text.Html
import android.view.View
import android.view.View.OnClickListener
import android.widget.TextView
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.core.R
import com.tpln.core.utils.animator.AnimationUtil
import com.tpln.core.utils.net.NetworkUtilsKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics

public final var DEFAULT_DELAY_TIME: Int = 500
   internal set
public const val viewClickKey: Int = 1029201920

@JvmSynthetic
fun a(var0: View, var1: Int, var2: OnClickListener, var3: Boolean, var4: Int, var5: View) {
   clickDelay$lambda-4$lambda-3(var0, var1, var2, var3, var4, var5);
}

public fun View.animShake(durationTime: Long, repeatCounts: Int): AnimatorSet {
   Intrinsics.g(var0, "<this>");
   return new AnimationUtil().shake(var0, var1, var3);
}

@JvmSynthetic
fun `animShake$default`(var0: View, var1: Long, var3: Int, var4: Int, var5: Any): AnimatorSet {
   if ((var4 and 1) != 0) {
      var1 = 1000L;
   }

   if ((var4 and 2) != 0) {
      var3 = -1;
   }

   return animShake(var0, var1, var3);
}

@JvmSynthetic
fun b(var0: Int, var1: Function1, var2: Boolean, var3: Int, var4: View) {
   clickDelayCheckNet$lambda-2(var0, var1, var2, var3, var4);
}

@JvmSynthetic
fun c(var0: Int, var1: Function1, var2: Boolean, var3: Int, var4: View) {
   clickDelay$lambda-1(var0, var1, var2, var3, var4);
}

public fun <T : View> T.clickDelay(listener: OnClickListener, delayTime: Int, tipsWord: Int, isShowTips: Boolean) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "listener");
   var0.setOnClickListener(new a(var0, var2, var1, var4, var3));
}

public fun <T : View> T.clickDelay(block: (T) -> Unit, delayTime: Int, tipsWord: Int, isShowTips: Boolean) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "block");
   var0.setOnClickListener(new c(var2, var1, var4, var3));
}

@JvmSynthetic
fun `clickDelay$default`(var0: View, var1: OnClickListener, var2: Int, var3: Int, var4: Boolean, var5: Int, var6: Any) {
   if ((var5 and 2) != 0) {
      var2 = DEFAULT_DELAY_TIME;
   }

   if ((var5 and 4) != 0) {
      var3 = -1;
   }

   if ((var5 and 8) != 0) {
      var4 = true;
   }

   clickDelay(var0, var1, var2, var3, var4);
}

@JvmSynthetic
fun `clickDelay$default`(var0: View, var1: Function1, var2: Int, var3: Int, var4: Boolean, var5: Int, var6: Any) {
   if ((var5 and 2) != 0) {
      var2 = DEFAULT_DELAY_TIME;
   }

   if ((var5 and 4) != 0) {
      var3 = -1;
   }

   if ((var5 and 8) != 0) {
      var4 = true;
   }

   clickDelay(var0, var1, var2, var3, var4);
}

@SensorsDataInstrumented
fun `clickDelay$lambda-1`(var0: Int, var1: Function1, var2: Boolean, var3: Int, var4: View) {
   Intrinsics.g(var1, "$block");
   var var7: java.lang.Long = var4.getTag(1029201920) as java.lang.Long;
   var var5: Long = System.currentTimeMillis();
   if (var7 == null || Math.abs(var5 - var7) > (long)var0) {
      var4.setTag(1029201920, var5);
      if (var4 == null) {
         var var9: NullPointerException = new NullPointerException("null cannot be cast to non-null type T of com.tpln.core.exts.ViewKt.clickDelay$lambda-1");
         SensorsDataAutoTrackHelper.trackViewOnClick(var4);
         throw var9;
      }

      var1.invoke(var4);
   } else if (var2) {
      var0 = var3;
      if (var3 == -1) {
         var0 = R.string.please_wait_moment;
      }

      UIExtsKt.globalToast$default(var0, 0, 2, null);
   }

   SensorsDataAutoTrackHelper.trackViewOnClick(var4);
}

@SensorsDataInstrumented
fun `clickDelay$lambda-4$lambda-3`(var0: View, var1: Int, var2: OnClickListener, var3: Boolean, var4: Int, var5: View) {
   Intrinsics.g(var0, "$this_apply");
   Intrinsics.g(var2, "$listener");
   var var8: java.lang.Long = var0.getTag(1029201920) as java.lang.Long;
   var var6: Long = System.currentTimeMillis();
   if (var8 == null || Math.abs(var6 - var8) > (long)var1) {
      var0.setTag(1029201920, var6);
      var2.onClick(var0);
   } else if (var3) {
      var1 = var4;
      if (var4 == -1) {
         var1 = R.string.please_wait_moment;
      }

      UIExtsKt.globalToast$default(var1, 0, 2, null);
   }

   SensorsDataAutoTrackHelper.trackViewOnClick(var5);
}

public fun <T : View> T.clickDelayCheckNet(block: (T) -> Unit, delayTime: Int, tipsWord: Int, isShowTips: Boolean) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "block");
   var0.setOnClickListener(new b(var2, var1, var4, var3));
}

@JvmSynthetic
fun `clickDelayCheckNet$default`(var0: View, var1: Function1, var2: Int, var3: Int, var4: Boolean, var5: Int, var6: Any) {
   if ((var5 and 2) != 0) {
      var2 = DEFAULT_DELAY_TIME;
   }

   if ((var5 and 4) != 0) {
      var3 = -1;
   }

   if ((var5 and 8) != 0) {
      var4 = true;
   }

   clickDelayCheckNet(var0, var1, var2, var3, var4);
}

@SensorsDataInstrumented
fun `clickDelayCheckNet$lambda-2`(var0: Int, var1: Function1, var2: Boolean, var3: Int, var4: View) {
   Intrinsics.g(var1, "$block");
   if (!NetworkUtilsKt.isNetConnected()) {
      UIExtsKt.globalToast$default(R.string.no_net_toast, 0, 2, null);
   } else {
      var var7: java.lang.Long = var4.getTag(1029201920) as java.lang.Long;
      var var5: Long = System.currentTimeMillis();
      if (var7 == null || Math.abs(var5 - var7) > (long)var0) {
         var4.setTag(1029201920, var5);
         if (var4 == null) {
            var var9: NullPointerException = new NullPointerException(
               "null cannot be cast to non-null type T of com.tpln.core.exts.ViewKt.clickDelayCheckNet$lambda-2"
            );
            SensorsDataAutoTrackHelper.trackViewOnClick(var4);
            throw var9;
         }

         var1.invoke(var4);
      } else if (var2) {
         var0 = var3;
         if (var3 == -1) {
            var0 = R.string.please_wait_moment;
         }

         UIExtsKt.globalToast$default(var0, 0, 2, null);
      }
   }

   SensorsDataAutoTrackHelper.trackViewOnClick(var4);
}

public fun View.gone() {
   Intrinsics.g(var0, "<this>");
   var0.setVisibility(8);
}

public fun View.inVisible() {
   Intrinsics.g(var0, "<this>");
   var0.setVisibility(4);
}

public fun View.isVisible(): Boolean {
   Intrinsics.g(var0, "<this>");
   var var1: Boolean;
   if (var0.getVisibility() == 0) {
      var1 = true;
   } else {
      var1 = false;
   }

   return var1;
}

public fun TextView?.setHtml(txt: String?) {
   if (var0 != null) {
      label15: {
         if (var1 != null) {
            var2 = Html.fromHtml(var1);
            if (var2 != null) {
               break label15;
            }
         }

         var2 = "";
      }

      var0.setText((java.lang.CharSequence)var2);
   }
}

public fun TextView?.setNotNullText(txt: String?) {
   if (var0 != null) {
      var0.setText(var1);
   }
}

public fun View.visibility(isVisibility: Boolean) {
   Intrinsics.g(var0, "<this>");
   var var2: Byte;
   if (var1) {
      var2 = 0;
   } else {
      var2 = 8;
   }

   var0.setVisibility(var2);
}

public fun View.visible() {
   Intrinsics.g(var0, "<this>");
   var0.setVisibility(0);
}

