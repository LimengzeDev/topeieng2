package com.tpln.module.planner.model

import java.io.Serializable

class GroupTitleItemBean(childTitles: List<ChildTitleItemBean>?) : PlannerItemBean, Serializable {
   public final var childTitles: List<ChildTitleItemBean>?
      internal set

   fun GroupTitleItemBean() {
   }

}
