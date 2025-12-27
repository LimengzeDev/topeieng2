package com.tpln.crashlib.crash;

public abstract class ExceptionHandler {
   final void bandageExceptionHappened(Throwable var1) {
   }

   final void enterSafeMode() {
   }

   final void mayBeBlackScreen(Throwable var1) {
   }

   protected abstract void onBandageExceptionHappened(Throwable var1);

   protected abstract void onEnterSafeMode();

   protected void onMayBeBlackScreen(Throwable var1) {
   }

   protected abstract void onUncaughtExceptionHappened(Thread var1, Throwable var2);

   final void uncaughtExceptionHappened(Thread var1, Throwable var2) {
   }
}
