package com.tpln.module.jacoco

import com.tpln.core.base.constants.ConstantsKt
import com.tpln.core.utils.AppManagerKt

object JacocoHelper private constructor() {
   @JvmStatic
   public JacocoHelper INSTANCE = new JacocoHelper();

   public final val DEFAULT_COVERAGE_FILE_PATH: String
   private const val TAG: String = "JacocoHelper"

   @JvmStatic
   fun {
      var var0: StringBuilder = new StringBuilder();
      var0.append(ConstantsKt.getEnvPath());
      var0.append('/');
      var0.append(AppManagerKt.getAppPackageName());
      var0.append("/coverage.ec");
      DEFAULT_COVERAGE_FILE_PATH = var0.toString();
   }


   public fun generateEcFile(isNew: Boolean) {
   }
}
