package com.tpln.crossprocess

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.IBinder
import android.os.IBinder.DeathRecipient
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.core.router.provider.ConnectionCallback
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.L
import com.tpln.protection.lib.CountDownManager
import com.tpln.protection.lib.CountDownManager.Stub
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.Nullable

@Route(path = "/tpprotection/protection")
class EyeProtectionProviderImpl : EyeProtectionProvider {
   @JvmStatic
   public java.lang.String CLS = "com.tpln.protection.lib.CountDownService";
   @JvmStatic
   public EyeProtectionProviderImpl.Companion Companion = new EyeProtectionProviderImpl.Companion(null);
   @JvmStatic
   public java.lang.String PKG = "com.tpln.protection";
   @JvmStatic
   public java.lang.String TAG = "EyeProtectionProviderImpl";

   private final val DEFAULT_FLAG: Int
   private final var PROTECTION_FROM: Int = 2
   private final var bindHashCode: Int
   private final var mCallback: ConnectionCallback?
   private final var mConnected: Boolean
   private final val mConnection: <unrepresentable> =
      new ServiceConnection(this) {
         final EyeProtectionProviderImpl this$0;

         {
            this.this$0 = var1;
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         public void onServiceConnected(@Nullable ComponentName var1, @Nullable IBinder var2) {
            EyeProtectionProviderImpl.access$setMConnected$p(this.this$0, true);
            EyeProtectionProviderImpl.access$setMCountDownManager$p(this.this$0, Stub.asInterface(var2));
            var var11: StringBuilder = new StringBuilder();
            var11.append("EyeProtectionProviderImpl-------->onServiceConnected:  回调服务绑定成功   name=");
            var11.append(var1);
            L.d(var11.toString());

            label37: {
               var var10000: Exception;
               label41: {
                  try {
                     var6 = EyeProtectionProviderImpl.access$getMCountDownManager$p(this.this$0);
                  } catch (Exception var5) {
                     var10000 = var5;
                     break label41;
                  }

                  if (var6 == null) {
                     break label37;
                  }

                  try {
                     var7 = var6.asBinder();
                  } catch (Exception var4) {
                     var10000 = var4;
                     break label41;
                  }

                  if (var7 == null) {
                     break label37;
                  }

                  try {
                     var7.linkToDeath(
                        EyeProtectionProviderImpl.access$getMDeathRecipient$p(this.this$0), EyeProtectionProviderImpl.access$getDEFAULT_FLAG$p(this.this$0)
                     );
                     break label37;
                  } catch (Exception var3) {
                     var10000 = var3;
                  }
               }

               var10000.printStackTrace();
            }

            var var9: StringBuilder = new StringBuilder();
            var9.append("EyeProtectionProviderImpl-------->onServiceConnected:  回调服务绑定成功   mCallback=");
            var9.append(EyeProtectionProviderImpl.access$getMCallback$p(this.this$0));
            L.d(var9.toString());
            var var10: ConnectionCallback = EyeProtectionProviderImpl.access$getMCallback$p(this.this$0);
            if (var10 != null) {
               var10.onConnection();
            }
         }

         public void onServiceDisconnected(@Nullable ComponentName var1) {
            L.d("EyeProtectionProviderImpl-------->onServiceDisconnected:  mConnected置空");
            EyeProtectionProviderImpl.access$setMConnected$p(this.this$0, false);
            var var2: ConnectionCallback = EyeProtectionProviderImpl.access$getMCallback$p(this.this$0);
            if (var2 != null) {
               var2.onDisConnection();
            }
         }
      }
      private final var mContext: Context?
   private final var mCountDownManager: CountDownManager?
   private final val mDeathRecipient: DeathRecipient = new DeathRecipient(this) {
      final EyeProtectionProviderImpl this$0;

      {
         this.this$0 = var1;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      public void binderDied() {
         EyeProtectionProviderImpl.access$setMConnected$p(this.this$0, false);

         label45: {
            var var10000: Exception;
            label49: {
               var var1: CountDownManager;
               try {
                  var1 = EyeProtectionProviderImpl.access$getMCountDownManager$p(this.this$0);
               } catch (Exception var6) {
                  var10000 = var6;
                  break label49;
               }

               if (var1 != null) {
                  try {
                     var7 = var1.asBinder();
                  } catch (Exception var5) {
                     var10000 = var5;
                     break label49;
                  }

                  if (var7 != null) {
                     try {
                        var7.unlinkToDeath(this, EyeProtectionProviderImpl.access$getDEFAULT_FLAG$p(this.this$0));
                     } catch (Exception var4) {
                        var10000 = var4;
                        break label49;
                     }
                  }
               }

               try {
                  EyeProtectionProviderImpl.access$setMCountDownManager$p(this.this$0, null);
                  break label45;
               } catch (Exception var3) {
                  var10000 = var3;
               }
            }

            var var8: StringBuilder = new StringBuilder();
            var8.append("EyeProtectionProviderImpl--------->binderDied: unlinkToDeath异常");
            var8.append(var10000);
            L.e(var8.toString());
         }

         if (EyeProtectionProviderImpl.access$getMContext$p(this.this$0) == null) {
            var var9: ConnectionCallback = EyeProtectionProviderImpl.access$getMCallback$p(this.this$0);
            if (var9 != null) {
               var9.onDisConnection();
            }
         } else {
            var var11: Context = EyeProtectionProviderImpl.access$getMContext$p(this.this$0);
            if (var11 != null) {
               this.this$0.bindService(var11, EyeProtectionProviderImpl.access$getMCallback$p(this.this$0));
            }
         }
      }
   }


   private fun isAlive(): Boolean {
      var var2: Boolean;
      var var4: StringBuilder;
      label36: {
         var4 = new StringBuilder();
         var4.append("EyeProtectionProviderImpl-------->isAlive: mConnected:");
         var4.append(this.mConnected);
         var4.append("  mCountDownManager:");
         var4.append(this.mCountDownManager);
         var4.append("  isBinderAlive:");
         if (this.mCountDownManager != null) {
            var var9: IBinder = this.mCountDownManager.asBinder();
            if (var9 != null && var9.isBinderAlive()) {
               var2 = true;
               break label36;
            }
         }

         var2 = false;
      }

      var4.append(var2);
      L.d(var4.toString());
      if (this.mConnected && this.mCountDownManager != null) {
         var var1: Boolean;
         label26: {
            if (this.mCountDownManager != null) {
               var var8: IBinder = this.mCountDownManager.asBinder();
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

   public override fun bindService(context: Context?, callback: ConnectionCallback?) {
      var var3: StringBuilder = new StringBuilder();
      var3.append("EyeProtectionProviderImpl--------->bindService: 调用了绑定服务    ");
      var3.append(this.mConnected);
      L.d(var3.toString());
      if (!this.mConnected && var1 != null) {
         this.mContext = var1;
         this.mCallback = var2;
         var var4: Intent = new Intent();
         var4.setComponent(new ComponentName("com.tpln.protection", "com.tpln.protection.lib.CountDownService"));
         this.mConnected = var1.bindService(var4, this.mConnection, 1);
         this.bindHashCode = this.mConnection.hashCode();
      } else if (var2 != null) {
         var2.onConnection();
      }
   }

   public open fun init(context: Context?) {
   }

   public override fun setFrom(from: Int) {
      var var2: StringBuilder = new StringBuilder();
      var2.append("EyeProtectionProviderImpl-------->setFrom:  from=");
      var2.append(var1);
      L.d(var2.toString());
      if (this.isAlive()) {
         var var10000: Exception;
         label27: {
            try {
               var6 = this.mCountDownManager;
            } catch (Exception var5) {
               var10000 = var5;
               break label27;
            }

            if (var6 == null) {
               return;
            }

            try {
               var6.setFrom(var1);
               return;
            } catch (Exception var4) {
               var10000 = var4;
            }
         }

         var10000.printStackTrace();
         var2 = new StringBuilder();
         var2.append("EyeProtectionProviderImpl-------->setFrom: ");
         var2.append(this.isAlive());
         var2.append("  e:");
         var2.append(var10000);
         L.e(var2.toString());
      }
   }

   public override fun setToken(token: String) {
      Intrinsics.g(var1, "token");
      var var2: StringBuilder = new StringBuilder();
      var2.append("EyeProtectionProviderImpl-------->setToken:  token=");
      var2.append(var1);
      L.d(var2.toString());
      if (this.isAlive()) {
         var var10000: Exception;
         label27: {
            try {
               var6 = this.mCountDownManager;
            } catch (Exception var4) {
               var10000 = var4;
               break label27;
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
         var var5: StringBuilder = new StringBuilder();
         var5.append("EyeProtectionProviderImpl-------->setToken: ");
         var5.append(this.isAlive());
         var5.append("  e:");
         var5.append(var10000);
         L.e(var5.toString());
      }
   }

   public override fun show(isShow: Boolean) {
      var var2: StringBuilder = new StringBuilder();
      var2.append("EyeProtectionProviderImpl-------->show:  isShow=");
      var2.append(var1);
      L.d(var2.toString());
      if (this.isAlive()) {
         label27: {
            var var10000: Exception;
            label31: {
               try {
                  var2 = new StringBuilder();
                  var2.append("EyeProtectionProviderImpl-------->show: mCountDownManager=");
                  var2.append(this.mCountDownManager);
                  var2.append("  isShow=");
                  var2.append(var1);
                  L.d(var2.toString());
                  var7 = this.mCountDownManager;
               } catch (Exception var5) {
                  var10000 = var5;
                  break label31;
               }

               if (var7 == null) {
                  break label27;
               }

               try {
                  var7.show(var1);
                  break label27;
               } catch (Exception var4) {
                  var10000 = var4;
               }
            }

            var10000.printStackTrace();
            var var3: StringBuilder = new StringBuilder();
            var3.append("EyeProtectionProviderImpl-------->show: ");
            var3.append(this.isAlive());
            var3.append("  e:");
            var3.append(var10000);
            L.e(var3.toString());
         }

         if (AppManagerKt.getDebugConfig()) {
            var2 = new StringBuilder();
            var2.append("当前页面是否为可中断页面：");
            var2.append(var1);
            var2.append(' ');
            L.d(var2.toString());
         }
      }
   }

   public override fun showDistanceAlert(isShow: Boolean) {
      var var2: StringBuilder = new StringBuilder();
      var2.append("EyeProtectionProviderImpl-------->showDistanceAlert:  isShow=");
      var2.append(var1);
      L.d(var2.toString());
      if (this.isAlive()) {
         var var10000: Exception;
         label27: {
            try {
               var6 = this.mCountDownManager;
            } catch (Exception var5) {
               var10000 = var5;
               break label27;
            }

            if (var6 == null) {
               return;
            }

            try {
               var6.showDistanceAlert(var1);
               return;
            } catch (Exception var4) {
               var10000 = var4;
            }
         }

         var10000.printStackTrace();
         var var3: StringBuilder = new StringBuilder();
         var3.append("EyeProtectionProviderImpl-------->showDistanceAlert: ");
         var3.append(this.isAlive());
         var3.append("  e:");
         var3.append(var10000);
         L.e(var3.toString());
      }
   }

   public override fun showEyeProtectionTime(show: Boolean) {
      var var2: StringBuilder = new StringBuilder();
      var2.append("EyeProtectionProviderImpl-------->showEyeProtectionTime:  isShow=");
      var2.append(var1);
      L.d(var2.toString());
      if (this.isAlive()) {
         var var10000: Exception;
         label27: {
            try {
               var6 = this.mCountDownManager;
            } catch (Exception var5) {
               var10000 = var5;
               break label27;
            }

            if (var6 == null) {
               return;
            }

            try {
               var6.showEyeProtectionTime(var1);
               return;
            } catch (Exception var4) {
               var10000 = var4;
            }
         }

         var10000.printStackTrace();
         var2 = new StringBuilder();
         var2.append("EyeProtectionProviderImpl-------->showEyeProtectionTime: ");
         var2.append(this.isAlive());
         var2.append("  e:");
         var2.append(var10000);
         L.e(var2.toString());
      }
   }

   public override fun unbindService() {
      var var2: StringBuilder = new StringBuilder();
      var2.append("EyeProtectionProviderImpl-------->unbind: mContext=");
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

         if (this.mCountDownManager != null) {
            var var5: IBinder = this.mCountDownManager.asBinder();
            if (var5 != null) {
               var5.unlinkToDeath(this.mDeathRecipient, 0);
            }
         }

         this.mCountDownManager = null;
         this.mConnected = false;
         this.mCallback = null;
         this.mContext = null;
         this.bindHashCode = 0;
      }
   }

   companion object Companion private constructor() {
      public const val CLS: String
      public const val PKG: String
      public const val TAG: String

   }
}
