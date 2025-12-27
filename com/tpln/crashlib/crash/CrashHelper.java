package com.tpln.crashlib.crash;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Build.VERSION;
import android.os.Handler.Callback;
import com.tpln.core.utils.L;
import com.tpln.crashlib.crash.compat.ActivityKillerV15_V20;
import com.tpln.crashlib.crash.compat.ActivityKillerV21_V23;
import com.tpln.crashlib.crash.compat.ActivityKillerV24_V25;
import com.tpln.crashlib.crash.compat.ActivityKillerV26;
import com.tpln.crashlib.crash.compat.ActivityKillerV28;
import com.tpln.crashlib.crash.compat.IActivityKiller;
import java.lang.reflect.Field;
import me.weishu.reflection.Reflection;

public final class CrashHelper {
   private static CrashHelper INSTANCE;
   private static IActivityKiller sActivityKiller;
   private static ExceptionHandler sExceptionHandler;
   private static boolean sInstalled;
   private static boolean sIsSafeMode;

   private CrashHelper() {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static CrashHelper getInstance() {
      if (INSTANCE == null) {
         Class<CrashHelper> var0 = CrashHelper.class;
         synchronized (var0){} // $VF: monitorenter 

         Throwable var10000;
         label108: {
            try {
               if (INSTANCE == null) {
                  CrashHelper var1 = new CrashHelper();
                  INSTANCE = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label108;
            }

            label105:
            try {
               // $VF: monitorexit
               return INSTANCE;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var15 = false;
               break label105;
            }
         }

         while (true) {
            Throwable var14 = var10000;

            try {
               // $VF: monitorexit
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var16 = false;
               continue;
            }
         }
      } else {
         return INSTANCE;
      }
   }

   private void hookmH() throws Exception {
      Class var2 = Class.forName("android.app.ActivityThread");
      Object var1 = var2.getDeclaredMethod("currentActivityThread").invoke(null);
      Field var4 = var2.getDeclaredField("mH");
      var4.setAccessible(true);
      var1 = (Handler)var4.get(var1);
      Field var5 = Handler.class.getDeclaredField("mCallback");
      var5.setAccessible(true);
      var5.set(var1, new Callback(this, (Handler)var1) {
         final CrashHelper this$0;
         final Handler val$mhHandler;

         public boolean handleMessage(Message var1) {
            return false;
         }
      });
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void initActivityKiller() {
      int var1 = VERSION.SDK_INT;
      if (var1 >= 28) {
         sActivityKiller = new ActivityKillerV28();
      } else if (var1 >= 26) {
         sActivityKiller = new ActivityKillerV26();
      } else if (var1 == 25 || var1 == 24) {
         sActivityKiller = new ActivityKillerV24_V25();
      } else if (var1 >= 21 && var1 <= 23) {
         sActivityKiller = new ActivityKillerV21_V23();
      } else if (var1 >= 15 && var1 <= 20) {
         sActivityKiller = new ActivityKillerV15_V20();
      } else if (var1 < 15) {
         sActivityKiller = new ActivityKillerV15_V20();
      }

      try {
         this.hookmH();
      } catch (Throwable var4) {
         var4.printStackTrace();
         return;
      }
   }

   private void notifyException(Throwable var1) {
      if (sExceptionHandler != null) {
         if (this.isSafeMode()) {
            sExceptionHandler.bandageExceptionHappened(var1);
         } else {
            sExceptionHandler.uncaughtExceptionHappened(Looper.getMainLooper().getThread(), var1);
            this.safeMode();
         }
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void install(Context var1) {
      if (!sInstalled) {
         label22:
         try {
            Reflection.a(var1);
         } catch (Throwable var3) {
            var3.printStackTrace();
            break label22;
         }

         sInstalled = true;
         this.initActivityKiller();
      }
   }

   protected void isChoreographerException(Throwable var1) {
      if (var1 != null && sExceptionHandler != null) {
         StackTraceElement[] var3 = var1.getStackTrace();
         if (var3 == null) {
            return;
         }

         for (int var2 = var3.length - 1; var2 > -1; var2--) {
            if (var3.length - var2 > 20) {
               return;
            }

            StackTraceElement var4 = var3[var2];
            if ("android.view.Choreographer".equals(var4.getClassName())
               && "Choreographer.java".equals(var4.getFileName())
               && "doFrame".equals(var4.getMethodName())) {
               sExceptionHandler.mayBeBlackScreen(var1);
               return;
            }
         }
      }
   }

   protected boolean isSafeMode() {
      return sIsSafeMode;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected void safeMode() {
      sIsSafeMode = true;
      ExceptionHandler var1 = sExceptionHandler;
      if (var1 != null) {
         var1.enterSafeMode();
      }

      while (true) {
         try {
            Looper.loop();
         } catch (Throwable var3) {
            this.isChoreographerException(var3);
            if (sExceptionHandler != null) {
               sExceptionHandler.bandageExceptionHappened(var3);
            }
            continue;
         }
      }
   }

   public void setExceptionHandler(ExceptionHandler var1) {
      sExceptionHandler = var1;
   }

   protected void setSafe(Thread var1, Throwable var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append("setSafe--- thread-----");
      var3.append(var1.getName());
      L.wl("CrashHandler", var3.toString());
      if (var1 == Looper.getMainLooper().getThread()) {
         getInstance().isChoreographerException(var2);
         getInstance().safeMode();
         L.wl("CrashHandler", "setSafe--- safeMode-----");
      }
   }
}
