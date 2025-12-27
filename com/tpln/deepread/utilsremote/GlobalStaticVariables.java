package com.tpln.deepread.utilsremote

object GlobalStaticVariables private constructor() {
   @JvmStatic
   public GlobalStaticVariables INSTANCE = new GlobalStaticVariables();

   public final var i4LatestVersion: Boolean
      internal set
   public final var isBiaoZhun: Boolean
      internal set
   public final var isChuangerxin: Boolean
      internal set
   public final val isFrench: Boolean
   public final var isI3: Boolean
      internal set
   public final var isSchool: Boolean
      internal set
   public final var isShowCeshiTag: Int
      internal set
   public final var isTCL: Boolean
      internal set
   public final var isTCLHw: Boolean
      internal set
   public final var isTCLHwEng: Boolean
      internal set
   public final var isTCLTest: Boolean
      internal set
   public final var isTeachTaskId: Int
      internal set
   public final var isTest: Boolean
      internal set
   public final val isTestCode: Boolean
   public final var isToPeiyin: Boolean
      internal set
   public final var preViewisTag: Int
      internal set

   @JvmStatic
   fun {
      var var3: AppConstant = AppConstant.INSTANCE;
      var var1: Boolean;
      if (AppConstant.INSTANCE.isTest() == 13) {
         var1 = true;
      } else {
         var1 = false;
      }

      isFrench = var1;
      if (var3.isTest() == 3) {
         var1 = true;
      } else {
         var1 = false;
      }

      isTestCode = var1;
   }

}
