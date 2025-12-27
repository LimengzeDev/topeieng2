package com.tpln.core.bean

class VersionAndZipBean {
   private final var games: List<com.tpln.core.bean.VersionAndZipBean.GamesBean?>?


   public fun getGames(): List<com.tpln.core.bean.VersionAndZipBean.GamesBean?>? {
      return null;
   }

   public fun setGames(games: List<com.tpln.core.bean.VersionAndZipBean.GamesBean?>?) {
   }

   class GamesBean {
      public final var gameurl: String?
         internal set
      public final var version: Int
         internal set
      public final var zipurl: String?
         internal set

   }
}
