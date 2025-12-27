package com.tpln.module.planner.model

enum class TaskStatus {
   @JvmStatic
   COMPLETED,
   @JvmStatic
   DOING,
   @JvmStatic
   END,
   @JvmStatic
   EXPIRED,
   @JvmStatic
   NEW,
   @JvmStatic
   READ,
   @JvmStatic
   UNREAD,
   @JvmStatic
   UNSTART;
   @JvmStatic
   private TaskStatus[] $VALUES = $values();

}
