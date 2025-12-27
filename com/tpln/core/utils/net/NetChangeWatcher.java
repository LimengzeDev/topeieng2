package com.tpln.core.utils.net

import android.app.Application
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.net.ConnectivityManager
import android.net.NetworkInfo.State
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.L
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull

class NetChangeWatcher {
   private final var isInterceptFirstChange: Boolean
   private final var isRegister: Boolean
   private final var mNetChangeListener: NetChangeListener?
   private final val mNetIntentFilter: IntentFilter = new IntentFilter()
   private final val mReceiver: BroadcastReceiver = new BroadcastReceiver(this) {
      @NotNull
      private NetChangeWatcher.NetType netType;
      final NetChangeWatcher this$0;

      {
         this.this$0 = var1;
         this.netType = var1.new NetType(var1);
      }

      @NotNull
      public final NetChangeWatcher.NetType getNetType() {
         return this.netType;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      public void onReceive(@NotNull Context var1, @NotNull Intent var2) {
         Intrinsics.g(var1, "context");
         Intrinsics.g(var2, "intent");

         var var10000: Exception;
         label187: {
            try {
               var25 = var1.getSystemService("connectivity");
            } catch (Exception var24) {
               var10000 = var24;
               break label187;
            }

            label184:
            if (var25 != null) {
               var var3: ConnectivityManager;
               try {
                  var3 = var25 as ConnectivityManager;
                  var35 = State.UNKNOWN;
                  var26 = var3.getNetworkInfo(1);
               } catch (Exception var23) {
                  var10000 = var23;
                  break label184;
               }

               var var27: State;
               if (var26 != null) {
                  try {
                     var27 = var26.getState();
                     Intrinsics.f(var27, "state");
                  } catch (Exception var22) {
                     var10000 = var22;
                     break label184;
                  }
               } else {
                  var27 = var35;
               }

               try {
                  var36 = var3.getNetworkInfo(0);
               } catch (Exception var21) {
                  var10000 = var21;
                  break label184;
               }

               if (var36 != null) {
                  try {
                     var35 = var36.getState();
                     Intrinsics.f(var35, "state");
                  } catch (Exception var20) {
                     var10000 = var20;
                     break label184;
                  }
               }

               try {
                  var37 = State.CONNECTED;
               } catch (Exception var19) {
                  var10000 = var19;
                  break label184;
               }

               if (var37 === var27) {
                  try {
                     this.netType.setCurrentStatus(this.netType.getWifi());
                  } catch (Exception var18) {
                     var10000 = var18;
                     break label184;
                  }
               } else if (var37 === var35) {
                  try {
                     this.netType.setCurrentStatus(this.netType.getMobile());
                  } catch (Exception var17) {
                     var10000 = var17;
                     break label184;
                  }
               } else {
                  try {
                     this.netType.setCurrentStatus(this.netType.getDisconnection());
                  } catch (Exception var16) {
                     var10000 = var16;
                     break label184;
                  }
               }

               try {
                  var41 = State.CONNECTED;
               } catch (Exception var15) {
                  var10000 = var15;
                  break label184;
               }

               label152:
               if (var41 != var27 && var41 === var35) {
                  try {
                     L.dl("VideoNetWatchdog", "onWifiTo4G()");
                     if (!this.netType.isChange()) {
                        return;
                     }

                     var31 = NetChangeWatcher.access$getMNetChangeListener$p(this.this$0);
                  } catch (Exception var14) {
                     var10000 = var14;
                     break label152;
                  }

                  if (var31 != null) {
                     try {
                        var31.connected();
                     } catch (Exception var13) {
                        var10000 = var13;
                        break label152;
                     }
                  }

                  try {
                     var32 = NetChangeWatcher.access$getMNetChangeListener$p(this.this$0);
                  } catch (Exception var12) {
                     var10000 = var12;
                     break label152;
                  }

                  if (var32 == null) {
                     return;
                  }

                  try {
                     var32.wifiToMobile();
                     return;
                  } catch (Exception var9) {
                     var10000 = var9;
                  }
               } else {
                  label138:
                  if (var41 === var27 && var41 != var35) {
                     try {
                        L.dl("VideoNetWatchdog", "on4GToWifi()");
                        if (!this.netType.isChange()) {
                           return;
                        }

                        var29 = NetChangeWatcher.access$getMNetChangeListener$p(this.this$0);
                     } catch (Exception var8) {
                        var10000 = var8;
                        break label138;
                     }

                     if (var29 != null) {
                        try {
                           var29.connected();
                        } catch (Exception var7) {
                           var10000 = var7;
                           break label138;
                        }
                     }

                     try {
                        var30 = NetChangeWatcher.access$getMNetChangeListener$p(this.this$0);
                     } catch (Exception var6) {
                        var10000 = var6;
                        break label138;
                     }

                     if (var30 == null) {
                        return;
                     }

                     try {
                        var30.mobileToWifi();
                        return;
                     } catch (Exception var5) {
                        var10000 = var5;
                     }
                  } else {
                     label196: {
                        if (var41 === var27 || var41 === var35) {
                           return;
                        }

                        try {
                           L.dl("VideoNetWatchdog", "onNetDisconnected()");
                           if (!this.netType.isChange()) {
                              return;
                           }

                           var28 = NetChangeWatcher.access$getMNetChangeListener$p(this.this$0);
                        } catch (Exception var11) {
                           var10000 = var11;
                           break label196;
                        }

                        if (var28 == null) {
                           return;
                        }

                        try {
                           var28.disconnected();
                           return;
                        } catch (Exception var10) {
                           var10000 = var10;
                        }
                     }
                  }
               }
            } else {
               try {
                  throw new NullPointerException("null cannot be cast to non-null type android.net.ConnectivityManager");
               } catch (Exception var4) {
                  var10000 = var4;
               }
            }
         }

         var10000.printStackTrace();
      }

      public final void setNetType(@NotNull NetChangeWatcher.NetType var1) {
         Intrinsics.g(var1, "<set-?>");
         this.netType = var1;
      }
   }


   public fun stopWatcher() {
      if (this.isRegister) {
         var var1: Application = AppManagerKt.getApplication();
         if (var1 != null) {
            var1.unregisterReceiver(this.mReceiver);
         }
      }
   }

   public fun watcher(netChangeListener: NetChangeListener) {
      Intrinsics.g(var1, "netChangeListener");
      this.watcher(var1, false);
   }

   public fun watcher(netChangeListener: NetChangeListener, isInterceptFirst: Boolean) {
      Intrinsics.g(var1, "netChangeListener");
      this.mNetChangeListener = var1;
      this.isInterceptFirstChange = var2;
      this.mNetIntentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
      var var3: Application = AppManagerKt.getApplication();
      if (var3 != null) {
         var3.registerReceiver(this.mReceiver, this.mNetIntentFilter);
      }

      this.isRegister = true;
   }

   internal inner class NetType {
      NetChangeWatcher this$0;

      public final var currentStatus: Int
         internal final set(value) {
            if (var1 != this.currentStatus && this.currentStatus != 0) {
               this.isChange = true;
            }

            this.currentStatus = var1;
         }

      public final val disconnection: Int
      private final var isChange: Boolean
      public final val mobile: Int
      public final val wifi: Int


      public fun isChange(): Boolean {
         var var1: Boolean;
         if (NetChangeWatcher.access$isInterceptFirstChange$p(this.this$0) && !this.isChange) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }
   }
}
