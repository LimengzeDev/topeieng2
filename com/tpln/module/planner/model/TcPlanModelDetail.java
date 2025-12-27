package com.tpln.module.planner.model

import java.io.Serializable
import kotlin.jvm.internal.Intrinsics

data class TcPlanModelDetail(serialNumber: Int?, resourceName: String?, resourceId: Long?, learningTimes: Int?, searchLabel: String?, stuLearningTimes: Int?) :
   Serializable {
   public final val learningTimes: Int?
   public final val resourceId: Long?
   public final val resourceName: String?
   public final val searchLabel: String?
   public final val serialNumber: Int?
   public final val stuLearningTimes: Int?

   fun TcPlanModelDetail() {
      this(null, null, null, null, null, null, 63, null);
   }

   init {
      this.serialNumber = var1;
      this.resourceName = var2;
      this.resourceId = var3;
      this.learningTimes = var4;
      this.searchLabel = var5;
      this.stuLearningTimes = var6;
   }

   public operator fun component1(): Int? {
      return this.serialNumber;
   }

   public operator fun component2(): String? {
      return this.resourceName;
   }

   public operator fun component3(): Long? {
      return this.resourceId;
   }

   public operator fun component4(): Int? {
      return this.learningTimes;
   }

   public operator fun component5(): String? {
      return this.searchLabel;
   }

   public operator fun component6(): Int? {
      return this.stuLearningTimes;
   }

   public fun copy(serialNumber: Int?, resourceName: String?, resourceId: Long?, learningTimes: Int?, searchLabel: String?, stuLearningTimes: Int?): TcPlanModelDetail {
      return new TcPlanModelDetail(var1, var2, var3, var4, var5, var6);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is TcPlanModelDetail) {
         return false;
      } else {
         var1 = var1;
         if (!Intrinsics.b(this.serialNumber, var1.serialNumber)) {
            return false;
         } else if (!Intrinsics.b(this.resourceName, var1.resourceName)) {
            return false;
         } else if (!Intrinsics.b(this.resourceId, var1.resourceId)) {
            return false;
         } else if (!Intrinsics.b(this.learningTimes, var1.learningTimes)) {
            return false;
         } else if (!Intrinsics.b(this.searchLabel, var1.searchLabel)) {
            return false;
         } else {
            return Intrinsics.b(this.stuLearningTimes, var1.stuLearningTimes);
         }
      }
   }

   public override fun hashCode(): Int {
      var var6: Int = 0;
      var var1: Int;
      if (this.serialNumber == null) {
         var1 = 0;
      } else {
         var1 = this.serialNumber.hashCode();
      }

      var var2: Int;
      if (this.resourceName == null) {
         var2 = 0;
      } else {
         var2 = this.resourceName.hashCode();
      }

      var var3: Int;
      if (this.resourceId == null) {
         var3 = 0;
      } else {
         var3 = this.resourceId.hashCode();
      }

      var var4: Int;
      if (this.learningTimes == null) {
         var4 = 0;
      } else {
         var4 = this.learningTimes.hashCode();
      }

      var var5: Int;
      if (this.searchLabel == null) {
         var5 = 0;
      } else {
         var5 = this.searchLabel.hashCode();
      }

      if (this.stuLearningTimes != null) {
         var6 = this.stuLearningTimes.hashCode();
      }

      return ((((var1 * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + var6;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("TcPlanModelDetail(serialNumber=");
      var1.append(this.serialNumber);
      var1.append(", resourceName=");
      var1.append(this.resourceName);
      var1.append(", resourceId=");
      var1.append(this.resourceId);
      var1.append(", learningTimes=");
      var1.append(this.learningTimes);
      var1.append(", searchLabel=");
      var1.append(this.searchLabel);
      var1.append(", stuLearningTimes=");
      var1.append(this.stuLearningTimes);
      var1.append(')');
      return var1.toString();
   }
}
