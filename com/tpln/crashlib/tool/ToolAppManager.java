package com.tpln.crashlib.tool;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.ActivityManager.RunningTaskInfo;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Stack;

public class ToolAppManager {
   private static Stack<Activity> activityStack;
   private static ToolAppManager instance;

   private ToolAppManager() {
      if (activityStack == null) {
         activityStack = new Stack<>();
      }
   }

   public static final List<Class> getActivitiesClass(Context param0, String param1, List<Class> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: new java/util/ArrayList
      // 03: dup
      // 04: invokespecial java/util/ArrayList.<init> ()V
      // 07: astore 5
      // 09: aload 0
      // 0a: invokevirtual android/content/Context.getPackageManager ()Landroid/content/pm/PackageManager;
      // 0d: aload 1
      // 0e: bipush 1
      // 0f: invokevirtual android/content/pm/PackageManager.getPackageInfo (Ljava/lang/String;I)Landroid/content/pm/PackageInfo;
      // 12: getfield android/content/pm/PackageInfo.activities [Landroid/content/pm/ActivityInfo;
      // 15: astore 0
      // 16: aload 0
      // 17: ifnull 67
      // 1a: aload 0
      // 1b: arraylength
      // 1c: istore 4
      // 1e: bipush 0
      // 1f: istore 3
      // 20: iload 3
      // 21: iload 4
      // 23: if_icmpge 52
      // 26: aload 0
      // 27: iload 3
      // 28: aaload
      // 29: astore 1
      // 2a: aload 1
      // 2b: getfield android/content/pm/ActivityInfo.name Ljava/lang/String;
      // 2e: invokestatic java/lang/Class.forName (Ljava/lang/String;)Ljava/lang/Class;
      // 31: astore 1
      // 32: ldc android/app/Activity
      // 34: aload 1
      // 35: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 38: ifeq 4c
      // 3b: aload 5
      // 3d: aload 1
      // 3e: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 43: pop
      // 44: goto 4c
      // 47: astore 1
      // 48: aload 1
      // 49: invokevirtual java/lang/ClassNotFoundException.printStackTrace ()V
      // 4c: iinc 3 1
      // 4f: goto 20
      // 52: aload 2
      // 53: ifnull 67
      // 56: aload 5
      // 58: aload 2
      // 59: invokeinterface java/util/List.removeAll (Ljava/util/Collection;)Z 2
      // 5e: pop
      // 5f: goto 67
      // 62: astore 0
      // 63: aload 0
      // 64: invokevirtual java/lang/Exception.printStackTrace ()V
      // 67: aload 5
      // 69: areturn
   }

   public static ToolAppManager getAppManager() {
      if (instance == null) {
         instance = new ToolAppManager();
      }

      return instance;
   }

   public void AppExit() {
      try {
         this.finishAllActivity();
         Process.killProcess(Process.myPid());
         System.exit(0);
      } catch (Exception var2) {
         var2.printStackTrace();
         System.exit(1);
      }
   }

   public void addActivity(Activity var1) {
      if (activityStack == null) {
         activityStack = new Stack<>();
      }

      activityStack.add(var1);
   }

   public Activity currentActivity() throws NoSuchElementException {
      Stack var1 = activityStack;
      return var1 == null || var1 != null && var1.size() <= 0 ? null : activityStack.lastElement();
   }

   public void finishActivity() {
      this.finishActivity(activityStack.lastElement());
   }

   public void finishActivity(Activity var1) {
      if (var1 != null && !var1.isFinishing()) {
         var1.finish();
      }
   }

   public void finishActivity(Class<?> var1) {
      for (Activity var3 : activityStack) {
         if (var3.getClass().equals(var1)) {
            this.finishActivity(var3);
            break;
         }
      }
   }

   public void finishAllActivity() {
      Stack var2 = activityStack;
      if (var2 != null) {
         for (int var1 = var2.size() - 1; var1 >= 0; var1--) {
            if (activityStack.get(var1) != null) {
               this.finishActivity(activityStack.get(var1));
            }
         }

         activityStack.clear();
      }
   }

   public void finishAllActivity(Activity var1) {
      int var3 = activityStack.size();

      for (int var2 = 0; var2 < var3; var2++) {
         if (activityStack.get(var2) != null && var1 != activityStack.get(var2)) {
            this.finishActivity(activityStack.get(var2));
         }
      }

      activityStack.clear();
      activityStack.add(var1);
   }

   public void finishUpActivity() {
      int var2 = activityStack.size();

      for (int var1 = 0; var1 < var2 - 1; var1++) {
         activityStack.pop().finish();
      }
   }

   public <T extends Activity> T getActivity(Class<T> var1) {
      Stack var2 = activityStack;
      if (var2 != null) {
         for (Activity var3 : var2) {
            if (var3.getClass().equals(var1)) {
               return (T)var3;
            }
         }
      }

      return null;
   }

   public Stack<Activity> getAllActivity() {
      if (activityStack == null) {
         activityStack = new Stack<>();
      }

      return activityStack;
   }

   public boolean isActivityExistsInStack(@NonNull Class<?> var1) {
      Stack var2 = activityStack;
      if (var2 != null && var2.size() > 0) {
         Iterator var3 = activityStack.iterator();

         while (var3.hasNext()) {
            if (((Activity)var3.next()).getClass().equals(var1)) {
               return true;
            }
         }
      }

      return false;
   }

   public boolean isActivityTop(Context var1, String var2) {
      if (TextUtils.isEmpty(var2)) {
         return false;
      } else {
         ActivityManager var3 = (ActivityManager)var1.getSystemService("activity");
         if (var3.getRunningTasks(1) != null
            && (var3.getRunningTasks(1) == null || var3.getRunningTasks(1).size() > 0)
            && var3.getRunningTasks(1).get(0) != null
            && (var3.getRunningTasks(1).get(0) == null || ((RunningTaskInfo)var3.getRunningTasks(1).get(0)).topActivity != null)) {
            String var4 = ((RunningTaskInfo)var3.getRunningTasks(1).get(0)).topActivity.getClassName();
            return TextUtils.isEmpty(var4) ? false : var4.equals(var2);
         } else {
            return false;
         }
      }
   }

   public void removeActivity(Activity var1) {
      if (activityStack == null) {
         activityStack = new Stack<>();
      }

      activityStack.remove(var1);
   }
}
