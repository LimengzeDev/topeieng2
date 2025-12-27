package com.tpln.network.retrofit

import java.io.Serializable

data class NetworkDNSModel(retCode: Int, description: String, content: NetworkDNS) : Serializable {
   public final val content: NetworkDNS
   public final val description: String
   public final val retCode: Int


   public operator fun component1(): Int {
      return 0;
   }

   public operator fun component2(): String {
      return null;
   }

   public operator fun component3(): NetworkDNS {
      return null;
   }

   public fun copy(retCode: Int, description: String, content: NetworkDNS): NetworkDNSModel {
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
