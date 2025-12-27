package com.tpln.core.share

import java.io.Serializable
import kotlin.jvm.internal.Intrinsics

data class ShareBean(id: Long,
      loginInfo: String?,
      appInfo: AppInfo?,
      applicationItem: String?,
      pwd: String?,
      loginName: String?,
      token: String?,
      imei: String?,
      extraJson: String?,
      padType: String?
   ) :
   Serializable {
   public final var appInfo: AppInfo?
      internal set
   public final var applicationItem: String?
      internal set
   public final var extraJson: String?
      internal set
   public final var id: Long
      internal set
   public final var imei: String?
      internal set
   public final var loginInfo: String?
      internal set
   public final var loginName: String?
      internal set
   public final var padType: String?
      internal set
   public final var pwd: String?
      internal set
   public final var token: String?
      internal set

   fun ShareBean() {
      this(0L, null, null, null, null, null, null, null, null, null, 1023, null);
   }

   init {
      this.id = var1;
      this.loginInfo = var3;
      this.appInfo = var4;
      this.applicationItem = var5;
      this.pwd = var6;
      this.loginName = var7;
      this.token = var8;
      this.imei = var9;
      this.extraJson = var10;
      this.padType = var11;
   }

   public operator fun component1(): Long {
      return this.id;
   }

   public operator fun component10(): String? {
      return this.padType;
   }

   public operator fun component2(): String? {
      return this.loginInfo;
   }

   public operator fun component3(): AppInfo? {
      return this.appInfo;
   }

   public operator fun component4(): String? {
      return this.applicationItem;
   }

   public operator fun component5(): String? {
      return this.pwd;
   }

   public operator fun component6(): String? {
      return this.loginName;
   }

   public operator fun component7(): String? {
      return this.token;
   }

   public operator fun component8(): String? {
      return this.imei;
   }

   public operator fun component9(): String? {
      return this.extraJson;
   }

   public fun copy(
      id: Long,
      loginInfo: String?,
      appInfo: AppInfo?,
      applicationItem: String?,
      pwd: String?,
      loginName: String?,
      token: String?,
      imei: String?,
      extraJson: String?,
      padType: String?
   ): ShareBean {
      return new ShareBean(var1, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is ShareBean) {
         return false;
      } else {
         var1 = var1;
         if (this.id != var1.id) {
            return false;
         } else if (!Intrinsics.b(this.loginInfo, var1.loginInfo)) {
            return false;
         } else if (!Intrinsics.b(this.appInfo, var1.appInfo)) {
            return false;
         } else if (!Intrinsics.b(this.applicationItem, var1.applicationItem)) {
            return false;
         } else if (!Intrinsics.b(this.pwd, var1.pwd)) {
            return false;
         } else if (!Intrinsics.b(this.loginName, var1.loginName)) {
            return false;
         } else if (!Intrinsics.b(this.token, var1.token)) {
            return false;
         } else if (!Intrinsics.b(this.imei, var1.imei)) {
            return false;
         } else if (!Intrinsics.b(this.extraJson, var1.extraJson)) {
            return false;
         } else {
            return Intrinsics.b(this.padType, var1.padType);
         }
      }
   }

   public override fun hashCode(): Int {
      var var10: Int = c.a(this.id);
      var var9: Int = 0;
      var var1: Int;
      if (this.loginInfo == null) {
         var1 = 0;
      } else {
         var1 = this.loginInfo.hashCode();
      }

      var var2: Int;
      if (this.appInfo == null) {
         var2 = 0;
      } else {
         var2 = this.appInfo.hashCode();
      }

      var var3: Int;
      if (this.applicationItem == null) {
         var3 = 0;
      } else {
         var3 = this.applicationItem.hashCode();
      }

      var var4: Int;
      if (this.pwd == null) {
         var4 = 0;
      } else {
         var4 = this.pwd.hashCode();
      }

      var var5: Int;
      if (this.loginName == null) {
         var5 = 0;
      } else {
         var5 = this.loginName.hashCode();
      }

      var var6: Int;
      if (this.token == null) {
         var6 = 0;
      } else {
         var6 = this.token.hashCode();
      }

      var var7: Int;
      if (this.imei == null) {
         var7 = 0;
      } else {
         var7 = this.imei.hashCode();
      }

      var var8: Int;
      if (this.extraJson == null) {
         var8 = 0;
      } else {
         var8 = this.extraJson.hashCode();
      }

      if (this.padType != null) {
         var9 = this.padType.hashCode();
      }

      return ((((((((var10 * 31 + var1) * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + var6) * 31 + var7) * 31 + var8) * 31 + var9;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("ShareBean(id=");
      var1.append(this.id);
      var1.append(", loginInfo=");
      var1.append(this.loginInfo);
      var1.append(", appInfo=");
      var1.append(this.appInfo);
      var1.append(", applicationItem=");
      var1.append(this.applicationItem);
      var1.append(", pwd=");
      var1.append(this.pwd);
      var1.append(", loginName=");
      var1.append(this.loginName);
      var1.append(", token=");
      var1.append(this.token);
      var1.append(", imei=");
      var1.append(this.imei);
      var1.append(", extraJson=");
      var1.append(this.extraJson);
      var1.append(", padType=");
      var1.append(this.padType);
      var1.append(')');
      return var1.toString();
   }
}
