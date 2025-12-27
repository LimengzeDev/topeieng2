package com.tpln.crashlib.crash;

import android.app.Application;
import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.tpln.core.utils.L;
import com.tpln.crashlib.bandage.IApp;
import com.tpln.crashlib.bandage.utils.CrashPortrayHelper;
import java.lang.Thread.UncaughtExceptionHandler;

public class CrashHandler implements UncaughtExceptionHandler {
   private static CrashHandler INSTANCE;
   public static final String TAG = "CrashHandler";
   private String crashFilePath;
   private boolean isFinishActivity;
   private boolean isWriteLog = true;
   private CrashListener listener;
   private Context mContext;
   private UncaughtExceptionHandler mDefaultHandler;

   private CrashHandler() {
      this.isFinishActivity = false;
      this.crashFilePath = "";
   }

   private void bandage() {
      while (true) {
         try {
            if (Looper.myLooper() == null) {
               Looper.prepare();
            }

            Looper.loop();
         } catch (Exception var2) {
            this.uncaughtException(Thread.currentThread(), var2);
            return;
         }
      }
   }

   public static CrashHandler getInstance() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.util.collections.fixed.FastFixedSet.contains(Object)" because "predset" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.lambda$removeErroneousNodes$1(FastExtendedPostdominanceHelper.java:231)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.iterateReachability(FastExtendedPostdominanceHelper.java:373)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.removeErroneousNodes(FastExtendedPostdominanceHelper.java:207)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.getExtendedPostdominators(FastExtendedPostdominanceHelper.java:63)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.findGeneralStatement(DomHelper.java:516)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:451)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:358)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:208)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic com/tpln/crashlib/crash/CrashHandler.INSTANCE Lcom/tpln/crashlib/crash/CrashHandler;
      // 03: ifnonnull 27
      // 06: ldc com/tpln/crashlib/crash/CrashHandler
      // 08: astore 0
      // 09: aload 0
      // 0a: monitorenter
      // 0b: getstatic com/tpln/crashlib/crash/CrashHandler.INSTANCE Lcom/tpln/crashlib/crash/CrashHandler;
      // 0e: ifnonnull 1d
      // 11: new com/tpln/crashlib/crash/CrashHandler
      // 14: astore 1
      // 15: aload 1
      // 16: invokespecial com/tpln/crashlib/crash/CrashHandler.<init> ()V
      // 19: aload 1
      // 1a: putstatic com/tpln/crashlib/crash/CrashHandler.INSTANCE Lcom/tpln/crashlib/crash/CrashHandler;
      // 1d: aload 0
      // 1e: monitorexit
      // 1f: goto 27
      // 22: astore 1
      // 23: aload 0
      // 24: monitorexit
      // 25: aload 1
      // 26: athrow
      // 27: getstatic com/tpln/crashlib/crash/CrashHandler.INSTANCE Lcom/tpln/crashlib/crash/CrashHandler;
      // 2a: areturn
   }

   private boolean handleException(Throwable var1) {
      if (var1 == null) {
         L.wl("CrashHandler", "handleException--- ex==null");
         return false;
      } else {
         String var2 = var1.getLocalizedMessage();
         if (var2 == null) {
            return false;
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("handleException--- ex-----");
            var3.append(var2);
            L.wl("CrashHandler", var3.toString());
            var1.printStackTrace();
            if (this.isWriteLog) {
               this.crashFilePath = CrashFileUtils.saveCrashInfoInFile(this.mContext, var1);
            }

            return true;
         }
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void initCustomBug(Throwable var1) {
      CrashListener var2 = this.listener;
      if (var2 != null) {
         try {
            var2.recordException(var1);
         } catch (Throwable var4) {
            var4.printStackTrace();
            return;
         }
      }
   }

   public void init(Application var1, CrashListener var2, IApp var3) {
      LifecycleCallback.getInstance().init(var1);
      if (this.isFinishActivity) {
         CrashHelper.getInstance().install(var1);
      }

      this.mContext = var1;
      this.listener = var2;
      this.mDefaultHandler = Thread.getDefaultUncaughtExceptionHandler();
      StringBuilder var5 = new StringBuilder();
      var5.append("init mDefaultHandler : ");
      var5.append(this.mDefaultHandler);
      L.dl("CrashHandler", var5.toString());
      Thread.setDefaultUncaughtExceptionHandler(this);
      CrashPortrayHelper.INSTANCE.init(var1, var3);
      StringBuilder var4 = new StringBuilder();
      var4.append("init mDefaultHandler : ");
      var4.append(Thread.getDefaultUncaughtExceptionHandler());
      L.dl("CrashHandler", var4.toString());
   }

   public void setFinishActivity(boolean var1) {
      this.isFinishActivity = var1;
   }

   public void setWriteLog(boolean var1) {
      this.isWriteLog = var1;
   }

   @Override
   public void uncaughtException(@NonNull Thread var1, @NonNull Throwable var2) {
      boolean var3 = this.handleException(var2);
      StringBuilder var4 = new StringBuilder();
      var4.append("uncaughtException--- handleException----");
      var4.append(var3);
      L.dl("CrashHandler", var4.toString());
      this.initCustomBug(var2);
      if (CrashPortrayHelper.INSTANCE.needBandage(var2, this.crashFilePath)) {
         this.bandage();
      } else {
         if (this.mDefaultHandler != null && !var3) {
            L.dl("CrashHandler", "uncaughtException--- ex----");
            this.mDefaultHandler.uncaughtException(var1, var2);
         } else if (this.mContext instanceof Application) {
            L.dl("CrashHandler", "handleException--- ex----重启activity-");
            CrashListener var5 = this.listener;
            if (var5 != null) {
               var5.againStartApp();
            }
         }

         if (this.isFinishActivity) {
            CrashHelper.getInstance().setSafe(var1, var2);
         }
      }
   }
}
