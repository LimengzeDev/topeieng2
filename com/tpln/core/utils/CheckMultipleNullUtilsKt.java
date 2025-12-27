package com.tpln.core.utils

import java.util.ArrayList
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2

public fun <R> checkMultipleNull(vararg args: R?): Boolean {
   return false;
}

public fun <R> checkMultipleNull(vararg args: R?, nullBlock: (ArrayList<out R?>) -> Unit, notNullBlock: (ArrayList<out R?>) -> Unit): Boolean {
   return false;
}

public fun <R> checkMultipleNull(vararg args: R?, callback: (Boolean, Array<out R?>) -> Unit): Boolean {
   return false;
}

@JvmSynthetic
fun `checkMultipleNull$default`(var0: Array<Any>, var1: Function1, var2: Function1, var3: Int, var4: Any): Boolean {
   return false;
}

@JvmSynthetic
fun `checkMultipleNull$default`(var0: Array<Any>, var1: Function2, var2: Int, var3: Any): Boolean {
   return false;
}

