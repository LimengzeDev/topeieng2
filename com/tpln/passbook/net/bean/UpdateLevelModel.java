package com.tpln.passbook.net.bean

import java.io.Serializable

data class UpdateLevelModel(isNeedReviewSkill: Int?, isCloseSkill: Int?, pmIsNeedReviewSkill: Int?, pmIsCloseSkill: Int?, resultCode: Int?) : Serializable {
   public final var isCloseSkill: Int?
      internal set
   public final var isNeedReviewSkill: Int?
      internal set
   public final var pmIsCloseSkill: Int?
      internal set
   public final var pmIsNeedReviewSkill: Int?
      internal set
   public final var resultCode: Int?
      internal set


   public operator fun component1(): Int? {
      return null;
   }

   public operator fun component2(): Int? {
      return null;
   }

   public operator fun component3(): Int? {
      return null;
   }

   public operator fun component4(): Int? {
      return null;
   }

   public operator fun component5(): Int? {
      return null;
   }

   public fun copy(isNeedReviewSkill: Int?, isCloseSkill: Int?, pmIsNeedReviewSkill: Int?, pmIsCloseSkill: Int?, resultCode: Int?): UpdateLevelModel {
      return null;
   }

   public override operator fun equals(other: Any?): Boolean {
      return false;
   }

   public override fun hashCode(): Int {
      return 0;
   }

   public override fun toString(): String {
      return null;
   }
}
