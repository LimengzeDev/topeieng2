package com.tpln.passbook.ext

import com.tpln.core.storage.TPSKV

public fun TPSKV.getIsOverSetAge(): Boolean {
   return false;
}

public fun TPSKV.getOralTopLevel(): Int {
   return 0;
}

public fun TPSKV.setEnPmIsCloseSkill(i: Int) {
}

public fun TPSKV.setEnPmIsNeedReviewSkill(i: Int) {
}

public fun TPSKV.setIsOverSetAge(status: Boolean) {
}

@JvmSynthetic
fun `setIsOverSetAge$default`(var0: TPSKV, var1: Boolean, var2: Int, var3: Any) {
}

public fun TPSKV.setOralTopLevel(topLevel: String?) {
}

