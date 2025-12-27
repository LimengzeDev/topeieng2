package com.tpln.module.planner.model

import java.io.Serializable
import kotlin.jvm.internal.Intrinsics

data class PlannerFinishOneTaskModel(recommendMode: Int?,
      modelCode: String?,
      modelName: String?,
      finishAllModel: Int,
      planId: String?,
      copywritingPrompt: String?
   ) :
   Serializable {
   public final val copywritingPrompt: String?
   public final val finishAllModel: Int
   public final val modelCode: String?
   public final val modelName: String?
   public final val planId: String?
   public final val recommendMode: Int?

   fun PlannerFinishOneTaskModel() {
      this(null, null, null, 0, null, null, 63, null);
   }

   init {
      this.recommendMode = var1;
      this.modelCode = var2;
      this.modelName = var3;
      this.finishAllModel = var4;
      this.planId = var5;
      this.copywritingPrompt = var6;
   }

   public operator fun component1(): Int? {
      return this.recommendMode;
   }

   public operator fun component2(): String? {
      return this.modelCode;
   }

   public operator fun component3(): String? {
      return this.modelName;
   }

   public operator fun component4(): Int {
      return this.finishAllModel;
   }

   public operator fun component5(): String? {
      return this.planId;
   }

   public operator fun component6(): String? {
      return this.copywritingPrompt;
   }

   public fun copy(recommendMode: Int?, modelCode: String?, modelName: String?, finishAllModel: Int, planId: String?, copywritingPrompt: String?): PlannerFinishOneTaskModel {
      return new PlannerFinishOneTaskModel(var1, var2, var3, var4, var5, var6);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is PlannerFinishOneTaskModel) {
         return false;
      } else {
         var1 = var1;
         if (!Intrinsics.b(this.recommendMode, var1.recommendMode)) {
            return false;
         } else if (!Intrinsics.b(this.modelCode, var1.modelCode)) {
            return false;
         } else if (!Intrinsics.b(this.modelName, var1.modelName)) {
            return false;
         } else if (this.finishAllModel != var1.finishAllModel) {
            return false;
         } else if (!Intrinsics.b(this.planId, var1.planId)) {
            return false;
         } else {
            return Intrinsics.b(this.copywritingPrompt, var1.copywritingPrompt);
         }
      }
   }

   public override fun hashCode(): Int {
      var var5: Int = 0;
      var var1: Int;
      if (this.recommendMode == null) {
         var1 = 0;
      } else {
         var1 = this.recommendMode.hashCode();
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
      if (this.planId == null) {
         var4 = 0;
      } else {
         var4 = this.planId.hashCode();
      }

      if (this.copywritingPrompt != null) {
         var5 = this.copywritingPrompt.hashCode();
      }

      return ((((var1 * 31 + var2) * 31 + var3) * 31 + this.finishAllModel) * 31 + var4) * 31 + var5;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("PlannerFinishOneTaskModel(recommendMode=");
      var1.append(this.recommendMode);
      var1.append(", modelCode=");
      var1.append(this.modelCode);
      var1.append(", modelName=");
      var1.append(this.modelName);
      var1.append(", finishAllModel=");
      var1.append(this.finishAllModel);
      var1.append(", planId=");
      var1.append(this.planId);
      var1.append(", copywritingPrompt=");
      var1.append(this.copywritingPrompt);
      var1.append(')');
      return var1.toString();
   }
}
