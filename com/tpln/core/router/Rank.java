package com.tpln.core.router

class Rank {
   @JvmStatic
   public Rank.Companion Companion = new Rank.Companion(null);
   @JvmStatic
   public java.lang.String influencerank_activity = "/tprank/influencerank_activity";
   @JvmStatic
   public java.lang.String rank_activity = "/tprank/main";
   @JvmStatic
   public java.lang.String rank_rank_activity = "/tprank/rank";
   @JvmStatic
   public java.lang.String readrank_activity = "/tprank/readrank_activity";
   @JvmStatic
   public java.lang.String studydaysrank_activity = "/tprank/studydaysrank_activity";


   companion object Companion private constructor() {
      public const val influencerank_activity: String
      public const val rank_activity: String
      public const val rank_rank_activity: String
      public const val readrank_activity: String
      public const val studydaysrank_activity: String

   }
}
