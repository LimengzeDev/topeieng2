package com.tpln.module.home

import kotlin.jvm.internal.Intrinsics

data class EtiControl(ETI: Int,
   isAudioVisual: Int,
   isAudioVisualPreload: Int,
   isETPWord: Int,
   xsengLog: Int,
   isShowRenew: Int,
   isShowRenewButton: Int,
   isH5Intercept: Int?,
   isDubTimeLimit: Int?,
   dubTimeLimitMult: Int?,
   networkDiagnosis: Int?,
   ffmpegVersion: String?,
   dubMixBgVolume: Float?,
   dubMixFgVolume: Float?
) {
   public final var ETI: Int
      internal set
   public final var dubMixBgVolume: Float?
      internal set
   public final var dubMixFgVolume: Float?
      internal set
   public final var dubTimeLimitMult: Int?
      internal set
   public final var ffmpegVersion: String?
      internal set
   public final var isAudioVisual: Int
      internal set
   public final var isAudioVisualPreload: Int
      internal set
   public final var isDubTimeLimit: Int?
      internal set
   public final var isETPWord: Int
      internal set
   public final var isH5Intercept: Int?
      internal set
   public final var isShowRenew: Int
      internal set
   public final var isShowRenewButton: Int
      internal set
   public final var networkDiagnosis: Int?
      internal set
   public final var xsengLog: Int
      internal set

   init {
      this.ETI = var1;
      this.isAudioVisual = var2;
      this.isAudioVisualPreload = var3;
      this.isETPWord = var4;
      this.xsengLog = var5;
      this.isShowRenew = var6;
      this.isShowRenewButton = var7;
      this.isH5Intercept = var8;
      this.isDubTimeLimit = var9;
      this.dubTimeLimitMult = var10;
      this.networkDiagnosis = var11;
      this.ffmpegVersion = var12;
      this.dubMixBgVolume = var13;
      this.dubMixFgVolume = var14;
   }

   public operator fun component1(): Int {
      return this.ETI;
   }

   public operator fun component10(): Int? {
      return this.dubTimeLimitMult;
   }

   public operator fun component11(): Int? {
      return this.networkDiagnosis;
   }

   public operator fun component12(): String? {
      return this.ffmpegVersion;
   }

   public operator fun component13(): Float? {
      return this.dubMixBgVolume;
   }

   public operator fun component14(): Float? {
      return this.dubMixFgVolume;
   }

   public operator fun component2(): Int {
      return this.isAudioVisual;
   }

   public operator fun component3(): Int {
      return this.isAudioVisualPreload;
   }

   public operator fun component4(): Int {
      return this.isETPWord;
   }

   public operator fun component5(): Int {
      return this.xsengLog;
   }

   public operator fun component6(): Int {
      return this.isShowRenew;
   }

   public operator fun component7(): Int {
      return this.isShowRenewButton;
   }

   public operator fun component8(): Int? {
      return this.isH5Intercept;
   }

   public operator fun component9(): Int? {
      return this.isDubTimeLimit;
   }

   public fun copy(
      ETI: Int,
      isAudioVisual: Int,
      isAudioVisualPreload: Int,
      isETPWord: Int,
      xsengLog: Int,
      isShowRenew: Int,
      isShowRenewButton: Int,
      isH5Intercept: Int?,
      isDubTimeLimit: Int?,
      dubTimeLimitMult: Int?,
      networkDiagnosis: Int?,
      ffmpegVersion: String?,
      dubMixBgVolume: Float?,
      dubMixFgVolume: Float?
   ): EtiControl {
      return new EtiControl(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is EtiControl) {
         return false;
      } else {
         var1 = var1;
         if (this.ETI != var1.ETI) {
            return false;
         } else if (this.isAudioVisual != var1.isAudioVisual) {
            return false;
         } else if (this.isAudioVisualPreload != var1.isAudioVisualPreload) {
            return false;
         } else if (this.isETPWord != var1.isETPWord) {
            return false;
         } else if (this.xsengLog != var1.xsengLog) {
            return false;
         } else if (this.isShowRenew != var1.isShowRenew) {
            return false;
         } else if (this.isShowRenewButton != var1.isShowRenewButton) {
            return false;
         } else if (!Intrinsics.b(this.isH5Intercept, var1.isH5Intercept)) {
            return false;
         } else if (!Intrinsics.b(this.isDubTimeLimit, var1.isDubTimeLimit)) {
            return false;
         } else if (!Intrinsics.b(this.dubTimeLimitMult, var1.dubTimeLimitMult)) {
            return false;
         } else if (!Intrinsics.b(this.networkDiagnosis, var1.networkDiagnosis)) {
            return false;
         } else if (!Intrinsics.b(this.ffmpegVersion, var1.ffmpegVersion)) {
            return false;
         } else if (!Intrinsics.b(this.dubMixBgVolume, var1.dubMixBgVolume)) {
            return false;
         } else {
            return Intrinsics.b(this.dubMixFgVolume, var1.dubMixFgVolume);
         }
      }
   }

   public override fun hashCode(): Int {
      var var7: Int = 0;
      var var1: Int;
      if (this.isH5Intercept == null) {
         var1 = 0;
      } else {
         var1 = this.isH5Intercept.hashCode();
      }

      var var2: Int;
      if (this.isDubTimeLimit == null) {
         var2 = 0;
      } else {
         var2 = this.isDubTimeLimit.hashCode();
      }

      var var3: Int;
      if (this.dubTimeLimitMult == null) {
         var3 = 0;
      } else {
         var3 = this.dubTimeLimitMult.hashCode();
      }

      var var4: Int;
      if (this.networkDiagnosis == null) {
         var4 = 0;
      } else {
         var4 = this.networkDiagnosis.hashCode();
      }

      var var5: Int;
      if (this.ffmpegVersion == null) {
         var5 = 0;
      } else {
         var5 = this.ffmpegVersion.hashCode();
      }

      var var6: Int;
      if (this.dubMixBgVolume == null) {
         var6 = 0;
      } else {
         var6 = this.dubMixBgVolume.hashCode();
      }

      if (this.dubMixFgVolume != null) {
         var7 = this.dubMixFgVolume.hashCode();
      }

      return (
               (
                        (
                                 (
                                          (
                                                   (
                                                            (
                                                                     (
                                                                              (
                                                                                       (
                                                                                                (
                                                                                                         (this.ETI * 31 + this.isAudioVisual) * 31
                                                                                                            + this.isAudioVisualPreload
                                                                                                      )
                                                                                                      * 31
                                                                                                   + this.isETPWord
                                                                                             )
                                                                                             * 31
                                                                                          + this.xsengLog
                                                                                    )
                                                                                    * 31
                                                                                 + this.isShowRenew
                                                                           )
                                                                           * 31
                                                                        + this.isShowRenewButton
                                                                  )
                                                                  * 31
                                                               + var1
                                                         )
                                                         * 31
                                                      + var2
                                                )
                                                * 31
                                             + var3
                                       )
                                       * 31
                                    + var4
                              )
                              * 31
                           + var5
                     )
                     * 31
                  + var6
            )
            * 31
         + var7;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("EtiControl(ETI=");
      var1.append(this.ETI);
      var1.append(", isAudioVisual=");
      var1.append(this.isAudioVisual);
      var1.append(", isAudioVisualPreload=");
      var1.append(this.isAudioVisualPreload);
      var1.append(", isETPWord=");
      var1.append(this.isETPWord);
      var1.append(", xsengLog=");
      var1.append(this.xsengLog);
      var1.append(", isShowRenew=");
      var1.append(this.isShowRenew);
      var1.append(", isShowRenewButton=");
      var1.append(this.isShowRenewButton);
      var1.append(", isH5Intercept=");
      var1.append(this.isH5Intercept);
      var1.append(", isDubTimeLimit=");
      var1.append(this.isDubTimeLimit);
      var1.append(", dubTimeLimitMult=");
      var1.append(this.dubTimeLimitMult);
      var1.append(", networkDiagnosis=");
      var1.append(this.networkDiagnosis);
      var1.append(", ffmpegVersion=");
      var1.append(this.ffmpegVersion);
      var1.append(", dubMixBgVolume=");
      var1.append(this.dubMixBgVolume);
      var1.append(", dubMixFgVolume=");
      var1.append(this.dubMixFgVolume);
      var1.append(')');
      return var1.toString();
   }
}
