package com.tpln.deepread.impl

import android.app.Activity
import android.content.Context
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.core.utils.MyUtilsKt
import com.tpln.deepread.activity.DrMainActivity
import com.tpln.deepread.provider.ReadProvider
import kotlin.jvm.internal.Intrinsics

@Route(name = "泛读回调", path = "/deepread/provider")
class ReadProviderImpl : ReadProvider {
   public override fun extensiveReadEnd() {
      var var1: Any = MyUtilsKt.getMActivityList().getLast();
      Intrinsics.f(var1, "mActivityList.last");
      var1 = var1 as Activity;
      if (!(var1 as Activity).isFinishing() && var1 as Activity is DrMainActivity) {
         (var1 as DrMainActivity).readExtensiveEnd();
      }
   }

   public open fun init(context: Context?) {
   }

   public override fun updateExtensiveSentenceRead(currentSentenceIndex: Int) {
      var var2: Any = MyUtilsKt.getMActivityList().getLast();
      Intrinsics.f(var2, "mActivityList.last");
      var2 = var2 as Activity;
      if (!(var2 as Activity).isFinishing() && var2 as Activity is DrMainActivity) {
         (var2 as DrMainActivity).updateExtensiveSentenceRead(var1);
      }
   }
}
