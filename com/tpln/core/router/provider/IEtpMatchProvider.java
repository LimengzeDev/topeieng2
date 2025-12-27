package com.tpln.core.router.provider

import android.app.Activity
import com.alibaba.android.arouter.facade.template.IProvider

interface IEtpMatchProvider : IProvider {
   public abstract fun openRace(gameUrl: String, serviceId: String) {
   }

   public abstract fun openTalentShowH5Voice(activity: Activity, url: String, title: String) {
   }

   public abstract fun openVideo(activity: Activity, isFrom: String, url: String, title: String) {
   }

   public abstract fun switchVideo(): Boolean {
   }

   public abstract fun toDubBook(activity: Activity) {
   }

   public abstract fun toDubMain(activity: Activity) {
   }

   public abstract fun toDubOtherMain(activity: Activity) {
   }

   public abstract fun toDubVideo(activity: Activity) {
   }
}
