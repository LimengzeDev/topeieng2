package com.tpln.dailystory.model

data class ThumbDownType(type: Int, result: StoryZanOrCaiModel?) {
   public final val result: StoryZanOrCaiModel?
   public final val type: Int


   public operator fun component1(): Int {
      return 0;
   }

   public operator fun component2(): StoryZanOrCaiModel? {
      return null;
   }

   public fun copy(type: Int, result: StoryZanOrCaiModel?): ThumbDownType {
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
