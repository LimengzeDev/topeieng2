package com.tpln.core.router.provider

import com.alibaba.android.arouter.facade.template.IProvider

interface StatisticService : IProvider {
   public abstract fun clearLocalPushInfo() {
   }

   public abstract fun countPlusOne(type: Int, uid: String) {
   }

   public abstract fun endTime(type: Int, uid: String) {
   }

   public abstract fun isElseNeedGoHome(type: Int, uid: String): Boolean {
   }

   public abstract fun isNeedToGoHome(type: Int, uid: String): Boolean {
   }

   public abstract fun isTimeAllowToGoHome(type: Int, uid: String): Boolean {
   }

   public abstract fun plannerCountPlusOne(type: Int) {
   }

   public abstract fun startTime(type: Int, uid: String?) {
   }
}
