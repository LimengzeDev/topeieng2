package com.tpln.core.bean

import java.io.Serializable
import kotlin.jvm.internal.Intrinsics

data class MedPlusAVPluginBean(episodeId: Long?, fromPackage: String?) : Serializable {
   public final val episodeId: Long?
   public final val fromPackage: String?

   init {
      this.episodeId = var1;
      this.fromPackage = var2;
   }

   public operator fun component1(): Long? {
      return this.episodeId;
   }

   public operator fun component2(): String? {
      return this.fromPackage;
   }

   public fun copy(episodeId: Long?, fromPackage: String?): MedPlusAVPluginBean {
      return new MedPlusAVPluginBean(var1, var2);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is MedPlusAVPluginBean) {
         return false;
      } else {
         var1 = var1;
         if (!Intrinsics.b(this.episodeId, var1.episodeId)) {
            return false;
         } else {
            return Intrinsics.b(this.fromPackage, var1.fromPackage);
         }
      }
   }

   public override fun hashCode(): Int {
      var var2: Int = 0;
      var var1: Int;
      if (this.episodeId == null) {
         var1 = 0;
      } else {
         var1 = this.episodeId.hashCode();
      }

      if (this.fromPackage != null) {
         var2 = this.fromPackage.hashCode();
      }

      return var1 * 31 + var2;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("MedPlusAVPluginBean(episodeId=");
      var1.append(this.episodeId);
      var1.append(", fromPackage=");
      var1.append(this.fromPackage);
      var1.append(')');
      return var1.toString();
   }
}
