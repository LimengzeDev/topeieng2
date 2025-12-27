package com.tpln.crashlib.crash;

import android.app.Activity;
import android.app.Application;
import android.app.Application.ActivityLifecycleCallbacks;
import android.os.Bundle;
import com.tpln.core.utils.L;
import com.tpln.crashlib.tool.ToolAppManager;

public class LifecycleCallback implements ActivityLifecycleCallbacks {
   private LifecycleCallback() {
   }

   public static LifecycleCallback getInstance() {
      return LifecycleCallback.HolderClass.INSTANCE;
   }

   public void init(Application var1) {
      var1.registerActivityLifecycleCallbacks(this);
   }

   public void onActivityCreated(Activity var1, Bundle var2) {
      L.el("Activity生命周期", "onActivityCreated");
      ToolAppManager.getAppManager().addActivity(var1);
   }

   public void onActivityDestroyed(Activity var1) {
      L.el("Activity生命周期", "onActivityDestroyed");
      ToolAppManager.getAppManager().removeActivity(var1);
   }

   public void onActivityPaused(Activity var1) {
      L.el("Activity生命周期", "onActivityPaused");
   }

   public void onActivityResumed(Activity var1) {
      L.el("Activity生命周期", "onActivityResumed");
   }

   public void onActivitySaveInstanceState(Activity var1, Bundle var2) {
      L.el("Activity生命周期", "onActivitySaveInstanceState");
   }

   public void onActivityStarted(Activity var1) {
      L.el("Activity生命周期", "onActivityStarted");
   }

   public void onActivityStopped(Activity var1) {
      L.el("Activity生命周期", "onActivityStopped");
   }

   private static final class HolderClass {
      private static final LifecycleCallback INSTANCE = new LifecycleCallback();
   }
}
