package com.tpln.dailystory.model

data class StoryFavoriteModel(isFavorite: Int) {
   public final val isFavorite: Int


   public operator fun component1(): Int {
      return 0;
   }

   public fun copy(isFavorite: Int): StoryFavoriteModel {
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
