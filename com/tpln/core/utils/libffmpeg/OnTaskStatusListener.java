package com.tpln.core.utils.libffmpeg

interface OnTaskStatusListener {
   public abstract fun fail(errorMsg: String?) {
   }

   public abstract fun success(path: String?) {
   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
   }
}
