package com.tpln.core.router.provider

import androidx.appcompat.app.AppCompatActivity
import com.alibaba.android.arouter.facade.template.IProvider

interface HabitClockProvider : IProvider {
   public abstract fun asyncHabit() {
   }

   public abstract fun checkShow(): Boolean {
   }

   public abstract fun createViewModel(activity: AppCompatActivity, isHome: Boolean) {
   }

   public abstract fun isHwChannel(): Boolean {
   }

   public abstract fun logout(callback: (Boolean) -> Unit) {
   }

   public abstract fun refreshConfig() {
   }

   public abstract fun setHabitClockInitSwitchCallback(block: () -> Unit) {
   }

   public abstract fun setHwChannel(isHwChannel: Boolean) {
   }

   public abstract fun setSchool(isSchool: Boolean) {
   }

   public abstract fun showGuide(activity: AppCompatActivity) {
   }

   public abstract fun updateClock() {
   }
}
