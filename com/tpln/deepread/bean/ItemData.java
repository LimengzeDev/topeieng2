package com.tpln.deepread.bean

class ItemData {
   @JvmStatic
   public int BLOCK_NORMAL = -1;
   @JvmStatic
   public int BLOCK_SELECTING = -2;
   @JvmStatic
   public ItemData.Companion Companion = new ItemData.Companion(null);

   public final var color: Int
      internal set
   public final var content: String?
      internal set
   public final var imageUrl: String?
      internal set
   public final var lastSelect: Int
      internal set
   public final var status: Int
      internal set


   companion object Companion private constructor() {
      public const val BLOCK_NORMAL: Int
      public const val BLOCK_SELECTING: Int

   }
}
