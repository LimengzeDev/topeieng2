package com.tpln.dub.seg.preload

import java.io.Serializable

data class DownloadResourceList(isAllResReady: Int, resourceInfo: MutableList<ResourceInfo>) : Serializable {
   public final val isAllResReady: Int
   public final var resourceInfo: MutableList<ResourceInfo>
      internal set


   public operator fun component1(): Int {
      return 0;
   }

   public operator fun component2(): MutableList<ResourceInfo> {
      return null;
   }

   public fun copy(isAllResReady: Int, resourceInfo: MutableList<ResourceInfo>): DownloadResourceList {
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
