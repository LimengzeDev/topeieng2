package com.tpln.core.router.provider.test

import android.content.Context
import com.alibaba.android.arouter.facade.annotation.Route
import kotlin.jvm.internal.Intrinsics

@Route(path = "/test/test")
class KTestProviderImpl : IKTestProvider {
   public open fun init(context: Context?) {
   }

   public override fun test(param: String): String {
      Intrinsics.g(var1, "param");
      return "KTestProviderImpl";
   }
}
