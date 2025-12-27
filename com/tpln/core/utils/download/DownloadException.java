package com.tpln.core.utils.download

import kotlin.jvm.internal.Intrinsics

class DownloadException(message: String) : Exception {
   init {
      Intrinsics.g(var1, "message");
      super(var1);
   }
}
