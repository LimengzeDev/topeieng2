package com.tpln.core.base.widget.bottom

data class BottomViewBuilder(text: String,
   defaultResId: Int,
   pressResId: Int,
   defaultTextColorResId: Int,
   pressTextColorResId: Int,
   defaultResUrl: String?,
   pressResUrl: String?
) {
   public final var defaultResId: Int
      internal set
   public final var defaultResUrl: String?
      internal set
   public final var defaultTextColorResId: Int
      internal set
   public final var pressResId: Int
      internal set
   public final var pressResUrl: String?
      internal set
   public final var pressTextColorResId: Int
      internal set
   public final var text: String
      internal set


   public operator fun component1(): String {
      return null;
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

   public operator fun component5(): Int {
      return 0;
   }

   public operator fun component6(): String? {
      return null;
   }

   public operator fun component7(): String? {
      return null;
   }

   public fun copy(
      text: String,
      defaultResId: Int,
      pressResId: Int,
      defaultTextColorResId: Int,
      pressTextColorResId: Int,
      defaultResUrl: String?,
      pressResUrl: String?
   ): BottomViewBuilder {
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
