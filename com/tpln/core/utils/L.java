package com.tpln.core.utils

import android.util.Log
import com.orhanobut.logger.AndroidLogAdapter
import com.orhanobut.logger.Logger
import kotlin.jvm.internal.Intrinsics

object L private constructor() {
   @JvmStatic
   public L INSTANCE;

   private final val TAG: String
   private final val isDebug: Boolean

   @JvmStatic
   fun {
      var var2: L = new L();
      INSTANCE = var2;
      var var0: Int = AppManagerKt.getLoggerEnable();
      var var1: Boolean = true;
      if (var0 != 1) {
         var1 = false;
      }

      isDebug = var1;
      TAG = var2.getClass().getName();
      Logger.addLogAdapter(new AndroidLogAdapter());
   }


   @JvmStatic
   public fun d(msg: Any?) {
      if (isDebug && var0 != null) {
         Log.d(TAG, var0.toString());
      }
   }

   @JvmStatic
   public fun d(msg: String?) {
      var var1: java.lang.String = TAG;
      Intrinsics.f(TAG, "TAG");
      dl(var1, var0);
   }

   @JvmStatic
   public fun dl(tag: String, msg: String?) {
      Intrinsics.g(var0, "tag");
      if (isDebug && var1 != null) {
         Log.d(var0, var1);
      }
   }

   @JvmStatic
   public fun e(msg: String?) {
      if (isDebug && var0 != null) {
         Logger.e(var0, new Object[0]);
      }
   }

   @JvmStatic
   public fun el(tag: String, msg: String?) {
      Intrinsics.g(var0, "tag");
      if (isDebug && var1 != null) {
         Log.e(var0, var1);
      }
   }

   @JvmStatic
   public fun i(msg: String?) {
      if (isDebug && var0 != null) {
         Logger.i(var0, new Object[0]);
      }
   }

   @JvmStatic
   public fun il(tag: String, msg: String?) {
      Intrinsics.g(var0, "tag");
      if (isDebug && var1 != null) {
         Log.i(var0, var1);
      }
   }

   @JvmStatic
   public fun v(msg: String?) {
      if (isDebug && var0 != null) {
         Log.v(TAG, var0);
      }
   }

   @JvmStatic
   public fun vl(tag: String, msg: String?) {
      Intrinsics.g(var0, "tag");
      if (isDebug && var1 != null) {
         Log.v(var0, var1);
      }
   }

   @JvmStatic
   public fun w(msg: String?) {
      if (isDebug && var0 != null) {
         Logger.i(var0, new Object[0]);
      }
   }

   @JvmStatic
   public fun wl(tag: String, msg: String?) {
      Intrinsics.g(var0, "tag");
      if (isDebug && var1 != null) {
         Log.w(var0, var1);
      }
   }
}
