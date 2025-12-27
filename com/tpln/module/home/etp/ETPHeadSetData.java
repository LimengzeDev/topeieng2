package com.tpln.module.home.etp

import kotlin.jvm.internal.Intrinsics

data class ETPHeadSetData(headphoneStatus: Int?, headphoneVolume: Float?, speakerVolume: Float?) {
   public final val headphoneStatus: Int?
   public final val headphoneVolume: Float?
   public final val speakerVolume: Float?

   init {
      this.headphoneStatus = var1;
      this.headphoneVolume = var2;
      this.speakerVolume = var3;
   }

   public operator fun component1(): Int? {
      return this.headphoneStatus;
   }

   public operator fun component2(): Float? {
      return this.headphoneVolume;
   }

   public operator fun component3(): Float? {
      return this.speakerVolume;
   }

   public fun copy(headphoneStatus: Int?, headphoneVolume: Float?, speakerVolume: Float?): ETPHeadSetData {
      return new ETPHeadSetData(var1, var2, var3);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is ETPHeadSetData) {
         return false;
      } else {
         var1 = var1;
         if (!Intrinsics.b(this.headphoneStatus, var1.headphoneStatus)) {
            return false;
         } else if (!Intrinsics.b(this.headphoneVolume, var1.headphoneVolume)) {
            return false;
         } else {
            return Intrinsics.b(this.speakerVolume, var1.speakerVolume);
         }
      }
   }

   public override fun hashCode(): Int {
      var var3: Int = 0;
      var var1: Int;
      if (this.headphoneStatus == null) {
         var1 = 0;
      } else {
         var1 = this.headphoneStatus.hashCode();
      }

      var var2: Int;
      if (this.headphoneVolume == null) {
         var2 = 0;
      } else {
         var2 = this.headphoneVolume.hashCode();
      }

      if (this.speakerVolume != null) {
         var3 = this.speakerVolume.hashCode();
      }

      return (var1 * 31 + var2) * 31 + var3;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("ETPHeadSetData(headphoneStatus=");
      var1.append(this.headphoneStatus);
      var1.append(", headphoneVolume=");
      var1.append(this.headphoneVolume);
      var1.append(", speakerVolume=");
      var1.append(this.speakerVolume);
      var1.append(')');
      return var1.toString();
   }
}
