package com.tpln.crashlib.crash.compat;

import android.os.IBinder;
import android.os.Message;

public class ActivityKillerV24_V25 implements IActivityKiller {
   private void finish(IBinder var1) throws Exception {
   }

   private void finishSomeArgs(Message var1) {
   }

   @Override
   public void finishLaunchActivity(Message var1) {
   }

   @Override
   public void finishPauseActivity(Message var1) {
   }

   @Override
   public void finishResumeActivity(Message var1) {
   }

   @Override
   public void finishStopActivity(Message var1) {
   }
}
