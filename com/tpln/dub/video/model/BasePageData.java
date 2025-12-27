package com.tpln.dub.video.model

import java.io.Serializable

open class BasePageData : Serializable {
   public final var current: String?
      internal set
   public final var hitCount: Boolean
      internal set
   public final var orders: List<String?>?
      internal set
   public final var pages: String?
      internal set
   public final var searchCount: Boolean
      internal set
   public final var size: String?
      internal set
   public final var total: Int
      internal set

}
