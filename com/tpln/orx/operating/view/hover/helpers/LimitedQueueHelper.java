package com.tpln.orx.operating.view.hover.helpers

import java.util.LinkedList

class LimitedQueueHelper<E>(limit: Int) : LinkedList<E> {
   @JvmStatic
   public LimitedQueueHelper.Companion Companion = new LimitedQueueHelper.Companion(null);
   @JvmStatic
   private long serialVersionUID = 1L;

   private final val limit: Int

   init {
      this.limit = var1;
   }

   public override fun add(o: Any): Boolean {
      super.add((E)var1);

      while (this.size() > this.limit) {
         super.remove();
      }

      return true;
   }

   companion object Companion private constructor() {
      private const val serialVersionUID: Long

   }
}
