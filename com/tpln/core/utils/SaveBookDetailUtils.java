package com.tpln.core.utils

import android.app.Activity
import java.util.ArrayList

object SaveBookDetailUtils private constructor() {
   @JvmStatic
   public SaveBookDetailUtils INSTANCE = new SaveBookDetailUtils();

   public final val mList: MutableList<Activity>? = new ArrayList()


   public fun addActivity(mActivity: Activity) {
   }

   public fun closeAllActivities() {
   }

   public fun removeActivity(activity: Activity) {
   }
}
