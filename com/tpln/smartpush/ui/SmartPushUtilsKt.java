package com.tpln.smartpush.ui

import com.tpln.core.storage.TPS
import com.tpln.core.storage.TPSKV
import kotlin.jvm.internal.Intrinsics

public fun TPSKV.getClickedJump(): Boolean {
   Intrinsics.g(var0, "<this>");
   var var2: TPS = TPS.INSTANCE;
   var var1: StringBuilder = new StringBuilder();
   var1.append(TPSKV.INSTANCE.getStudentId());
   var1.append("_ClickedJump");
   return var2.get(var1.toString(), java.lang.Boolean.FALSE) as java.lang.Boolean;
}

public fun TPSKV.setClickedJump(clicked: Boolean) {
   Intrinsics.g(var0, "<this>");
   var var2: TPS = TPS.INSTANCE;
   var var3: StringBuilder = new StringBuilder();
   var3.append(TPSKV.INSTANCE.getStudentId());
   var3.append("_ClickedJump");
   var2.set(var3.toString(), var1);
}

