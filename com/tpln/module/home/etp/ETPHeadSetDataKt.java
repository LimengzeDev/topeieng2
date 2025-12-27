package com.tpln.module.home.etp

import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppManagerKt
import com.tpln.module.exts.TpskvSpExtKt
import com.tpln.module.home.HomeViewModel
import kotlin.jvm.internal.Intrinsics

@JvmSynthetic
fun `access$saveEtpHeadSet`(var0: ETPHeadSetData) {
   saveEtpHeadSet(var0);
}

public fun getEtpHeadSet(viewMode: HomeViewModel) {
   Intrinsics.g(var0, "viewMode");
   if (!AppManagerKt.isInternationChannel()) {
      var0.getEtpHeadsetConfig(<unrepresentable>.INSTANCE);
   }
}

private fun saveEtpHeadSet(headSet: ETPHeadSetData?) {
   if (var0 != null) {
      var var2: TPSKV = TPSKV.INSTANCE;
      var var3: Int = var0.getHeadphoneStatus();
      var var1: Boolean = true;
      if (var3 == null || var3 != 1) {
         var1 = false;
      }

      TpskvSpExtKt.setETPHeadsetListenSwitch(var2, var1);
      var var5: java.lang.Float = var0.getHeadphoneVolume();
      if (var5 != null) {
         TpskvSpExtKt.setETPHeadsetVolume(var2, var5.floatValue());
      }

      var var4: java.lang.Float = var0.getSpeakerVolume();
      if (var4 != null) {
         TpskvSpExtKt.setETPSpeakerVolume(var2, var4.floatValue());
      }
   }
}

