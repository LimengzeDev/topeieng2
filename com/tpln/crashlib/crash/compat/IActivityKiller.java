package com.tpln.crashlib.crash.compat;

import android.os.Message;

public interface IActivityKiller {
   void finishLaunchActivity(Message var1);

   void finishPauseActivity(Message var1);

   void finishResumeActivity(Message var1);

   void finishStopActivity(Message var1);
}
