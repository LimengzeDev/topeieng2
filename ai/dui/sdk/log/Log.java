package ai.dui.sdk.log;

import android.app.ActivityManager;
import android.app.ActivityManager.RunningAppProcessInfo;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.Process;
import android.os.Build.VERSION;
import com.aispeech.common.lif;
import com.aispeech.kernel.ailog.LogImp;
import com.aispeech.kernel.ailog.Xlog;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import java.util.concurrent.atomic.AtomicBoolean;

public class Log {
   public static final int LEVEL_DEBUG = 1;
   public static final int LEVEL_ERROR = 4;
   public static final int LEVEL_FATAL = 5;
   public static final int LEVEL_INFO = 2;
   public static final int LEVEL_NONE = 6;
   public static final int LEVEL_VERBOSE = 0;
   public static final int LEVEL_WARNING = 3;
   private static String a;
   private static String b;
   private static int c;
   private static final AtomicBoolean d = new AtomicBoolean(false);
   private static LogImp e;
   private static Uploader f = null;
   private static ldo g = null;
   private static final String h;

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      StringBuilder var0 = new StringBuilder();

      label20:
      try {
         var0.append("VERSION.RELEASE:[");
         var0.append(VERSION.RELEASE);
         var0.append("] VERSION.CODENAME:[");
         var0.append(VERSION.CODENAME);
         var0.append("] VERSION.INCREMENTAL:[");
         var0.append(VERSION.INCREMENTAL);
         var0.append("] BOARD:[");
         var0.append(Build.BOARD);
         var0.append("] DEVICE:[");
         var0.append(Build.DEVICE);
         var0.append("] DISPLAY:[");
         var0.append(Build.DISPLAY);
         var0.append("] FINGERPRINT:[");
         var0.append(Build.FINGERPRINT);
         var0.append("] HOST:[");
         var0.append(Build.HOST);
         var0.append("] MANUFACTURER:[");
         var0.append(Build.MANUFACTURER);
         var0.append("] MODEL:[");
         var0.append(Build.MODEL);
         var0.append("] PRODUCT:[");
         var0.append(Build.PRODUCT);
         var0.append("] TAGS:[");
         var0.append(Build.TAGS);
         var0.append("] TYPE:[");
         var0.append(Build.TYPE);
         var0.append("] USER:[");
         var0.append(Build.USER);
         var0.append("]");
      } catch (Throwable var3) {
         var3.printStackTrace();
         break label20;
      }

