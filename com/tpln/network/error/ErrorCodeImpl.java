package com.tpln.network.error

import android.app.Activity
import com.tpln.network.interfaces.IErrorCode
import com.tpln.network.interfaces.IErrorCodeCallBack
import java.util.LinkedHashMap
import java.util.Map.Entry
import kotlin.jvm.internal.Intrinsics

object ErrorCodeImpl private constructor() : IErrorCode {
   @JvmStatic
   public ErrorCodeImpl INSTANCE = new ErrorCodeImpl();

   private final var callBackListI: MutableMap<String, IErrorCodeCallBack> = new LinkedHashMap()


   public override fun addErrorCodeLisener(activity: Activity, callBack: IErrorCodeCallBack) {
      Intrinsics.g(var1, "activity");
      Intrinsics.g(var2, "callBack");
      var var3: java.util.Map = callBackListI;
      var var4: java.lang.String = var1.getLocalClassName();
      Intrinsics.f(var4, "activity.localClassName");
      var3.put(var4, var2);
   }

   public override fun handleError(code: Int, message: String) {
      Intrinsics.g(var2, "message");
      var var3: java.util.Iterator = callBackListI.entrySet().iterator();

      while (var3.hasNext()) {
         ((var3.next() as Entry).getValue() as IErrorCodeCallBack).handleError(var1, var2);
      }
   }

   public override fun loginOut() {
      var var1: java.util.Iterator = callBackListI.entrySet().iterator();

      while (var1.hasNext()) {
         ((var1.next() as Entry).getValue() as IErrorCodeCallBack).loginOut();
      }
   }

   public override fun removeErrorCodeLisener(activity: Activity) {
      Intrinsics.g(var1, "activity");
      callBackListI.remove(var1.getLocalClassName());
   }
}
