package com.tpln.crashlib.crash;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;

public class KillSelfService extends Service {
   private Handler handler;
   private String packageName;

   public IBinder onBind(Intent var1) {
      return null;
   }

   public void onDestroy() {
   }

   public int onStartCommand(Intent var1, int var2, int var3) {
      return 0;
   }
}
