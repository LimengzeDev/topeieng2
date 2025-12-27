package com.tpln.dub.seg.preload

import java.io.Serializable

data class ConvertPartInfo(audioVisualEpisodeId: Long?, resources: MutableList<ResBean>?) : Serializable {
   public final val audioVisualEpisodeId: Long?
   public final var resources: MutableList<ResBean>?
      internal set

   fun ConvertPartInfo() {
   }


   public operator fun component1(): Long? {
      return null;
   }

   public operator fun component2(): MutableList<ResBean>? {
      return null;
   }

   public fun copy(audioVisualEpisodeId: Long?, resources: MutableList<ResBean>?): ConvertPartInfo {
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
