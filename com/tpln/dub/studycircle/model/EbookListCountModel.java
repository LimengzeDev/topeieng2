package com.tpln.dub.studycircle.model

import java.io.Serializable

class EbookListCountModel : Serializable {
   public final var ebookFavoriteNum: Int
      internal set
   public final var ebookPublishNum: Int
      internal set
   public final var ebookUnpublishNum: Int
      internal set
   public final var oralFavoriteNum: Int
      internal set
   public final var oralPublishNum: Int
      internal set
   public final var oralUnpublishNum: Int
      internal set
   public final var segmentFavoriteNum: Int
      internal set
   public final var segmentPublishNum: Int
      internal set
   public final var segmentUnpublishNum: Int
      internal set


   public fun getBookWorkCount(): Int {
      return 0;
   }

   public fun getFavCount(): Int {
      return 0;
   }

   public fun getSegWorkCount(): Int {
      return 0;
   }

   public fun getVideoWorkCount(): Int {
      return 0;
   }

   public fun getWorkCount(): Int {
      return 0;
   }
}
