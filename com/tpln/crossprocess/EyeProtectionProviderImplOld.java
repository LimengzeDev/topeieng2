package com.tpln.crossprocess

import android.content.Context
import android.os.IBinder.DeathRecipient
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.core.router.provider.ConnectionCallback
import com.tpln.core.router.provider.IEyeProtectionProvider
import com.tpln.protection.lib.CountDownManager

@Route(path = "/tpprotection/protection")
class EyeProtectionProviderImplOld : IEyeProtectionProvider {
   @JvmStatic
   public java.lang.String CLS = "com.tpln.protection.lib.CountDownService";
   @JvmStatic
   public EyeProtectionProviderImplOld.Companion Companion = new EyeProtectionProviderImplOld.Companion(null);
   @JvmStatic
   public java.lang.String PKG = "com.tpln.protection";
   @JvmStatic
   public java.lang.String TAG = "EyeProtectionProviderImplOld";

   private final val DEFAULT_FLAG: Int
   private final val PROTECTION_FROM: Int
   private final var bindHashCode: Int
   private final var mCallback: ConnectionCallback?
   private final var mConnected: Boolean
   private final val mConnection: <unrepresentable>
   private final var mContext: Context?
   private final var mCountDownManager: CountDownManager?
   private final val mDeathRecipient: DeathRecipient


   private fun isAlive(): Boolean {
      return false;
   }

   public override fun bindService(context: Context, callback: ConnectionCallback?) {
   }

   public open fun init(context: Context?) {
   }

   public override fun show(isShow: Boolean, className: String?) {
   }

   public override fun showDistanceAlert(isShow: Boolean) {
   }

   public override fun unbindService(context: Context) {
   }

   companion object Companion private constructor() {
      public const val CLS: String
      public const val PKG: String
      public const val TAG: String

   }
}
