package com.tpln.crossprocess

import android.content.Context
import com.alibaba.android.arouter.facade.template.IProvider
import com.android.deskclock.Callback
import com.android.deskclock.provider.Alarm
import com.android.deskclock.provider.Ringtone
import com.tpln.core.router.provider.ConnectionCallback

interface ClockProvider : IProvider {
   public abstract fun addAlarm(alarm: Alarm, day: Int) {
   }

   public abstract fun bind(context: Context, connection: ConnectionCallback?) {
   }

   public abstract fun checkVersion() {
   }

   public abstract fun deleteAlarm(id: Long, callback: Callback?) {
   }

   public abstract fun deleteAlarmByType(type: Int, callback: Callback?) {
   }

   public abstract fun deleteAlarms(callback: Callback?) {
   }

   public abstract fun getRingtone(): List<Ringtone> {
   }

   public abstract fun ignoreScreenOffShowLearnClockDialog(ignore: Boolean) {
   }

   public abstract fun isLogin(isLogin: Boolean) {
   }

   public abstract fun setAppId(appId: String?) {
   }

   public abstract fun setImei(imei: String?) {
   }

   public abstract fun setSnoozeLength(minute: Int) {
   }

   public abstract fun setToken(token: String?) {
   }

   public abstract fun showLearnClockDialog(show: Boolean) {
   }

   public abstract fun skipAlarm(id: Long) {
   }

   public abstract fun startPlayingRingtone(uri: String) {
   }

   public abstract fun stopPlayingRingtone() {
   }

   public abstract fun unbind() {
   }

   public abstract fun updateAlarm(alarm: Alarm, day: Int) {
   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
   }
}
