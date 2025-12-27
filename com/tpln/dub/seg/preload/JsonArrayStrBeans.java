package com.tpln.dub.seg.preload

import java.io.Serializable

data class JsonArrayStrBeans(audioVisualEpisodeId: Long?, nodeNames: List<NodeName>?) : Serializable {
   public final val audioVisualEpisodeId: Long?
   public final val nodeNames: List<NodeName>?

   fun JsonArrayStrBeans() {
   }


   public operator fun component1(): Long? {
      return null;
   }

   public operator fun component2(): List<NodeName>? {
      return null;
   }

   public fun copy(audioVisualEpisodeId: Long?, nodeNames: List<NodeName>?): JsonArrayStrBeans {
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
