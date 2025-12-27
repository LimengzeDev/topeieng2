package com.tpln.message.util

import android.os.Build.VERSION
import android.text.Html
import android.text.Spanned
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import kotlin.jvm.internal.Intrinsics

public fun <T> MutableLiveData<T>.asLiveData(): LiveData<T> {
   Intrinsics.g(var0, "<this>");
   return var0;
}

public fun fromHtmlCompat(source: String): Spanned {
   Intrinsics.g(var0, "source");
   var var1: Spanned;
   if (VERSION.SDK_INT >= 24) {
      var1 = Html.fromHtml(var0, 0);
      Intrinsics.f(var1, "{\n        Html.fromHtml(…M_HTML_MODE_LEGACY)\n    }");
   } else {
      var1 = Html.fromHtml(var0);
      Intrinsics.f(var1, "{\n        Html.fromHtml(source)\n    }");
   }

   return var1;
}

