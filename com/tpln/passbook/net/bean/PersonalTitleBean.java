package com.tpln.passbook.net.bean

import java.io.Serializable

data class PersonalTitleBean(title: String?, titleType: Int, isSelected: Int) : Serializable {
   public final var isSelected: Int
      internal set
   public final var title: String?
      internal set
   public final var titleType: Int
      internal set

   fun PersonalTitleBean() {
   }


   public operator fun component1(): String? {
      return null;
   }

   public operator fun component2(): Int {
      return 0;
   }

   public operator fun component3(): Int {
      return 0;
   }

   public fun copy(title: String?, titleType: Int, isSelected: Int): PersonalTitleBean {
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
