package com.tpln.enbook.base.utils

import android.text.TextPaint
import android.text.style.ClickableSpan
import android.view.View
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import kotlin.jvm.internal.Intrinsics
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope

public class `ToolCatchWord$getClickableSpan$1` : ClickableSpan {
   int $position;
   java.lang.String $sentencesIndex;
   int $start;
   java.lang.String $text;
   int $wordIndex;
   ToolCatchWord this$0;

   fun `ToolCatchWord$getClickableSpan$1`(var1: ToolCatchWord, var2: Int, var3: java.lang.String, var4: Int, var5: Int, var6: java.lang.String) {
      this.this$0 = var1;
      this.$position = var2;
      this.$text = var3;
      this.$start = var4;
      this.$wordIndex = var5;
      this.$sentencesIndex = var6;
   }

   @SensorsDataInstrumented
   public open fun onClick(widget: View) {
      Intrinsics.g(var1, "widget");
      BuildersKt.d(
         GlobalScope.a,
         Dispatchers.c(),
         null,
         new ToolCatchWord$getClickableSpan$1$onClick$1(var1, this.this$0, this.$position, this.$text, this.$start, this.$wordIndex, this.$sentencesIndex, null),
         2,
         null
      );
      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public open fun updateDrawState(ds: TextPaint) {
      Intrinsics.g(var1, "ds");
   }
}
