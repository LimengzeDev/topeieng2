package com.tpln.netty

import android.text.TextUtils
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppManagerKt
import com.tpln.netty.util.NetUti

internal object TpNettyConstants private constructor() {
   @JvmStatic
   public TpNettyConstants INSTANCE = new TpNettyConstants();

   public final val Authorization: String = "e1411b046e6d4e438e5fb83c49c5900a"
   public final val BaseUrlDev: String = "https://dev-nettycloud-api.tpln.work/"
   public final val BaseUrlOnline: String = "https://nettycloud-api.tope365.com/"
   public final val BaseUrlQa: String = "https://qa-nettycloud-api.tope365.com/"
   public final val BaseUrlSeaOnline: String = "https://nettycloud-api.engkk.com/"
   public final val BaseUrlSeaQa: String = "https://qa-nettycloud-api.engkk.com/"
   public final var RegistrationCode: String?
      internal set
   public final var currentAppId: String = ""
      public final get() {
         var var1: Boolean;
         if (currentAppId.length() == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return if (var1) NetUti.INSTANCE.getAppId() else currentAppId;
      }

      internal set
   public final var currentChannel: String = ""
      public final get() {
         var var1: Boolean;
         if (currentChannel.length() == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            var var3: java.lang.String = AppManagerKt.getMetaDataByString("CHANNEL");
            var var2: java.lang.String = var3;
            if (TextUtils.isEmpty(var3)) {
               var2 = AppManagerKt.getMetaDataByString("CHANNALID");
            }

            return var2;
         } else {
            return currentChannel;
         }
      }

      internal set
   public final val currentProductPower: String
      public final get() {
         return TPSKV.INSTANCE.getProductType();
      }


}
