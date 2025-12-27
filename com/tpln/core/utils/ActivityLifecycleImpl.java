package com.tpln.core.utils

import android.app.Activity
import android.app.Application.ActivityLifecycleCallbacks
import android.os.Bundle

class ActivityLifecycleImpl : ActivityLifecycleCallbacks {
   private fun setTopActivity(activity: Activity) {
   }

   public open fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) {
   }

   public open fun onActivityDestroyed(activity: Activity) {
   }

   public open fun onActivityPaused(activity: Activity) {
   }

   public open fun onActivityResumed(activity: Activity) {
   }

   public open fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) {
   }

   public open fun onActivityStarted(activity: Activity) {
   }

   public open fun onActivityStopped(activity: Activity) {
   }
}
