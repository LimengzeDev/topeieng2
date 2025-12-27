package com.tpln.core.utils

import androidx.lifecycle.Observer

private class ObserverWrapper<T>(observer: Observer<in Any>?) : Observer<T> {
   private final var observer: Observer<in Any>?


   private fun isCall(): Boolean {
      return false;
   }

   public open fun onChanged(t: Any) {
   }
}
