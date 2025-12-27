package com.tpln.dub.match.bean

import java.io.Serializable

data class GameModel(name: String?, gameUrl: String?, version: String?, zipUrl: String?, serverId: String?, moduleCode: String?) : Serializable {
   public final val gameUrl: String?
   public final val moduleCode: String?
   public final val name: String?
   public final val serverId: String?
   public final val version: String?
   public final val zipUrl: String?

   fun GameModel() {
   }


   public operator fun component1(): String? {
      return null;
   }

   public operator fun component2(): String? {
      return null;
   }

   public operator fun component3(): String? {
      return null;
   }

   public operator fun component4(): String? {
      return null;
   }

   public operator fun component5(): String? {
      return null;
   }

   public operator fun component6(): String? {
      return null;
   }

   public fun copy(name: String?, gameUrl: String?, version: String?, zipUrl: String?, serverId: String?, moduleCode: String?): GameModel {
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
