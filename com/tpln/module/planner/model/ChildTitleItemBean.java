package com.tpln.module.planner.model

import java.io.Serializable

class ChildTitleItemBean(groupTitleId: String?, childContents: List<ChildContentItemBean>?) : PlannerItemBean, Serializable {
   public final var childContents: List<ChildContentItemBean>?
      internal set
   public final var groupTitleId: String?
      internal set

   fun ChildTitleItemBean() {
   }

}
