package com.tpln.dub.seg.preload

import java.io.Serializable

data class NodeName(needCallback: Int, nodeName: String) : Serializable {
   public final val needCallback: Int
   public final val nodeName: String


   public operator fun component1(): Int {
      return 0;
   }

   public operator fun component2(): String {
      return null;
   }

   public fun copy(needCallback: Int, nodeName: String): NodeName {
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
