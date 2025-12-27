package com.tpln.dub.utils

data class WebUrlFunBean(url: String?, isShow: Int) {
   public final var isShow: Int
      internal set
   public final var url: String?
      internal set

   fun WebUrlFunBean() {
   }


   public operator fun component1(): String? {
      return null;
   }

   public operator fun component2(): Int {
      return 0;
   }

   public fun copy(url: String?, isShow: Int): WebUrlFunBean {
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
