package com.tpln.classwork

import com.tpln.core.storage.TPS
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.DateUtil
import kotlin.jvm.internal.Intrinsics

public const val GET_HOMEWORK_DISMISS: String = "GET_HOMEWORK_DISMISS"
public const val Get_New_HomeWork_1: String = "getNewHomeWork1"
public const val HOMEWORK_EAR_TYPE: String = "Ear"
public const val HOMEWORK_ETI_TYPE: String = "ETI"
public const val HOMEWORK_LIST_EAR_TYPE: String = "磨耳朵"
public const val KEY_INTENT_PARAMS: String = "key_intent_params"
public const val STU_TASK_DETAIL: String = "/stu_task/detail"
public const val STU_TASK_DETAIL_DESC: String = "作业详情"
public const val STU_TASK_LIST: String = "/stu_task/list"
public const val STU_TASK_LIST_DESC: String = "作业列表"

public fun TPSKV.getClickCloseCurrentDay(): Boolean {
   Intrinsics.g(var0, "<this>");
   var var2: TPS = TPS.INSTANCE;
   var var1: StringBuilder = new StringBuilder();
   var1.append(DateUtil.INSTANCE.getCurrentDate("yyy-MM-dd"));
   var1.append(var0.getStudentId());
   return var2.get(var1.toString(), java.lang.Boolean.FALSE) as java.lang.Boolean;
}

public fun setClickCloseCurrentDay(close: Boolean?) {
   var var2: TPS = TPS.INSTANCE;
   var var3: StringBuilder = new StringBuilder();
   var3.append(DateUtil.INSTANCE.getCurrentDate("yyy-MM-dd"));
   var3.append(TPSKV.INSTANCE.getStudentId());
   var var4: java.lang.String = var3.toString();
   var var1: Boolean;
   if (var0 != null) {
      var1 = var0;
   } else {
      var1 = true;
   }

   var2.set(var4, var1);
}

@JvmSynthetic
fun `setClickCloseCurrentDay$default`(var0: java.lang.Boolean, var1: Int, var2: Any) {
   if ((var1 and 1) != 0) {
      var0 = java.lang.Boolean.TRUE;
   }

   setClickCloseCurrentDay(var0);
}

