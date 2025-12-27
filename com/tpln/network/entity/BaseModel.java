package com.tpln.network.entity

import java.io.Serializable
import kotlin.jvm.internal.Intrinsics

data class BaseModel<T>(code: Long,
      message: String?,
      totalRows: Long,
      tablestore: String?,
      data: Any?,
      timestampStr: String?,
      path: String?,
      timestamp: String?,
      httpStatus: String?,
      success: Boolean,
      executeTime: Int,
      currentTime: Int
   ) :
   Serializable {
   public final val code: Long
   public final val currentTime: Int
   public final val data: Any?
   public final val executeTime: Int
   public final val httpStatus: String?
   public final val message: String?
   public final val path: String?
   public final val success: Boolean
   public final val tablestore: String?
   public final val timestamp: String?
   public final val timestampStr: String?
   public final val totalRows: Long

   fun BaseModel() {
      this(0L, null, 0L, null, null, null, null, null, null, false, 0, 0, 4095, null);
   }

   init {
      this.code = var1;
      this.message = var3;
      this.totalRows = var4;
      this.tablestore = var6;
      this.data = (T)var7;
      this.timestampStr = var8;
      this.path = var9;
      this.timestamp = var10;
      this.httpStatus = var11;
      this.success = var12;
      this.executeTime = var13;
      this.currentTime = var14;
   }

   public operator fun component1(): Long {
      return this.code;
   }

   public operator fun component10(): Boolean {
      return this.success;
   }

   public operator fun component11(): Int {
      return this.executeTime;
   }

   public operator fun component12(): Int {
      return this.currentTime;
   }

   public operator fun component2(): String? {
      return this.message;
   }

   public operator fun component3(): Long {
      return this.totalRows;
   }

   public operator fun component4(): String? {
      return this.tablestore;
   }

   public operator fun component5(): Any? {
      return this.data;
   }

   public operator fun component6(): String? {
      return this.timestampStr;
   }

   public operator fun component7(): String? {
      return this.path;
   }

   public operator fun component8(): String? {
      return this.timestamp;
   }

   public operator fun component9(): String? {
      return this.httpStatus;
   }

   public fun copy(
      code: Long,
      message: String?,
      totalRows: Long,
      tablestore: String?,
      data: Any?,
      timestampStr: String?,
      path: String?,
      timestamp: String?,
      httpStatus: String?,
      success: Boolean,
      executeTime: Int,
      currentTime: Int
   ): BaseModel<Any> {
      return new BaseModel<>(var1, var3, var4, var6, (T)var7, var8, var9, var10, var11, var12, var13, var14);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is BaseModel) {
         return false;
      } else {
         var1 = var1;
         if (this.code != var1.code) {
            return false;
         } else if (!Intrinsics.b(this.message, var1.message)) {
            return false;
         } else if (this.totalRows != var1.totalRows) {
            return false;
         } else if (!Intrinsics.b(this.tablestore, var1.tablestore)) {
            return false;
         } else if (!Intrinsics.b(this.data, var1.data)) {
            return false;
         } else if (!Intrinsics.b(this.timestampStr, var1.timestampStr)) {
            return false;
         } else if (!Intrinsics.b(this.path, var1.path)) {
            return false;
         } else if (!Intrinsics.b(this.timestamp, var1.timestamp)) {
            return false;
         } else if (!Intrinsics.b(this.httpStatus, var1.httpStatus)) {
            return false;
         } else if (this.success != var1.success) {
            return false;
         } else if (this.executeTime != var1.executeTime) {
            return false;
         } else {
            return this.currentTime == var1.currentTime;
         }
      }
   }

   public override fun hashCode(): Int {
      var var10: Int = c.a(this.code);
      var var7: Int = 0;
      var var1: Int;
      if (this.message == null) {
         var1 = 0;
      } else {
         var1 = this.message.hashCode();
      }

      var var11: Int = c.a(this.totalRows);
      var var2: Int;
      if (this.tablestore == null) {
         var2 = 0;
      } else {
         var2 = this.tablestore.hashCode();
      }

      var var3: Int;
      if (this.data == null) {
         var3 = 0;
      } else {
         var3 = this.data.hashCode();
      }

      var var4: Int;
      if (this.timestampStr == null) {
         var4 = 0;
      } else {
         var4 = this.timestampStr.hashCode();
      }

      var var5: Int;
      if (this.path == null) {
         var5 = 0;
      } else {
         var5 = this.path.hashCode();
      }

      var var6: Int;
      if (this.timestamp == null) {
         var6 = 0;
      } else {
         var6 = this.timestamp.hashCode();
      }

      if (this.httpStatus != null) {
         var7 = this.httpStatus.hashCode();
      }

      var var8: Byte = this.success;
      if (this.success != 0) {
         var8 = 1;
      }

      return (
               (((((((((var10 * 31 + var1) * 31 + var11) * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + var6) * 31 + var7) * 31 + var8) * 31
                  + this.executeTime
            )
            * 31
         + this.currentTime;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("BaseModel(code=");
      var1.append(this.code);
      var1.append(", message=");
      var1.append(this.message);
      var1.append(", totalRows=");
      var1.append(this.totalRows);
      var1.append(", tablestore=");
      var1.append(this.tablestore);
      var1.append(", data=");
      var1.append(this.data);
      var1.append(", timestampStr=");
      var1.append(this.timestampStr);
      var1.append(", path=");
      var1.append(this.path);
      var1.append(", timestamp=");
      var1.append(this.timestamp);
      var1.append(", httpStatus=");
      var1.append(this.httpStatus);
      var1.append(", success=");
      var1.append(this.success);
      var1.append(", executeTime=");
      var1.append(this.executeTime);
      var1.append(", currentTime=");
      var1.append(this.currentTime);
      var1.append(')');
      return var1.toString();
   }
}
