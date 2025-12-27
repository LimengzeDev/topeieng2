package com.tpln.crashlib.crash;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.app.Application;
import android.app.ActivityManager.RunningAppProcessInfo;
import android.app.ActivityManager.RunningTaskInfo;
import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Process;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public final class ProcessUtils {
   private static String currentProcessName;

   @RequiresPermission("android.permission.KILL_BACKGROUND_PROCESSES")
   public static Set<String> getAllBackgroundProcesses(Context var0) {
      List var1 = ((ActivityManager)var0.getSystemService("activity")).getRunningAppProcesses();
      HashSet var2 = new HashSet();
      if (var1 != null) {
         Iterator var3 = var1.iterator();

         while (var3.hasNext()) {
            Collections.addAll(var2, ((RunningAppProcessInfo)var3.next()).pkgList);
         }
      }

      return var2;
   }

   @Nullable
   public static String getCurrentProcessName(@NonNull Context var0) {
      if (!TextUtils.isEmpty(currentProcessName)) {
         return currentProcessName;
      } else {
         String var1 = getCurrentProcessNameByApplication();
         currentProcessName = var1;
         if (!TextUtils.isEmpty(var1)) {
            return currentProcessName;
         } else {
            var1 = getCurrentProcessNameByActivityThread();
            currentProcessName = var1;
            if (!TextUtils.isEmpty(var1)) {
               return currentProcessName;
            } else {
               String var2 = getCurrentProcessNameByActivityManager(var0);
               currentProcessName = var2;
               return var2;
            }
         }
      }
   }

   public static String getCurrentProcessNameByActivityManager(@NonNull Context var0) {
      if (var0 == null) {
         return null;
      } else {
         int var1 = Process.myPid();
         ActivityManager var3 = (ActivityManager)var0.getApplicationContext().getSystemService("activity");
         if (var3 != null) {
            List var4 = var3.getRunningAppProcesses();
            if (var4 != null) {
               for (RunningAppProcessInfo var2 : var4) {
                  if (var2.pid == var1) {
                     return var2.processName;
                  }
               }
            }
         }

         return null;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getCurrentProcessNameByActivityThread() {
      Object var1 = null;

      Throwable var10000;
      label61: {
         Object var2;
         try {
            Method var0 = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName");
            var0.setAccessible(true);
            var2 = var0.invoke(null);
         } catch (Throwable var8) {
            var10000 = var8;
            boolean var10001 = false;
            break label61;
         }

         String var9 = (String)var1;

         label52:
         try {
            if (var2 instanceof String) {
               var9 = (String)var2;
            }

            return var9;
         } catch (Throwable var7) {
            var10000 = var7;
            boolean var11 = false;
            break label52;
         }
      }

      Throwable var10 = var10000;
      var10.printStackTrace();
      return (String)var1;
   }

   public static String getCurrentProcessNameByApplication() {
      return VERSION.SDK_INT >= 28 ? Application.getProcessName() : null;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String getForegroundProcessName(Context var0) {
      List var3 = ((ActivityManager)var0.getSystemService("activity")).getRunningAppProcesses();
      if (var3 != null && var3.size() > 0) {
         for (RunningAppProcessInfo var4 : var3) {
            if (var4.importance == 100) {
               return var4.processName;
            }
         }
      }

      if (VERSION.SDK_INT > 21) {
         PackageManager var23 = var0.getPackageManager();
         Intent var21 = new Intent("android.settings.USAGE_ACCESS_SETTINGS");
         List var5 = var23.queryIntentActivities(var21, 65536);
         Log.i("ProcessUtils", var5.toString());
         if (var5.size() <= 0) {
            Log.i("ProcessUtils", "getForegroundProcessName: noun of access to usage information.");
            return "";
         }

         NameNotFoundException var10000;
         label126: {
            try {
               var24 = var23.getApplicationInfo(var0.getPackageName(), 0);
               var26 = (AppOpsManager)var0.getSystemService("appops");
               if (var26.checkOpNoThrow("android:get_usage_stats", var24.uid, var24.packageName) != 0) {
                  var21.addFlags(268435456);
                  var0.startActivity(var21);
               }
            } catch (NameNotFoundException var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label126;
            }

            try {
               if (var26.checkOpNoThrow("android:get_usage_stats", var24.uid, var24.packageName) != 0) {
                  Log.i("ProcessUtils", "getForegroundProcessName: refuse to device usage stats.");
                  return "";
               }
            } catch (NameNotFoundException var14) {
               var10000 = var14;
               boolean var28 = false;
               break label126;
            }

            try {
               var15 = (UsageStatsManager)var0.getSystemService("usagestats");
            } catch (NameNotFoundException var12) {
               var10000 = var12;
               boolean var29 = false;
               break label126;
            }

            var3 = null;
            List var16;
            if (var15 != null) {
               try {
                  long var1 = System.currentTimeMillis();
                  var16 = var15.queryUsageStats(4, var1 - 604800000L, var1);
               } catch (NameNotFoundException var11) {
                  var10000 = var11;
                  boolean var30 = false;
                  break label126;
               }
            } else {
               var16 = null;
            }

            if (var16 == null) {
               return "";
            }

            try {
               if (var16.isEmpty()) {
                  return "";
               }
            } catch (NameNotFoundException var10) {
               var10000 = var10;
               boolean var31 = false;
               break label126;
            }

            try {
               var27 = var16.iterator();
            } catch (NameNotFoundException var9) {
               var10000 = var9;
               boolean var32 = false;
               break label126;
            }

            UsageStats var17 = null;

            while (true) {
               try {
                  if (!var27.hasNext()) {
                     break;
                  }

                  var25 = (UsageStats)var27.next();
               } catch (NameNotFoundException var8) {
                  var10000 = var8;
                  boolean var33 = false;
                  break label126;
               }

               if (var17 != null) {
                  try {
                     if (var25.getLastTimeUsed() <= var17.getLastTimeUsed()) {
                        continue;
                     }
                  } catch (NameNotFoundException var7) {
                     var10000 = var7;
                     boolean var34 = false;
                     break label126;
                  }
               }

               var17 = var25;
            }

            String var18;
            if (var17 == null) {
               var18 = var3;
            } else {
               try {
                  var18 = var17.getPackageName();
               } catch (NameNotFoundException var6) {
                  var10000 = var6;
                  boolean var35 = false;
                  break label126;
               }
            }

            return var18;
         }

         NameNotFoundException var19 = var10000;
         var19.printStackTrace();
      }

      return "";
   }

   public static boolean isMainProcess(Context var0) {
      return var0.getPackageName().equals(getCurrentProcessName(var0));
   }

   public static boolean isRunningInForeground(Context var0) {
      boolean var1;
      if (VERSION.SDK_INT >= 21) {
         var1 = ProcessUtils.LollipopRunningProcessCompat.isRunningInForeground(var0);
      } else {
         var1 = ProcessUtils.RunningProcessCompat.isRunningInForeground(var0);
      }

      return var1;
   }

   @RequiresPermission("android.permission.KILL_BACKGROUND_PROCESSES")
   public static Set<String> killAllBackgroundProcesses(Context var0) {
      ActivityManager var4 = (ActivityManager)var0.getSystemService("activity");
      List var5 = var4.getRunningAppProcesses();
      HashSet var8 = new HashSet();
      if (var5 == null) {
         return var8;
      } else {
         Iterator var6 = var5.iterator();

         while (true) {
            boolean var3 = var6.hasNext();
            int var1 = 0;
            if (!var3) {
               Iterator var11 = var4.getRunningAppProcesses().iterator();

               while (var11.hasNext()) {
                  String[] var13 = ((RunningAppProcessInfo)var11.next()).pkgList;
                  int var10 = var13.length;

                  for (int var9 = 0; var9 < var10; var9++) {
                     var8.remove(var13[var9]);
                  }
               }

               return var8;
            }

            String[] var7 = ((RunningAppProcessInfo)var6.next()).pkgList;

            for (int var2 = var7.length; var1 < var2; var1++) {
               String var12 = var7[var1];
               var4.killBackgroundProcesses(var12);
               var8.add(var12);
            }
         }
      }
   }

   @SuppressLint({"MissingPermission"})
   public static boolean killBackgroundProcesses(Context var0, @NonNull String var1) {
      ActivityManager var3 = (ActivityManager)var0.getApplicationContext().getSystemService("activity");
      if (var3 == null) {
         return false;
      } else {
         List var2 = var3.getRunningAppProcesses();
         if (var2 != null && var2.size() != 0) {
            Iterator var6 = var2.iterator();

            while (var6.hasNext()) {
               if (Arrays.asList(((RunningAppProcessInfo)var6.next()).pkgList).contains(var1)) {
                  var3.killBackgroundProcesses(var1);
               }
            }

            List var4 = var3.getRunningAppProcesses();
            if (var4 != null && var4.size() != 0) {
               Iterator var5 = var4.iterator();

               while (var5.hasNext()) {
                  if (Arrays.asList(((RunningAppProcessInfo)var5.next()).pkgList).contains(var1)) {
                     return false;
                  }
               }
            }
         }

         return true;
      }
   }

   private static final class LollipopRunningProcessCompat extends ProcessUtils.RunningProcessCompat {
      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      public static boolean isRunningInForeground(Context var0) {
         Field var3;
         List var4;
         try {
            var3 = RunningAppProcessInfo.class.getDeclaredField("processState");
            var4 = ((ActivityManager)var0.getSystemService("activity")).getRunningAppProcesses();
         } catch (Exception var13) {
            boolean var10001 = false;
            return false;
         }

         if (var4 != null) {
            try {
               if (var4.isEmpty()) {
                  return false;
               }
            } catch (Exception var12) {
               boolean var17 = false;
               return false;
            }

            try {
               var14 = var0.getPackageName();
               var15 = var4.iterator();
            } catch (Exception var11) {
               boolean var18 = false;
               return false;
            }

            while (true) {
               int var1;
               RunningAppProcessInfo var6;
               try {
                  while (true) {
                     if (!var15.hasNext()) {
                        return false;
                     }

                     var6 = (RunningAppProcessInfo)var15.next();
                     if (var6.importance == 100) {
                        var1 = var6.importanceReasonCode;
                        break;
                     }
                  }
               } catch (Exception var7) {
                  boolean var19 = false;
                  break;
               }

               if (var1 == 0) {
                  Integer var5;
                  try {
                     var5 = var3.getInt(var6);
                  } catch (Exception var10) {
                     boolean var20 = false;
                     continue;
                  }

                  if (var5 != null) {
                     try {
                        if (var5 != 2) {
                           continue;
                        }

                        var16 = var6.pkgList;
                     } catch (Exception var9) {
                        boolean var21 = false;
                        continue;
                     }

                     if (var16 != null) {
                        try {
                           if (var16.length > 0) {
                              return var16[0].equals(var14);
                           }
                        } catch (Exception var8) {
                           boolean var22 = false;
                        }
                     }
                  }
               }
            }
         }

         return false;
      }
   }

   private static class RunningProcessCompat {
      private RunningProcessCompat() {
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      public static boolean isRunningInForeground(Context var0) {
         boolean var2 = false;

         List var3;
         try {
            var3 = ((ActivityManager)var0.getSystemService("activity")).getRunningTasks(1);
         } catch (Exception var5) {
            boolean var10001 = false;
            return var2;
         }

         if (var3 == null) {
            return var2;
         } else {
            boolean var1 = var2;

            try {
               if (!var3.isEmpty()) {
                  var1 = ((RunningTaskInfo)var3.get(0)).topActivity.getPackageName().equals(var0.getPackageName());
               }

               return var1;
            } catch (Exception var4) {
               boolean var6 = false;
               return var2;
            }
         }
      }
   }
}
