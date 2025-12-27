package com.tpln.core.router

class Game {
   @JvmStatic
   public Game.Companion Companion = new Game.Companion(null);
   @JvmStatic
   public java.lang.String GAME_FLASH_CARD = "/cocosSk/flashCard";
   @JvmStatic
   public java.lang.String GAME_FLASH_CARD_NAME = "闪卡游戏";
   @JvmStatic
   public java.lang.String GAME_PUSH_BOOK_WORD = "/cocosBw/pushBookWord";
   @JvmStatic
   public java.lang.String GAME_PUSH_BOOK_WORD_NAME = "识字寻宝游戏";


   companion object Companion private constructor() {
      public const val GAME_FLASH_CARD: String
      public const val GAME_FLASH_CARD_NAME: String
      public const val GAME_PUSH_BOOK_WORD: String
      public const val GAME_PUSH_BOOK_WORD_NAME: String

   }
}
