package com.tpln.core.utils

import java.io.File
import java.io.FilenameFilter
import kotlin.jvm.internal.Intrinsics

class DeleteFileFilter(isPrefix: Boolean, mRegEx: String) : FilenameFilter {
   private final val isPrefix: Boolean
   private final val mRegEx: String

   init {
      Intrinsics.g(var2, "mRegEx");
      super();
      this.isPrefix = var1;
      this.mRegEx = var2;
   }

   public override fun accept(file: File, s: String): Boolean {
      Intrinsics.g(var1, "file");
      Intrinsics.g(var2, "s");
      var var3: Boolean;
      if (this.isPrefix) {
         var3 = StringsKt.K(var2, this.mRegEx, false, 2, null);
      } else {
         var3 = StringsKt.t(var2, this.mRegEx, false, 2, null);
      }

      return var3;
   }
}
