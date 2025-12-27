package com.tpln.dub.match.bean

import java.io.Serializable

data class DubAchievementInfo(gender: Int?, items: MutableList<DubAchievementIconsMode>?, achievementList: MutableList<String?>?) : Serializable {
   public final val achievementList: MutableList<String?>?
   public final val gender: Int?
   public final val items: MutableList<DubAchievementIconsMode>?


   public operator fun component1(): Int? {
      return null;
   }

   public operator fun component2(): MutableList<DubAchievementIconsMode>? {
      return null;
   }

   public operator fun component3(): MutableList<String?>? {
      return null;
   }

   public fun copy(gender: Int?, items: MutableList<DubAchievementIconsMode>?, achievementList: MutableList<String?>?): DubAchievementInfo {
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
