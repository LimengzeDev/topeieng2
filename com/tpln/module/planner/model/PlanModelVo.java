package com.tpln.module.planner.model

import java.io.Serializable
import kotlin.jvm.internal.Intrinsics

data class PlanModelVo(serialNumber: Int?,
      modelCode: String?,
      modelName: String?,
      tcPlanModelDetailList: List<TcPlanModelDetail>?,
      learningRequirements: Int?,
      learningTimes: Int?,
      modelUnit: String?,
      learningDuration: Int?,
      completed: Int?,
      completeState: Int?,
      remark: String?,
      stuLearningTimes: Int?,
      learningMode: Int?,
      stuLearningDuration: Int?
   ) :
   Serializable {
   public final val completeState: Int?
   public final val completed: Int?
   public final val learningDuration: Int?
   public final val learningMode: Int?
   public final val learningRequirements: Int?
   public final val learningTimes: Int?
   public final val modelCode: String?
   public final val modelName: String?
   public final val modelUnit: String?
   public final var remark: String?
      internal set
   public final val serialNumber: Int?
   public final val stuLearningDuration: Int?
   public final val stuLearningTimes: Int?
   public final val tcPlanModelDetailList: List<TcPlanModelDetail>?

   fun PlanModelVo() {
      this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
   }

   init {
      this.serialNumber = var1;
      this.modelCode = var2;
      this.modelName = var3;
      this.tcPlanModelDetailList = var4;
      this.learningRequirements = var5;
      this.learningTimes = var6;
      this.modelUnit = var7;
      this.learningDuration = var8;
      this.completed = var9;
      this.completeState = var10;
      this.remark = var11;
      this.stuLearningTimes = var12;
      this.learningMode = var13;
      this.stuLearningDuration = var14;
   }

   public operator fun component1(): Int? {
      return this.serialNumber;
   }

   public operator fun component10(): Int? {
      return this.completeState;
   }

   public operator fun component11(): String? {
      return this.remark;
   }

   public operator fun component12(): Int? {
      return this.stuLearningTimes;
   }

   public operator fun component13(): Int? {
      return this.learningMode;
   }

   public operator fun component14(): Int? {
      return this.stuLearningDuration;
   }

   public operator fun component2(): String? {
      return this.modelCode;
   }

   public operator fun component3(): String? {
      return this.modelName;
   }

   public operator fun component4(): List<TcPlanModelDetail>? {
      return this.tcPlanModelDetailList;
   }

   public operator fun component5(): Int? {
      return this.learningRequirements;
   }

   public operator fun component6(): Int? {
      return this.learningTimes;
   }

   public operator fun component7(): String? {
      return this.modelUnit;
   }

   public operator fun component8(): Int? {
      return this.learningDuration;
   }

   public operator fun component9(): Int? {
      return this.completed;
   }

   public fun copy(
      serialNumber: Int?,
      modelCode: String?,
      modelName: String?,
      tcPlanModelDetailList: List<TcPlanModelDetail>?,
      learningRequirements: Int?,
      learningTimes: Int?,
      modelUnit: String?,
      learningDuration: Int?,
      completed: Int?,
      completeState: Int?,
      remark: String?,
      stuLearningTimes: Int?,
      learningMode: Int?,
      stuLearningDuration: Int?
   ): PlanModelVo {
      return new PlanModelVo(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is PlanModelVo) {
         return false;
      } else {
         var1 = var1;
         if (!Intrinsics.b(this.serialNumber, var1.serialNumber)) {
            return false;
         } else if (!Intrinsics.b(this.modelCode, var1.modelCode)) {
            return false;
         } else if (!Intrinsics.b(this.modelName, var1.modelName)) {
            return false;
         } else if (!Intrinsics.b(this.tcPlanModelDetailList, var1.tcPlanModelDetailList)) {
            return false;
         } else if (!Intrinsics.b(this.learningRequirements, var1.learningRequirements)) {
            return false;
         } else if (!Intrinsics.b(this.learningTimes, var1.learningTimes)) {
            return false;
         } else if (!Intrinsics.b(this.modelUnit, var1.modelUnit)) {
            return false;
         } else if (!Intrinsics.b(this.learningDuration, var1.learningDuration)) {
            return false;
         } else if (!Intrinsics.b(this.completed, var1.completed)) {
            return false;
         } else if (!Intrinsics.b(this.completeState, var1.completeState)) {
            return false;
         } else if (!Intrinsics.b(this.remark, var1.remark)) {
            return false;
         } else if (!Intrinsics.b(this.stuLearningTimes, var1.stuLearningTimes)) {
            return false;
         } else if (!Intrinsics.b(this.learningMode, var1.learningMode)) {
            return false;
         } else {
            return Intrinsics.b(this.stuLearningDuration, var1.stuLearningDuration);
         }
      }
   }

   public override fun hashCode(): Int {
      var var14: Int = 0;
      var var1: Int;
      if (this.serialNumber == null) {
         var1 = 0;
      } else {
         var1 = this.serialNumber.hashCode();
      }

      var var2: Int;
      if (this.modelCode == null) {
         var2 = 0;
      } else {
         var2 = this.modelCode.hashCode();
      }

      var var3: Int;
      if (this.modelName == null) {
         var3 = 0;
      } else {
         var3 = this.modelName.hashCode();
      }

      var var4: Int;
      if (this.tcPlanModelDetailList == null) {
         var4 = 0;
      } else {
         var4 = this.tcPlanModelDetailList.hashCode();
      }

      var var5: Int;
      if (this.learningRequirements == null) {
         var5 = 0;
      } else {
         var5 = this.learningRequirements.hashCode();
      }

      var var6: Int;
      if (this.learningTimes == null) {
         var6 = 0;
      } else {
         var6 = this.learningTimes.hashCode();
      }

      var var7: Int;
      if (this.modelUnit == null) {
         var7 = 0;
      } else {
         var7 = this.modelUnit.hashCode();
      }

      var var8: Int;
      if (this.learningDuration == null) {
         var8 = 0;
      } else {
         var8 = this.learningDuration.hashCode();
      }

      var var9: Int;
      if (this.completed == null) {
         var9 = 0;
      } else {
         var9 = this.completed.hashCode();
      }

      var var10: Int;
      if (this.completeState == null) {
         var10 = 0;
      } else {
         var10 = this.completeState.hashCode();
      }

      var var11: Int;
      if (this.remark == null) {
         var11 = 0;
      } else {
         var11 = this.remark.hashCode();
      }

      var var12: Int;
      if (this.stuLearningTimes == null) {
         var12 = 0;
      } else {
         var12 = this.stuLearningTimes.hashCode();
      }

      var var13: Int;
      if (this.learningMode == null) {
         var13 = 0;
      } else {
         var13 = this.learningMode.hashCode();
      }

      if (this.stuLearningDuration != null) {
         var14 = this.stuLearningDuration.hashCode();
      }

      return (
               (
                        (
                                 (
                                          ((((((((var1 * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + var6) * 31 + var7) * 31 + var8) * 31 + var9)
                                                * 31
                                             + var10
                                       )
                                       * 31
                                    + var11
                              )
                              * 31
                           + var12
                     )
                     * 31
                  + var13
            )
            * 31
         + var14;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("PlanModelVo(serialNumber=");
      var1.append(this.serialNumber);
      var1.append(", modelCode=");
      var1.append(this.modelCode);
      var1.append(", modelName=");
      var1.append(this.modelName);
      var1.append(", tcPlanModelDetailList=");
      var1.append(this.tcPlanModelDetailList);
      var1.append(", learningRequirements=");
      var1.append(this.learningRequirements);
      var1.append(", learningTimes=");
      var1.append(this.learningTimes);
      var1.append(", modelUnit=");
      var1.append(this.modelUnit);
      var1.append(", learningDuration=");
      var1.append(this.learningDuration);
      var1.append(", completed=");
      var1.append(this.completed);
      var1.append(", completeState=");
      var1.append(this.completeState);
      var1.append(", remark=");
      var1.append(this.remark);
      var1.append(", stuLearningTimes=");
      var1.append(this.stuLearningTimes);
      var1.append(", learningMode=");
      var1.append(this.learningMode);
      var1.append(", stuLearningDuration=");
      var1.append(this.stuLearningDuration);
      var1.append(')');
      return var1.toString();
   }
}
