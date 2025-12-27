package com.tpln.dub.seg.preload

import java.io.Serializable

data class ResPathNameBean(path: String?, usePreloadRes: Int?) : Serializable {
   public final var path: String?
      internal set
   public final var usePreloadRes: Int?
      internal set

   fun ResPathNameBean() {
   }


   public operator fun component1(): String? {
      return null;
   }

   public operator fun component2(): Int? {
      return null;
   }

   public fun copy(path: String?, usePreloadRes: Int?): ResPathNameBean {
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
