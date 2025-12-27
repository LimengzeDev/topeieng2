package com.tpln.dailystory.model

import java.io.Serializable

data class StoryZanOrCaiModel(isThumbUp: Int, status: Int, isThumbDown: Int, thumbUpNum: Int) : Serializable {
   public final val isThumbDown: Int
   public final val isThumbUp: Int
   public final val status: Int
   public final val thumbUpNum: Int

   fun StoryZanOrCaiModel() {
   }


   public operator fun component1(): Int {
      return 0;
   }

   public operator fun component2(): Int {
      return 0;
   }

   public operator fun component3(): Int {
      return 0;
   }

   public operator fun component4(): Int {
      return 0;
   }

   public fun copy(isThumbUp: Int, status: Int, isThumbDown: Int, thumbUpNum: Int): StoryZanOrCaiModel {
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
