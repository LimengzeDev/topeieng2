package com.tpln.dub.match.bean

import java.io.Serializable

data class DubAchievementIconsMode(id: String?,
      name: String?,
      describe: String?,
      unlockType: Int?,
      unlockCondition: String?,
      icon: String?,
      type: Int?,
      awardId: String?,
      sort: String?,
      gender: Int?,
      iconResId: Int?
   ) :
   Serializable {
   public final val awardId: String?
   public final val describe: String?
   public final val gender: Int?
   public final val icon: String?
   public final var iconResId: Int?
      internal set
   public final val id: String?
   public final val name: String?
   public final val sort: String?
   public final val type: Int?
   public final val unlockCondition: String?
   public final val unlockType: Int?


   public operator fun component1(): String? {
      return null;
   }

   public operator fun component10(): Int? {
      return null;
   }

   public operator fun component11(): Int? {
      return null;
   }

   public operator fun component2(): String? {
      return null;
   }

   public operator fun component3(): String? {
      return null;
   }

   public operator fun component4(): Int? {
      return null;
   }

   public operator fun component5(): String? {
      return null;
   }

   public operator fun component6(): String? {
      return null;
   }

   public operator fun component7(): Int? {
      return null;
   }

   public operator fun component8(): String? {
      return null;
   }

   public operator fun component9(): String? {
      return null;
   }

   public fun copy(
      id: String?,
      name: String?,
      describe: String?,
      unlockType: Int?,
      unlockCondition: String?,
      icon: String?,
      type: Int?,
      awardId: String?,
      sort: String?,
      gender: Int?,
      iconResId: Int?
   ): DubAchievementIconsMode {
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
