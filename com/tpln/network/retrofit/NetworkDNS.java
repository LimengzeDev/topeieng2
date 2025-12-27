package com.tpln.network.retrofit

import java.io.Serializable

data class NetworkDNS(localIp: String, ldns: String, ipOperator: String, ipProvince: String, dnsOperator: String, dnsProvince: String) : Serializable {
   public final val dnsOperator: String
   public final val dnsProvince: String
   public final val ipOperator: String
   public final val ipProvince: String
   public final val ldns: String
   public final val localIp: String


   public operator fun component1(): String {
      return null;
   }

   public operator fun component2(): String {
      return null;
   }

   public operator fun component3(): String {
      return null;
   }

   public operator fun component4(): String {
      return null;
   }

   public operator fun component5(): String {
      return null;
   }

   public operator fun component6(): String {
      return null;
   }

   public fun copy(localIp: String, ldns: String, ipOperator: String, ipProvince: String, dnsOperator: String, dnsProvince: String): NetworkDNS {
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
