package com.tpln.preload

import java.io.Serializable

data class LowDiskSpaceInfo(packageName: String?, freeSpace: String?) : Serializable {
   public final var freeSpace: String?
      internal set
   public final var packageName: String?
      internal set

   fun LowDiskSpaceInfo() {
   }


   public operator fun component1(): String? {
      return null;
   }

   public operator fun component2(): String? {
      return null;
   }

   public fun copy(packageName: String?, freeSpace: String?): LowDiskSpaceInfo {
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
