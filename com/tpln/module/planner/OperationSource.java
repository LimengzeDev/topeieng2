package com.tpln.module.planner

enum class OperationSource {
   @JvmStatic
   CHANGE_TAB_OR_TURN(2),
   @JvmStatic
   DISCORD_TASK_COMPLETED(0),
   @JvmStatic
   FIRST_LOGIN(1),
   @JvmStatic
   ONLY_TASK_INFO(-1),
   @JvmStatic
   ORDER_TASK_COMPLETED(-2),
   @JvmStatic
   PUSH_TASK(3),
   @JvmStatic
   TASK_ALL_COMPLETED(4);

   @JvmStatic
   private OperationSource[] $VALUES = $values();

   public final val mode: Int

   init {
      this.mode = var3;
   }
}
