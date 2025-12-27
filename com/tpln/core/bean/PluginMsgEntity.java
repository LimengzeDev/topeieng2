package com.tpln.core.bean

import com.tpln.core.utils.LDBus
import kotlin.jvm.internal.Intrinsics

class PluginMsgEntity(key: String, params: String) {
   public final val key: String
   public final val params: String

   init {
      Intrinsics.g(var1, "key");
      Intrinsics.g(var2, "params");
      super();
      this.key = var1;
      this.params = var2;
   }

   private fun sendHostEvent() {
      LDBus.INSTANCE.sendSpecial(this.key, this);
   }
}
