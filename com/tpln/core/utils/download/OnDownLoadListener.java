package com.tpln.core.utils.download

interface OnDownLoadListener {
   public abstract fun completed() {
   }

   public abstract fun error(e: Throwable?) {
   }

   public abstract fun onPause() {
   }

   public abstract fun progress(progress: Int) {
   }
}
