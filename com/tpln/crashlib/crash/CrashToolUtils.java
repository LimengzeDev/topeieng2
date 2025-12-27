package com.tpln.crashlib.crash;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Process;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tpln.core.utils.L;
import com.tpln.crashlib.tool.ToolAppManager;
import java.util.List;

public final class CrashToolUtils {
   private static void exitApp() {
      finishActivity();
      killCurrentProcess(true);
   }

   private static void finishActivity() {
      Activity var0 = ToolAppManager.getAppManager().currentActivity();
      if (var0 != null && !var0.isFinishing()) {
         if (var0.isTaskRoot()) {
            var0.moveTaskToBack(false);
         } else {
            var0.moveTaskToBack(true);
         }
      }
   }

   private static void finishAllActivity() {
      ToolAppManager.getAppManager().finishAllActivity();
   }

   private static Intent getLaunchAppIntent(Context var0, String var1) {
      return getLaunchAppIntent(var0, var1, false);
   }

   private static Intent getLaunchAppIntent(Context var0, String var1, boolean var2) {
      String var4 = getLauncherActivity(var0, var1);
      if (!var4.isEmpty()) {
         Intent var3 = new Intent("android.intent.action.MAIN");
         var3.addCategory("android.intent.category.LAUNCHER");
         var3.setComponent(new ComponentName(var1, var4));
         Intent var5 = var3;
         if (var2) {
            var5 = var3.addFlags(268435456);
         }

         return var5;
      } else {
         return null;
      }
   }

   @Nullable
   private static Class<? extends Activity> getLauncherActivity(@NonNull Context var0) {
      Intent var3 = var0.getPackageManager().getLaunchIntentForPackage(var0.getPackageName());
      if (var3 != null && var3.getComponent() != null) {
         try {
            return (Class<? extends Activity>)Class.forName(var3.getComponent().getClassName());
         } catch (ClassNotFoundException var2) {
            StringBuilder var4 = new StringBuilder();
            var4.append("CrashHandler");
            var4.append(var2.getLocalizedMessage());
            L.e(var4.toString());
         }
      }

      return null;
   }

   private static String getLauncherActivity(Context var0, @NonNull String var1) {
      Intent var4 = new Intent("android.intent.action.MAIN", null);
      var4.addCategory("android.intent.category.LAUNCHER");
      var4.setPackage(var1);
      List var6 = var0.getApplicationContext().getPackageManager().queryIntentActivities(var4, 0);
      int var3 = var6.size();
      if (var3 == 0) {
         return "";
      } else {
         for (int var2 = 0; var2 < var3; var2++) {
            ResolveInfo var5 = (ResolveInfo)var6.get(var2);
            if (var5.activityInfo.processName.equals(var1)) {
               return var5.activityInfo.name;
            }
         }

         return ((ResolveInfo)var6.get(0)).activityInfo.name;
      }
   }

   @Nullable
   private static Class<? extends Activity> getRestartActivityClassWithIntentFilter(@NonNull Context var0) {
      Intent var1 = new Intent().setPackage(var0.getPackageName());
      List var3 = var0.getPackageManager().queryIntentActivities(var1, 64);
      if (var3.size() > 0) {
         ResolveInfo var4 = (ResolveInfo)var3.get(0);

         try {
            return (Class<? extends Activity>)Class.forName(var4.activityInfo.name);
         } catch (ClassNotFoundException var2) {
            StringBuilder var5 = new StringBuilder();
            var5.append("CrashHandler");
            var5.append(var2.getMessage());
            L.e(var5.toString());
         }
      }

      return null;
   }

   @Nullable
   private static Class<? extends Activity> guessRestartActivityClass(@NonNull Context var0) {
      Class var2 = getRestartActivityClassWithIntentFilter(var0);
      Class var1 = var2;
      if (var2 == null) {
         var1 = getLauncherActivity(var0);
      }

      return var1;
   }

   public static void killCurrentProcess(boolean var0) {
      Process.killProcess(Process.myPid());
      if (var0) {
         System.exit(10);
      } else {
         System.exit(0);
      }
   }

   public static void reStartApp1(Context var0, long var1) {
      Intent var3 = new Intent(var0, KillSelfService.class);
      var3.putExtra("PackageName", var0.getPackageName());
      var3.putExtra("Delayed", var1);
      var0.startService(var3);
      L.wl("CrashHandler", "reStartApp--- 用来重启本APP--1---");
      killCurrentProcess(true);
   }

   public static void reStartApp2(Context var0, long var1, Class var3) {
      Intent var4 = new Intent(var0.getApplicationContext(), var3);
      var4.setFlags(268435456);
      if (var4.getComponent() != null) {
         var4.setAction("android.intent.action.MAIN");
         var4.addCategory("android.intent.category.LAUNCHER");
      }

      PendingIntent var6 = PendingIntent.getActivity(var0.getApplicationContext(), 0, var4, 1073741824);
      ((AlarmManager)var0.getSystemService("alarm")).set(1, System.currentTimeMillis() + var1, var6);
      StringBuilder var5 = new StringBuilder();
      var5.append("reStartApp--- 用来重启本APP--2---");
      var5.append(var3);
      L.wl("CrashHandler", var5.toString());
      killCurrentProcess(true);
   }

   public static void reStartApp3(Context var0) {
      String var1 = var0.getPackageName();
      Activity var4 = ToolAppManager.getAppManager().currentActivity();
      Class var3 = guessRestartActivityClass(var4);
      StringBuilder var2 = new StringBuilder();
      var2.append("reStartApp--- 用来重启本APP--3-");
      var2.append(var1);
      var2.append("--");
      var2.append(var3);
      L.wl("CrashHandler", var2.toString());
      restartApplicationWithIntent(var4, new Intent(var4, var3));
   }

   public static void reStartApp4(Context var0) {
      relaunchApp(var0, false);
   }

   public static void reStartApp5(Context var0, String var1) {
      if (var1 != null && var1.length() != 0) {
         if (var0 == null) {
            return;
         }

         Intent var2 = getLaunchAppIntent(var0, var1);
         if (var2 == null) {
            Log.e("AppUtils", "Didn't exist launcher activity.");
            return;
         }

         var0.startActivity(var2);
      }
   }

   public static void relaunchApp(Context var0, boolean var1) {
      Intent var2 = getLaunchAppIntent(var0, var0.getApplicationContext().getPackageName(), true);
      if (var2 == null) {
         Log.e("AppUtils", "Didn't exist launcher activity.");
      } else {
         var2.addFlags(335577088);
         var0.startActivity(var2);
         if (var1) {
            Process.killProcess(Process.myPid());
            System.exit(0);
         }
      }
   }

   private static void restartApplicationWithIntent(@NonNull Activity var0, @NonNull Intent var1) {
      var1.addFlags(270565376);
      if (var1.getComponent() != null) {
         var1.setAction("android.intent.action.MAIN");
         var1.addCategory("android.intent.category.LAUNCHER");
      }

      var0.startActivity(var1);
      var0.finish();
      killCurrentProcess(true);
   }

   public static void startCrashListActivity(Context var0) {
      Intent var1 = new Intent(var0.getApplicationContext(), CrashListActivity.class);
      var1.addFlags(268435456);
      var0.getApplicationContext().startActivity(var1);
   }

   public static void startCrashTestActivity(Context var0) {
      var0.startActivity(new Intent(var0, CrashTestActivity.class));
   }
}
