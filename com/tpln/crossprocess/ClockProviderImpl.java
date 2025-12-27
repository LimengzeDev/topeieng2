package com.tpln.crossprocess

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.IBinder.DeathRecipient
import com.alibaba.android.arouter.facade.annotation.Route
import com.android.deskclock.Callback
import com.android.deskclock.Clock
import com.android.deskclock.provider.Alarm
import com.android.deskclock.provider.Ringtone
import com.tpln.core.router.provider.ConnectionCallback
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.L
import com.tpln.core.utils.PadType
import java.util.ArrayList
import kotlin.jvm.internal.Intrinsics

@Route(path = "/tpprotection/clock/")
class ClockProviderImpl : ClockProvider {
   @JvmStatic
   public java.lang.String CLS = "com.android.deskclock.alarms.ClockService";
   @JvmStatic
   public java.lang.String CLS_EMPTY_ACT = "com.tpln.protection.EmptyActivity";
   @JvmStatic
   public ClockProviderImpl.Companion Companion = new ClockProviderImpl.Companion(null);
   @JvmStatic
   public java.lang.String PKG = "com.tpln.protection";
   @JvmStatic
   public java.lang.String TAG = "ClockProviderImpl";

   private final var bindHashCode: Int
   private final var mCallback: ConnectionCallback?
   private final var mClock: Clock?
   private final var mConnected: Boolean
   private final val mConnection: <unrepresentable>
   private final var mContext: Context?
   private final val mDeathRecipient: <unrepresentable> = new DeathRecipient(this) {
      final ClockProviderImpl this$0;

      {
         this.this$0 = var1;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      public void binderDied() {
         ClockProviderImpl.access$setMConnected$p(this.this$0, false);
         var var1: StringBuilder = new StringBuilder();
         var1.append("ClockProviderImpl--------->binderDied: mContext:");
         var1.append(ClockProviderImpl.access$getMContext$p(this.this$0));
         var1.append("    mClock:");
         var1.append(ClockProviderImpl.access$getMClock$p(this.this$0));
         L.e(var1.toString());

         label43: {
            var var10000: Exception;
            label47: {
               try {
                  var8 = ClockProviderImpl.access$getMClock$p(this.this$0);
               } catch (Exception var7) {
                  var10000 = var7;
                  break label47;
               }

               if (var8 != null) {
                  try {
                     var9 = var8.asBinder();
                  } catch (Exception var6) {
                     var10000 = var6;
                     break label47;
                  }

                  if (var9 != null) {
                     try {
                        var9.unlinkToDeath(this, 0);
                     } catch (Exception var5) {
                        var10000 = var5;
                        break label47;
                     }
                  }
               }

               try {
                  ClockProviderImpl.access$setMClock$p(this.this$0, null);
                  break label43;
               } catch (Exception var4) {
                  var10000 = var4;
               }
            }

            var10000.printStackTrace();
            var1 = new StringBuilder();
            var1.append("ClockProviderImpl--------->binderDied: unlinkToDeath异常");
            var1.append(var10000);
            L.e(var1.toString());
         }

         var var13: Context = ClockProviderImpl.access$getMContext$p(this.this$0);
         if (var13 != null) {
            var var11: ClockProviderImpl = this.this$0;
            var var3: StringBuilder = new StringBuilder();
            var3.append("ClockProviderImpl--------->binderDied: ");
            var3.append(var13);
            var3.append(" 不是空，重新bind一下");
            L.e(var3.toString());
            var11.bind(var13, ClockProviderImpl.access$getMCallback$p(var11));
         } else {
            var var12: ConnectionCallback = ClockProviderImpl.access$getMCallback$p(this.this$0);
            if (var12 != null) {
               var12.onDisConnection();
            }
         }
      }
   }


   @JvmStatic
   fun `bind$lambda-0`(var0: ClockProviderImpl, var1: Context) {
      Intrinsics.g(var0, "this$0");
      Intrinsics.g(var1, "$context");
      var var2: Intent = new Intent();
      var2.setComponent(new ComponentName("com.tpln.protection", "com.android.deskclock.alarms.ClockService"));
      var0.mConnected = var1.bindService(var2, var0.mConnection, 1);
      var0.bindHashCode = var0.mConnection.hashCode();
      var var3: StringBuilder = new StringBuilder();
      var3.append("ClockProviderImpl-------->bind: mConnected=");
      var3.append(var0.mConnected);
      var3.append("   bindHashCode=");
      var3.append(var0.bindHashCode);
      L.d(var3.toString());
   }

   private fun isAlive(): Boolean {
      var var2: Boolean;
      var var4: StringBuilder;
      label36: {
         var4 = new StringBuilder();
         var4.append("ClockProviderImpl-------->isAlive: mConnected:");
         var4.append(this.mConnected);
         var4.append("  mClock:");
         var4.append(this.mClock);
         var4.append("  isBinderAlive:");
         if (this.mClock != null) {
            var var9: IBinder = this.mClock.asBinder();
            if (var9 != null && var9.isBinderAlive()) {
               var2 = true;
               break label36;
            }
         }

         var2 = false;
      }

      var4.append(var2);
      L.d(var4.toString());
      if (this.mConnected && this.mClock != null) {
         var var1: Boolean;
         label26: {
            if (this.mClock != null) {
               var var8: IBinder = this.mClock.asBinder();
               if (var8 != null && var8.isBinderAlive()) {
                  var1 = true;
                  break label26;
               }
            }

            var1 = false;
         }

         if (var1) {
            return true;
         }
      }

      return false;
   }

   @JvmOverloads
   public override fun addAlarm(alarm: Alarm, day: Int) {
      Intrinsics.g(var1, "alarm");
      var var3: StringBuilder = new StringBuilder();
      var3.append("ClockProviderImpl-------->addAlarm: alarm=");
      var3.append(var1);
      var3.append("  day=");
      var3.append(var2);
      L.d(var3.toString());
      if (this.isAlive()) {
         var var10000: Exception;
         label30: {
            try {
               var7 = this.mClock;
            } catch (Exception var5) {
               var10000 = var5;
               break label30;
            }

            if (var7 == null) {
               return;
            }

            try {
               var7.addAlarm(var1, var2);
               return;
            } catch (Exception var4) {
               var10000 = var4;
            }
         }

         var10000.printStackTrace();
         var var6: StringBuilder = new StringBuilder();
         var6.append("ClockProviderImpl-------->addAlarm: ");
         var6.append(this.isAlive());
         var6.append("  e:");
         var6.append(var10000);
         L.e(var6.toString());
      }
   }

   public override fun bind(context: Context, connection: ConnectionCallback?) {
      Intrinsics.g(var1, "context");
      var var3: StringBuilder = new StringBuilder();
      var3.append("ClockProviderImpl-------->bind: context=");
      var3.append(var1);
      var3.append("   mConnected=");
      var3.append(this.mConnected);
      L.d(var3.toString());
      if (!this.mConnected) {
         this.mContext = var1;
         this.mCallback = var2;
         if (AppManagerKt.getDeviceType() != PadType.I3
            && AppManagerKt.getDeviceType() != PadType.I4
            && AppManagerKt.getDeviceType() != PadType.QCH
            && AppManagerKt.getDeviceType() != PadType.P80
            && AppManagerKt.getDeviceType() != PadType.I4IEnglish
            && AppManagerKt.getDeviceType() != PadType.I4IChinese
            && AppManagerKt.getDeviceType() != PadType.I4International) {
            try {
               var var7: Intent = new Intent();
               var7.setComponent(new ComponentName("com.tpln.protection", "com.tpln.protection.EmptyActivity"));
               var7.addFlags(268435456);
               var1.startActivity(var7);
            } catch (Exception var4) {
               var4.printStackTrace();
            }

            new Handler(Looper.getMainLooper()).postDelayed(new a(this, var1), 2000L);
         } else {
            var var6: Intent = new Intent();
            var6.setComponent(new ComponentName("com.tpln.protection", "com.android.deskclock.alarms.ClockService"));
            this.mConnected = var1.bindService(var6, this.mConnection, 1);
            this.bindHashCode = this.mConnection.hashCode();
            var var5: StringBuilder = new StringBuilder();
            var5.append("ClockProviderImpl-------->bind: mConnected=");
            var5.append(this.mConnected);
            var5.append("   bindHashCode=");
            var5.append(this.bindHashCode);
            L.d(var5.toString());
         }
      } else if (var2 != null) {
         var2.onConnection();
      }
   }

   public override fun checkVersion() {
      L.d("ClockProviderImpl-------->checkVersion: ");
      if (this.isAlive()) {
         var var10000: Exception;
         label30: {
            var var1: Clock;
            try {
               var1 = this.mClock;
            } catch (Exception var4) {
               var10000 = var4;
               break label30;
            }

            if (var1 == null) {
               return;
            }

            try {
               var1.checkVersion();
               return;
            } catch (Exception var3) {
               var10000 = var3;
            }
         }

         var10000.printStackTrace();
         var var5: StringBuilder = new StringBuilder();
         var5.append("ClockProviderImpl-------->checkVersion: ");
         var5.append(this.isAlive());
         var5.append("  e:");
         var5.append(var10000);
         L.e(var5.toString());
      }
   }

   public override fun deleteAlarm(id: Long, callback: Callback?) {
      var var4: StringBuilder = new StringBuilder();
      var4.append("ClockProviderImpl-------->deleteAlarm: id=");
      var4.append(var1);
      var4.append("  callback=");
      var4.append(var3);
      L.d(var4.toString());
      if (this.isAlive()) {
         var var10000: Exception;
         label30: {
            try {
               var8 = this.mClock;
            } catch (Exception var6) {
               var10000 = var6;
               break label30;
            }

            if (var8 == null) {
               return;
            }

            try {
               var8.deleteAlarm(var1, var3);
               return;
            } catch (Exception var5) {
               var10000 = var5;
            }
         }

         var10000.printStackTrace();
         var var7: StringBuilder = new StringBuilder();
         var7.append("ClockProviderImpl-------->deleteAlarm: ");
         var7.append(this.isAlive());
         var7.append("  e:");
         var7.append(var10000);
         L.e(var7.toString());
      }
   }

   public override fun deleteAlarmByType(type: Int, callback: Callback?) {
      var var3: StringBuilder = new StringBuilder();
      var3.append("ClockProviderImpl-------->deleteAlarmByType: type=");
      var3.append(var1);
      var3.append("  callback=");
      var3.append(var2);
      L.d(var3.toString());
      if (this.isAlive()) {
         var var10000: Exception;
         label30: {
            try {
               var7 = this.mClock;
            } catch (Exception var5) {
               var10000 = var5;
               break label30;
            }

            if (var7 == null) {
               return;
            }

            try {
               var7.deleteAlarmByType(var1, var2);
               return;
            } catch (Exception var4) {
               var10000 = var4;
            }
         }

         var10000.printStackTrace();
         var var6: StringBuilder = new StringBuilder();
         var6.append("ClockProviderImpl-------->deleteAlarmByType: ");
         var6.append(this.isAlive());
         var6.append("  e:");
         var6.append(var10000);
         L.e(var6.toString());
      }
   }

   public override fun deleteAlarms(callback: Callback?) {
      var var2: StringBuilder = new StringBuilder();
      var2.append("ClockProviderImpl-------->deleteAlarms: ");
      var2.append(var1);
      L.d(var2.toString());
      if (this.isAlive()) {
         var var10000: Exception;
         label30: {
            try {
               var6 = this.mClock;
            } catch (Exception var4) {
               var10000 = var4;
               break label30;
            }

            if (var6 == null) {
               return;
            }

            try {
               var6.deleteAlarms(var1);
               return;
            } catch (Exception var3) {
               var10000 = var3;
            }
         }

         var10000.printStackTrace();
         var2 = new StringBuilder();
         var2.append("ClockProviderImpl-------->deleteAlarms: ");
         var2.append(this.isAlive());
         var2.append("  e:");
         var2.append(var10000);
         L.e(var2.toString());
      }
   }

   public override fun getRingtone(): List<Ringtone> {
      L.d("ClockProviderImpl-------->getRingtone: ");
      if (!this.isAlive()) {
         return new ArrayList<>();
      } else {
         var var1: java.util.List;
         label30: {
            var var10000: Exception;
            label36: {
               var var3: Clock;
               try {
                  var3 = this.mClock;
               } catch (Exception var5) {
                  var10000 = var5;
                  break label36;
               }

               var1 = null;
               if (var3 == null) {
                  break label30;
               }

               try {
                  var1 = var3.getRingtone();
                  break label30;
               } catch (Exception var4) {
                  var10000 = var4;
               }
            }

            var10000.printStackTrace();
            var var6: StringBuilder = new StringBuilder();
            var6.append("ClockProviderImpl-------->getRingtone: ");
            var6.append(this.isAlive());
            var6.append("  e:");
            var6.append(var10000);
            L.e(var6.toString());
            var1 = null;
         }

         var var7: Any = var1;
         if (var1 == null) {
            var7 = new ArrayList();
         }

         return (java.util.List<Ringtone>)var7;
      }
   }

   public override fun ignoreScreenOffShowLearnClockDialog(ignore: Boolean) {
      var var2: StringBuilder = new StringBuilder();
      var2.append("ClockProviderImpl-------->ignoreScreenOffShowLearnClockDialog: ignore=");
      var2.append(var1);
      L.d(var2.toString());
      if (this.isAlive()) {
         var var10000: Exception;
         label30: {
            try {
               var6 = this.mClock;
            } catch (Exception var5) {
               var10000 = var5;
               break label30;
            }

            if (var6 == null) {
               return;
            }

            try {
               var6.ignoreScreenOffShowLearnClockDialog(var1);
               return;
            } catch (Exception var4) {
               var10000 = var4;
            }
         }

         var10000.printStackTrace();
         var var3: StringBuilder = new StringBuilder();
         var3.append("ClockProviderImpl-------->ignoreScreenOffShowLearnClockDialog: ");
         var3.append(this.isAlive());
         var3.append("  e:");
         var3.append(var10000);
         L.e(var3.toString());
      }
   }

   public open fun init(context: Context?) {
   }

   public override fun isLogin(isLogin: Boolean) {
      var var2: StringBuilder = new StringBuilder();
      var2.append("ClockProviderImpl-------->isLogin: ");
      var2.append(var1);
      L.d(var2.toString());
      if (this.isAlive()) {
         var var10000: Exception;
         label30: {
            try {
               var6 = this.mClock;
            } catch (Exception var5) {
               var10000 = var5;
               break label30;
            }

            if (var6 == null) {
               return;
            }

            try {
               var6.isLogin(var1);
               return;
            } catch (Exception var4) {
               var10000 = var4;
            }
         }

         var10000.printStackTrace();
         var2 = new StringBuilder();
         var2.append("ClockProviderImpl-------->isLogin: ");
         var2.append(this.isAlive());
         var2.append("  e:");
         var2.append(var10000);
         L.e(var2.toString());
      }
   }

   public override fun setAppId(appId: String?) {
      var var2: StringBuilder = new StringBuilder();
      var2.append("ClockProviderImpl-------->setAppId: ");
      var2.append(var1);
      L.d(var2.toString());
      if (this.isAlive()) {
         var var10000: Exception;
         label30: {
            try {
               var6 = this.mClock;
            } catch (Exception var4) {
               var10000 = var4;
               break label30;
            }

            if (var6 == null) {
               return;
            }

            try {
               var6.setAppId(var1);
               return;
            } catch (Exception var3) {
               var10000 = var3;
            }
         }

         var10000.printStackTrace();
         var2 = new StringBuilder();
         var2.append("ClockProviderImpl-------->setAppId: ");
         var2.append(this.isAlive());
         var2.append("  e:");
         var2.append(var10000);
         L.e(var2.toString());
      }
   }

   public override fun setImei(imei: String?) {
      var var2: StringBuilder = new StringBuilder();
      var2.append("ClockProviderImpl-------->setImei: ");
      var2.append(var1);
      L.d(var2.toString());
      if (this.isAlive()) {
         var var10000: Exception;
         label30: {
            try {
               var6 = this.mClock;
            } catch (Exception var4) {
               var10000 = var4;
               break label30;
            }

            if (var6 == null) {
               return;
            }

            try {
               var6.setImei(var1);
               return;
            } catch (Exception var3) {
               var10000 = var3;
            }
         }

         var10000.printStackTrace();
         var2 = new StringBuilder();
         var2.append("ClockProviderImpl-------->setImei: ");
         var2.append(this.isAlive());
         var2.append("  e:");
         var2.append(var10000);
         L.e(var2.toString());
      }
   }

   public override fun setSnoozeLength(minute: Int) {
      var var2: StringBuilder = new StringBuilder();
      var2.append("ClockProviderImpl-------->setSnoozeLength: ");
      var2.append(var1);
      L.d(var2.toString());
      if (this.isAlive()) {
         var var10000: Exception;
         label30: {
            try {
               var6 = this.mClock;
            } catch (Exception var5) {
               var10000 = var5;
               break label30;
            }

            if (var6 == null) {
               return;
            }

            try {
               var6.setSnoozeLength(var1);
               return;
            } catch (Exception var4) {
               var10000 = var4;
            }
         }

         var10000.printStackTrace();
         var var3: StringBuilder = new StringBuilder();
         var3.append("ClockProviderImpl-------->setSnoozeLength: ");
         var3.append(this.isAlive());
         var3.append("  e:");
         var3.append(var10000);
         L.e(var3.toString());
      }
   }

   public override fun setToken(token: String?) {
      var var2: StringBuilder = new StringBuilder();
      var2.append("ClockProviderImpl-------->setToken: ");
      var2.append(var1);
      L.d(var2.toString());
      if (this.isAlive()) {
         var var10000: Exception;
         label30: {
            try {
               var6 = this.mClock;
            } catch (Exception var4) {
               var10000 = var4;
               break label30;
            }

            if (var6 == null) {
               return;
            }

            try {
               var6.setToken(var1);
               return;
            } catch (Exception var3) {
               var10000 = var3;
            }
         }

         var10000.printStackTrace();
         var2 = new StringBuilder();
         var2.append("ClockProviderImpl-------->setToken: ");
         var2.append(this.isAlive());
         var2.append("  e:");
         var2.append(var10000);
         L.e(var2.toString());
      }
   }

   public override fun showLearnClockDialog(show: Boolean) {
      var var2: StringBuilder = new StringBuilder();
      var2.append("ClockProviderImpl-------->showLearnClockDialog: show=");
      var2.append(var1);
      L.d(var2.toString());
      if (this.isAlive()) {
         var var10000: Exception;
         label30: {
            try {
               var6 = this.mClock;
            } catch (Exception var5) {
               var10000 = var5;
               break label30;
            }

            if (var6 == null) {
               return;
            }

            try {
               var6.showLearnClockDialog(var1);
               return;
            } catch (Exception var4) {
               var10000 = var4;
            }
         }

         var10000.printStackTrace();
         var var3: StringBuilder = new StringBuilder();
         var3.append("ClockProviderImpl-------->showLearnClockDialog: ");
         var3.append(this.isAlive());
         var3.append("  e:");
         var3.append(var10000);
         L.e(var3.toString());
      }
   }

   public override fun skipAlarm(id: Long) {
      var var3: StringBuilder = new StringBuilder();
      var3.append("ClockProviderImpl-------->skipAlarm: ");
      var3.append(var1);
      L.d(var3.toString());
      if (this.isAlive()) {
         var var10000: Exception;
         label30: {
            try {
               var7 = this.mClock;
            } catch (Exception var6) {
               var10000 = var6;
               break label30;
            }

            if (var7 == null) {
               return;
            }

            try {
               var7.skipAlarm(var1);
               return;
            } catch (Exception var5) {
               var10000 = var5;
            }
         }

         var10000.printStackTrace();
         var3 = new StringBuilder();
         var3.append("ClockProviderImpl-------->skipAlarm: ");
         var3.append(this.isAlive());
         var3.append("  e:");
         var3.append(var10000);
         L.e(var3.toString());
      }
   }

   public override fun startPlayingRingtone(uri: String) {
      Intrinsics.g(var1, "uri");
      var var2: StringBuilder = new StringBuilder();
      var2.append("ClockProviderImpl-------->startPlayingRingtone: ");
      var2.append(var1);
      L.d(var2.toString());
      if (this.isAlive()) {
         var var10000: Exception;
         label30: {
            try {
               var6 = this.mClock;
            } catch (Exception var4) {
               var10000 = var4;
               break label30;
            }

            if (var6 == null) {
               return;
            }

            try {
               var6.startPlayingRingtone(var1);
               return;
            } catch (Exception var3) {
               var10000 = var3;
            }
         }

         var10000.printStackTrace();
         var2 = new StringBuilder();
         var2.append("ClockProviderImpl-------->startPlayingRingtone: ");
         var2.append(this.isAlive());
         var2.append("  e:");
         var2.append(var10000);
         L.e(var2.toString());
      }
   }

   public override fun stopPlayingRingtone() {
      L.d("ClockProviderImpl-------->stopPlayingRingtone: ");
      if (this.isAlive()) {
         var var10000: Exception;
         label30: {
            var var1: Clock;
            try {
               var1 = this.mClock;
            } catch (Exception var4) {
               var10000 = var4;
               break label30;
            }

            if (var1 == null) {
               return;
            }

            try {
               var1.stopPlayingRingtone();
               return;
            } catch (Exception var3) {
               var10000 = var3;
            }
         }

         var10000.printStackTrace();
         var var2: StringBuilder = new StringBuilder();
         var2.append("ClockProviderImpl-------->stopPlayingRingtone: ");
         var2.append(this.isAlive());
         var2.append("  e:");
         var2.append(var10000);
         L.e(var2.toString());
      }
   }

   public override fun unbind() {
      var var2: StringBuilder = new StringBuilder();
      var2.append("ClockProviderImpl-------->unbind: mContext=");
      var2.append(this.mContext);
      var2.append("    mConnected=");
      var2.append(this.mConnected);
      var2.append("    bindHashCode=");
      var var1: Boolean;
      if (this.bindHashCode == this.mConnection.hashCode()) {
         var1 = true;
      } else {
         var1 = false;
      }

      var2.append(var1);
      L.d(var2.toString());
      if (this.mConnected && this.bindHashCode == this.mConnection.hashCode()) {
         if (this.mContext != null) {
            this.mContext.unbindService(this.mConnection);
         }

         if (this.mClock != null) {
            var var5: IBinder = this.mClock.asBinder();
            if (var5 != null) {
               var5.unlinkToDeath(this.mDeathRecipient, 0);
            }
         }

         this.mClock = null;
         this.mConnected = false;
         this.mCallback = null;
         this.mContext = null;
         this.bindHashCode = 0;
      }
   }

   public override fun updateAlarm(alarm: Alarm, day: Int) {
      Intrinsics.g(var1, "alarm");
      var var3: StringBuilder = new StringBuilder();
      var3.append("ClockProviderImpl-------->updateAlarm: alarm=");
      var3.append(var1);
      var3.append("  day=");
      var3.append(var2);
      L.d(var3.toString());
      if (this.isAlive()) {
         var var10000: Exception;
         label30: {
            try {
               var7 = this.mClock;
            } catch (Exception var5) {
               var10000 = var5;
               break label30;
            }

            if (var7 == null) {
               return;
            }

            try {
               var7.updateAlarm(var1, var2);
               return;
            } catch (Exception var4) {
               var10000 = var4;
            }
         }

         var10000.printStackTrace();
         var3 = new StringBuilder();
         var3.append("ClockProviderImpl-------->updateAlarm: ");
         var3.append(this.isAlive());
         var3.append("  e:");
         var3.append(var10000);
         L.e(var3.toString());
      }
   }

   companion object Companion private constructor() {
      public const val CLS: String
      public const val CLS_EMPTY_ACT: String
      public const val PKG: String
      public const val TAG: String

   }
}
