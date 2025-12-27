package com.tpln.crashlib.crash;

public interface CrashListener {
   void againStartApp();

   void recordException(Throwable var1);
}
