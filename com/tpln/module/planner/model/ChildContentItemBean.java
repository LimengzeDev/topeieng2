package com.tpln.module.planner.model

import java.io.Serializable

class ChildContentItemBean(childTitleId: String?) : PlannerItemBean, Serializable {
   public final var childTitleId: String?
      internal set

   fun ChildContentItemBean() {
   }

}
