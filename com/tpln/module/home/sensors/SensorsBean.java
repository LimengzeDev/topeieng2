package com.tpln.module.home.sensors

import kotlin.jvm.internal.Intrinsics

data class SensorsBean(businessName: String, trackCode: String, privateReqBody: Map<String, Any?>, privateMap: Map<String, Any?>, isUnmergeResponse: Boolean?) {
   public final val businessName: String
   public final val isUnmergeResponse: Boolean?
   public final val privateMap: Map<String, Any?>
   public final val privateReqBody: Map<String, Any?>
   public final val trackCode: String

   init {
      Intrinsics.g(var1, "businessName");
      Intrinsics.g(var2, "trackCode");
      Intrinsics.g(var3, "privateReqBody");
      Intrinsics.g(var4, "privateMap");
      super();
      this.businessName = var1;
      this.trackCode = var2;
      this.privateReqBody = var3;
      this.privateMap = var4;
      this.isUnmergeResponse = var5;
   }

   public operator fun component1(): String {
      return this.businessName;
   }

   public operator fun component2(): String {
      return this.trackCode;
   }

   public operator fun component3(): Map<String, Any?> {
      return this.privateReqBody;
   }

   public operator fun component4(): Map<String, Any?> {
      return this.privateMap;
   }

   public operator fun component5(): Boolean? {
      return this.isUnmergeResponse;
   }

   public fun copy(businessName: String, trackCode: String, privateReqBody: Map<String, Any?>, privateMap: Map<String, Any?>, isUnmergeResponse: Boolean?): SensorsBean {
      Intrinsics.g(var1, "businessName");
      Intrinsics.g(var2, "trackCode");
      Intrinsics.g(var3, "privateReqBody");
      Intrinsics.g(var4, "privateMap");
      return new SensorsBean(var1, var2, var3, var4, var5);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is SensorsBean) {
         return false;
      } else {
         var1 = var1;
         if (!Intrinsics.b(this.businessName, var1.businessName)) {
            return false;
         } else if (!Intrinsics.b(this.trackCode, var1.trackCode)) {
            return false;
         } else if (!Intrinsics.b(this.privateReqBody, var1.privateReqBody)) {
            return false;
         } else if (!Intrinsics.b(this.privateMap, var1.privateMap)) {
            return false;
         } else {
            return Intrinsics.b(this.isUnmergeResponse, var1.isUnmergeResponse);
         }
      }
   }

   public override fun hashCode(): Int {
      var var4: Int = this.businessName.hashCode();
      var var3: Int = this.trackCode.hashCode();
      var var2: Int = this.privateReqBody.hashCode();
      var var5: Int = this.privateMap.hashCode();
      var var1: Int;
      if (this.isUnmergeResponse == null) {
         var1 = 0;
      } else {
         var1 = this.isUnmergeResponse.hashCode();
      }

      return (((var4 * 31 + var3) * 31 + var2) * 31 + var5) * 31 + var1;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("SensorsBean(businessName=");
      var1.append(this.businessName);
      var1.append(", trackCode=");
      var1.append(this.trackCode);
      var1.append(", privateReqBody=");
      var1.append(this.privateReqBody);
      var1.append(", privateMap=");
      var1.append(this.privateMap);
      var1.append(", isUnmergeResponse=");
      var1.append(this.isUnmergeResponse);
      var1.append(')');
      return var1.toString();
   }
}
