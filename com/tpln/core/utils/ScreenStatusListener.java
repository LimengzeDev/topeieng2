package com.tpln.core.utils

import android.app.Application
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull

class ScreenStatusListener(onScreenOn: () -> Unit, onScreenOff: () -> Unit, onScreenPresent: () -> Unit) {
   private final val mScreenStatusFilter: IntentFilter
      private final get() {
         return this.mScreenStatusFilter$delegate.getValue() as IntentFilter;
      }

   private final val mScreenStatusReceiver: BroadcastReceiver

   fun ScreenStatusListener() {
      this(null, null, null, 7, null);
   }

   init {
      Intrinsics.g(var1, "onScreenOn");
      Intrinsics.g(var2, "onScreenOff");
      Intrinsics.g(var3, "onScreenPresent");
      super();
      this.mScreenStatusFilter$delegate = LazyKt.b(<unrepresentable>.INSTANCE);
      this.mScreenStatusReceiver = new BroadcastReceiver(var1, var2, var3) {
         final Function0<Unit> $onScreenOff;
         final Function0<Unit> $onScreenOn;
         final Function0<Unit> $onScreenPresent;

         {
            this.$onScreenOn = var1;
            this.$onScreenOff = var2;
            this.$onScreenPresent = var3;
         }

         public void onReceive(@NotNull Context var1, @NotNull Intent var2) {
            Intrinsics.g(var1, "context");
            Intrinsics.g(var2, "intent");
            var var4: java.lang.String = var2.getAction();
            if (var4 != null) {
               var var3: Int = var4.hashCode();
               if (var3 != -2128145023) {
                  if (var3 != -1454123155) {
                     if (var3 == 823795052 && var4.equals("android.intent.action.USER_PRESENT")) {
                        this.$onScreenPresent.invoke();
                     }
                  } else if (var4.equals("android.intent.action.SCREEN_ON")) {
                     this.$onScreenOn.invoke();
                  }
               } else if (var4.equals("android.intent.action.SCREEN_OFF")) {
                  this.$onScreenOff.invoke();
               }
            }
         }
      };
   }

   public fun startListener() {
      var var1: Application = AppManagerKt.getApplication();
      if (var1 != null) {
         var1.registerReceiver(this.mScreenStatusReceiver, this.getMScreenStatusFilter());
      }
   }

   public fun stopListener() {
      var var1: Application = AppManagerKt.getApplication();
      if (var1 != null) {
         var1.unregisterReceiver(this.mScreenStatusReceiver);
      }
   }
}
