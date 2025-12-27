package com.tpln.core.bean

import java.io.Serializable

data class AutomaticOfflineBean(createTime: String,
      updateTime: String,
      isValid: String,
      offlineHtmlId: String,
      packageName: String,
      version: String,
      baseUrl: String,
      ossUrl: String,
      fileTypes: String,
      moduleCode: String,
      remarks: String
   ) :
   Serializable {
   public final val baseUrl: String
   public final val createTime: String
   public final val fileTypes: String
   public final val isValid: String
   public final val moduleCode: String
   public final val offlineHtmlId: String
   public final val ossUrl: String
   public final val packageName: String
   public final val remarks: String
   public final val updateTime: String
   public final val version: String


   public operator fun component1(): String {
      return null;
   }

   public operator fun component10(): String {
      return null;
   }

   public operator fun component11(): String {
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

   public operator fun component7(): String {
      return null;
   }

   public operator fun component8(): String {
      return null;
   }

   public operator fun component9(): String {
      return null;
   }

   public fun copy(
      createTime: String,
      updateTime: String,
      isValid: String,
      offlineHtmlId: String,
      packageName: String,
      version: String,
      baseUrl: String,
      ossUrl: String,
      fileTypes: String,
      moduleCode: String,
      remarks: String
   ): AutomaticOfflineBean {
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
