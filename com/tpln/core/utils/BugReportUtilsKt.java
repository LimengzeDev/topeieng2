package com.tpln.core.utils

public fun reportException(errorCode: String, errorMessage: String, additionalInfo: String?) {
}

public fun reportException(errorCode: String, errorMessage: String, additionalInfo: String?, customException: CustomBizException) {
}

@JvmSynthetic
fun `reportException$default`(var0: java.lang.String, var1: java.lang.String, var2: java.lang.String, var3: Int, var4: Any) {
}

@JvmSynthetic
fun `reportException$default`(var0: java.lang.String, var1: java.lang.String, var2: java.lang.String, var3: CustomBizException, var4: Int, var5: Any) {
}