      h = var0.toString();
   }

   private static String a(Context var0) {
      int var1 = Process.myPid();
      List var3 = ((ActivityManager)var0.getSystemService("activity")).getRunningAppProcesses();
      if (var3 == null) {
         return "main";
      } else {
         for (RunningAppProcessInfo var4 : var3) {
            if (var4.pid == var1) {
               return var4.processName;
            }
         }

         return "main";
      }
   }

   public static void d(String var0, String var1) {
      d(var0, var1, null);
   }

   public static void d(String var0, String var1, Throwable var2) {
      LogImp var3 = e;
      if (var3 != null && var3.getLogLevel(0L) <= 1) {
         String var5;
         if (var2 == null) {
            var5 = var1;
         } else {
            StringBuilder var6 = new StringBuilder();
            var6.append(var1);
            var6.append("\n");
            var6.append(android.util.Log.getStackTraceString(var2));
            var5 = var6.toString();
         }

         String var4 = var5;
         if (var5 == null) {
            var4 = "";
         }

         e.logD(0L, var0, "", "", 0, Process.myPid(), Thread.currentThread().getId(), Looper.getMainLooper().getThread().getId(), var4);
      }

      if (c <= 1) {
         android.util.Log.d(var0, var1, var2);
      }
   }

   public static void e(String var0, String var1) {
      e(var0, var1, null);
   }

   public static void e(String var0, String var1, Throwable var2) {
      LogImp var3 = e;
      if (var3 != null && var3.getLogLevel(0L) <= 4) {
         String var5;
         if (var2 == null) {
            var5 = var1;
         } else {
            StringBuilder var6 = new StringBuilder();
            var6.append(var1);
            var6.append("\n");
            var6.append(android.util.Log.getStackTraceString(var2));
            var5 = var6.toString();
         }

         String var4 = var5;
         if (var5 == null) {
            var4 = "";
         }

         e.logE(0L, var0, "", "", 0, Process.myPid(), Thread.currentThread().getId(), Looper.getMainLooper().getThread().getId(), var4);
      }

      if (c <= 4) {
         android.util.Log.e(var0, var1, var2);
      }
   }

   public static void f(String var0, String var1) {
      f(var0, var1, null);
   }

   public static void f(String var0, String var1, Throwable var2) {
      LogImp var3 = e;
      if (var3 != null && var3.getLogLevel(0L) <= 5) {
         String var5;
         if (var2 == null) {
            var5 = var1;
         } else {
            StringBuilder var6 = new StringBuilder();
            var6.append(var1);
            var6.append("\n");
            var6.append(android.util.Log.getStackTraceString(var2));
            var5 = var6.toString();
         }

         String var4 = var5;
         if (var5 == null) {
            var4 = "";
         }

         e.logF(0L, var0, "", "", 0, Process.myPid(), Thread.currentThread().getId(), Looper.getMainLooper().getThread().getId(), var4);
      }

      if (c <= 5) {
         android.util.Log.e(var0, var1, var2);
      }
   }

   public static void flush() {
      LogImp var0 = e;
      if (var0 != null) {
         var0.appenderFlush(0L, false);
      }
   }

   public static void flushSync() {
      LogImp var0 = e;
      if (var0 != null) {
         var0.appenderFlush(0L, true);
      }
   }

   public static int getConsoleLogLevel() {
      return c;
   }

   public static String getSysInfo() {
      return h;
   }

   public static void i(String var0, String var1) {
      i(var0, var1, null);
   }

   public static void i(String var0, String var1, Throwable var2) {
      LogImp var3 = e;
      if (var3 != null && var3.getLogLevel(0L) <= 2) {
         String var5;
         if (var2 == null) {
            var5 = var1;
         } else {
            StringBuilder var6 = new StringBuilder();
            var6.append(var1);
            var6.append("\n");
            var6.append(android.util.Log.getStackTraceString(var2));
            var5 = var6.toString();
         }

         String var4 = var5;
         if (var5 == null) {
            var4 = "";
         }

         e.logI(0L, var0, "", "", 0, Process.myPid(), Thread.currentThread().getId(), Looper.getMainLooper().getThread().getId(), var4);
      }

      if (c <= 2) {
         android.util.Log.i(var0, var1, var2);
      }
   }

   public static void init(Context var0) {
      init(var0, new LogConfig.Builder(var0).build());
   }

   public static void init(Context var0, LogConfig var1) {
      if (d.getAndSet(true)) {
         android.util.Log.d("ALOG", "had initialized, ignore");
      } else if (var1.salvageEnabled && var1.apiKey == null) {
         throw new IllegalArgumentException("open log salvage need application id");
      } else {
         android.util.Log.d("ALOG", "initialize start");
         a = var1.apiKey;
         b = var1.apiSecret;
         c = var1.consoleLogLevel;
         System.loadLibrary("ailog");
         File var2 = new File(var0.getFilesDir(), "alog-cache");
         String var3 = a(var0);
         Xlog var4 = new Xlog();
         e = var4;
         var4.appenderOpen(var1.fileLogLevel, 0, var2.getAbsolutePath(), var1.fileLogDir, var3, var1.cacheDays);
         e.setConsoleLogOpen(0L, false);
         StringBuilder var6 = new StringBuilder("logConfig: \n");
         var6.append(var1.toString());
         i("ALOG", var6.toString());
         i("ALOG", "namePrefix: ".concat(String.valueOf(var3)));
         StringBuilder var7 = new StringBuilder("cacheDir: ");
         var7.append(var2.getAbsolutePath());
         i("ALOG", var7.toString());
         String var5;
         if (lif.l(var1.deviceId)) {
            var5 = com.aispeech.d.ldo.a(var0);
         } else {
            var5 = var1.deviceId;
         }

         StringBuilder var8 = new StringBuilder("deviceId: auto=");
         var8.append(lif.l(var1.deviceId));
         var8.append(", value=");
         var8.append(var5);
         i("ALOG", var8.toString());
         Iterator var9 = ServiceLoader.load(Uploader.class).iterator();
         if (var9.hasNext()) {
            Uploader var10 = (Uploader)var9.next();
            f = var10;
            var10.initialize(var0.getApplicationContext(), var5, a, b);
            StringBuilder var11 = new StringBuilder("uploader service found: ");
            var11.append(f.getClass());
            i("ALOG", var11.toString());
         } else {
            i("ALOG", "uploader service not found");
         }

         g = new ldo(a, b, var5, var1.fileLogDir, var1.outputCacheDir);
         if (var1.salvageEnabled) {
            if (lif.l(a) || lif.l(b)) {
               throw new IllegalStateException("open log salvage need api key and secret");
            }

            if (f == null) {
               throw new IllegalStateException("open log salvage need upload implement");
            }
         }

         new DateChecker(var0, var1.cacheDays, var1.fileLogDir, var3);
         android.util.Log.d("ALOG", "initialize finish");
      }
   }

   public static boolean isSalvageEnabled() {
      return false;
   }

   public static void setConsoleLogLevel(int var0) {
      c = var0;
      android.util.Log.w("ALOG", "new console log level: ".concat(String.valueOf(var0)));
   }

   public static void uploadLog(String var0) throws Exception {
      if (lif.l(a) || lif.l(b)) {
         throw new IllegalStateException("upload log need api key and secret");
      } else if (f != null) {
         SalvageTask var1 = g.a();
         var1.setDescription(var0);
         v("ALOG", "Manual upload finish, result=".concat(String.valueOf(f.upload(var1))));
      } else {
         throw new IllegalStateException("upload need uploader implement");
      }
   }

   public static void v(String var0, String var1) {
      v(var0, var1, null);
   }

   public static void v(String var0, String var1, Throwable var2) {
      LogImp var3 = e;
      if (var3 != null && var3.getLogLevel(0L) <= 0) {
         String var5;
         if (var2 == null) {
            var5 = var1;
         } else {
            StringBuilder var6 = new StringBuilder();
            var6.append(var1);
            var6.append("\n");
            var6.append(android.util.Log.getStackTraceString(var2));
            var5 = var6.toString();
         }

         String var4 = var5;
         if (var5 == null) {
            var4 = "";
         }

         e.logV(0L, var0, "", "", 0, Process.myPid(), Thread.currentThread().getId(), Looper.getMainLooper().getThread().getId(), var4);
      }

      if (c <= 0) {
         android.util.Log.v(var0, var1, var2);
      }
   }

   public static void w(String var0, String var1) {
      w(var0, var1, null);
   }

   public static void w(String var0, String var1, Throwable var2) {
      LogImp var3 = e;
      if (var3 != null && var3.getLogLevel(0L) <= 3) {
         String var5;
         if (var2 == null) {
            var5 = var1;
         } else {
            StringBuilder var6 = new StringBuilder();
            var6.append(var1);
            var6.append("\n");
            var6.append(android.util.Log.getStackTraceString(var2));
            var5 = var6.toString();
         }

         String var4 = var5;
         if (var5 == null) {
            var4 = "";
         }

         e.logW(0L, var0, "", "", 0, Process.myPid(), Thread.currentThread().getId(), Looper.getMainLooper().getThread().getId(), var4);
      }

      if (c <= 3) {
         android.util.Log.w(var0, var1, var2);
      }
   }
}
