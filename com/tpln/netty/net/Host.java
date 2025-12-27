package com.tpln.netty.net

import java.io.Serializable
import kotlin.jvm.internal.Intrinsics

data class Host(domain: String?,
      ip: String?,
      id: String?,
      clusterId: String?,
      extranetIp: String?,
      port: String?,
      serverStatus: String?,
      lastBootTime: String?,
      lastHeartBeatTime: String?,
      serverConnectCount: String?,
      clientConnectCount: String?,
      bootTimes: String?,
      connectionCount: String?
   ) :
   Serializable {
   public final var bootTimes: String?
      internal set
   public final var clientConnectCount: String?
      internal set
   public final var clusterId: String?
      internal set
   public final var connectionCount: String?
      internal set
   public final val domain: String?
   public final var extranetIp: String?
      internal set
   public final var id: String?
      internal set
   public final val ip: String?
   public final var lastBootTime: String?
      internal set
   public final var lastHeartBeatTime: String?
      internal set
   public final var port: String?
      internal set
   public final var serverConnectCount: String?
      internal set
   public final var serverStatus: String?
      internal set

   init {
      this.domain = var1;
      this.ip = var2;
      this.id = var3;
      this.clusterId = var4;
      this.extranetIp = var5;
      this.port = var6;
      this.serverStatus = var7;
      this.lastBootTime = var8;
      this.lastHeartBeatTime = var9;
      this.serverConnectCount = var10;
      this.clientConnectCount = var11;
      this.bootTimes = var12;
      this.connectionCount = var13;
   }

   public operator fun component1(): String? {
      return this.domain;
   }

   public operator fun component10(): String? {
      return this.serverConnectCount;
   }

   public operator fun component11(): String? {
      return this.clientConnectCount;
   }

   public operator fun component12(): String? {
      return this.bootTimes;
   }

   public operator fun component13(): String? {
      return this.connectionCount;
   }

   public operator fun component2(): String? {
      return this.ip;
   }

   public operator fun component3(): String? {
      return this.id;
   }

   public operator fun component4(): String? {
      return this.clusterId;
   }

   public operator fun component5(): String? {
      return this.extranetIp;
   }

   public operator fun component6(): String? {
      return this.port;
   }

   public operator fun component7(): String? {
      return this.serverStatus;
   }

   public operator fun component8(): String? {
      return this.lastBootTime;
   }

   public operator fun component9(): String? {
      return this.lastHeartBeatTime;
   }

   public fun copy(
      domain: String?,
      ip: String?,
      id: String?,
      clusterId: String?,
      extranetIp: String?,
      port: String?,
      serverStatus: String?,
      lastBootTime: String?,
      lastHeartBeatTime: String?,
      serverConnectCount: String?,
      clientConnectCount: String?,
      bootTimes: String?,
      connectionCount: String?
   ): Host {
      return new Host(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is Host) {
         return false;
      } else {
         var1 = var1;
         if (!Intrinsics.b(this.domain, var1.domain)) {
            return false;
         } else if (!Intrinsics.b(this.ip, var1.ip)) {
            return false;
         } else if (!Intrinsics.b(this.id, var1.id)) {
            return false;
         } else if (!Intrinsics.b(this.clusterId, var1.clusterId)) {
            return false;
         } else if (!Intrinsics.b(this.extranetIp, var1.extranetIp)) {
            return false;
         } else if (!Intrinsics.b(this.port, var1.port)) {
            return false;
         } else if (!Intrinsics.b(this.serverStatus, var1.serverStatus)) {
            return false;
         } else if (!Intrinsics.b(this.lastBootTime, var1.lastBootTime)) {
            return false;
         } else if (!Intrinsics.b(this.lastHeartBeatTime, var1.lastHeartBeatTime)) {
            return false;
         } else if (!Intrinsics.b(this.serverConnectCount, var1.serverConnectCount)) {
            return false;
         } else if (!Intrinsics.b(this.clientConnectCount, var1.clientConnectCount)) {
            return false;
         } else if (!Intrinsics.b(this.bootTimes, var1.bootTimes)) {
            return false;
         } else {
            return Intrinsics.b(this.connectionCount, var1.connectionCount);
         }
      }
   }

   public override fun hashCode(): Int {
      var var13: Int = 0;
      var var1: Int;
      if (this.domain == null) {
         var1 = 0;
      } else {
         var1 = this.domain.hashCode();
      }

      var var2: Int;
      if (this.ip == null) {
         var2 = 0;
      } else {
         var2 = this.ip.hashCode();
      }

      var var3: Int;
      if (this.id == null) {
         var3 = 0;
      } else {
         var3 = this.id.hashCode();
      }

      var var4: Int;
      if (this.clusterId == null) {
         var4 = 0;
      } else {
         var4 = this.clusterId.hashCode();
      }

      var var5: Int;
      if (this.extranetIp == null) {
         var5 = 0;
      } else {
         var5 = this.extranetIp.hashCode();
      }

      var var6: Int;
      if (this.port == null) {
         var6 = 0;
      } else {
         var6 = this.port.hashCode();
      }

      var var7: Int;
      if (this.serverStatus == null) {
         var7 = 0;
      } else {
         var7 = this.serverStatus.hashCode();
      }

      var var8: Int;
      if (this.lastBootTime == null) {
         var8 = 0;
      } else {
         var8 = this.lastBootTime.hashCode();
      }

      var var9: Int;
      if (this.lastHeartBeatTime == null) {
         var9 = 0;
      } else {
         var9 = this.lastHeartBeatTime.hashCode();
      }

      var var10: Int;
      if (this.serverConnectCount == null) {
         var10 = 0;
      } else {
         var10 = this.serverConnectCount.hashCode();
      }

      var var11: Int;
      if (this.clientConnectCount == null) {
         var11 = 0;
      } else {
         var11 = this.clientConnectCount.hashCode();
      }

      var var12: Int;
      if (this.bootTimes == null) {
         var12 = 0;
      } else {
         var12 = this.bootTimes.hashCode();
      }

      if (this.connectionCount != null) {
         var13 = this.connectionCount.hashCode();
      }

      return (
               (
                        (((((((((var1 * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + var6) * 31 + var7) * 31 + var8) * 31 + var9) * 31 + var10)
                              * 31
                           + var11
                     )
                     * 31
                  + var12
            )
            * 31
         + var13;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("Host(domain=");
      var1.append(this.domain);
      var1.append(", ip=");
      var1.append(this.ip);
      var1.append(", id=");
      var1.append(this.id);
      var1.append(", clusterId=");
      var1.append(this.clusterId);
      var1.append(", extranetIp=");
      var1.append(this.extranetIp);
      var1.append(", port=");
      var1.append(this.port);
      var1.append(", serverStatus=");
      var1.append(this.serverStatus);
      var1.append(", lastBootTime=");
      var1.append(this.lastBootTime);
      var1.append(", lastHeartBeatTime=");
      var1.append(this.lastHeartBeatTime);
      var1.append(", serverConnectCount=");
      var1.append(this.serverConnectCount);
      var1.append(", clientConnectCount=");
      var1.append(this.clientConnectCount);
      var1.append(", bootTimes=");
      var1.append(this.bootTimes);
      var1.append(", connectionCount=");
      var1.append(this.connectionCount);
      var1.append(')');
      return var1.toString();
   }
}
