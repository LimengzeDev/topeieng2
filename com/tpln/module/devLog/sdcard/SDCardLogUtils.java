package com.tpln.module.devLog.sdcard

import android.app.Activity
import java.io.File
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1

object SDCardLogUtils private constructor() {
   @JvmStatic
   public SDCardLogUtils INSTANCE = new SDCardLogUtils();


   @JvmStatic
   fun `listSDCardFiles$lambda-3`(var0: Array<File>, var1: Activity, var2: Function0, var3: Function1) {
   }

   @JvmStatic
   fun `listSDCardFiles$lambda-3$lambda-0`(var0: Function0, var1: Activity, var2: StringBuilder) {
   }

   @JvmStatic
   fun `listSDCardFiles$lambda-3$lambda-1`(var0: Function1) {
   }

   @JvmStatic
   fun `listSDCardFiles$lambda-3$lambda-2`(var0: Function1, var1: Exception) {
   }

   public fun listSDCardFiles(activity: Activity, success: (() -> Unit)?, error: ((String) -> Unit)?) {
   }
}
