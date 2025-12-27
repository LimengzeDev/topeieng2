package com.tpln.module.netty

object NettyConstants private constructor() {
   @JvmStatic
   public NettyConstants INSTANCE = new NettyConstants();

   public const val AV_PRELOAD_TASK_URL: String = "S2C0008"
   public const val ETP_HEADSET_TASK_URL: String = "S2C0009"
   public const val GOLD_MSG_URL: String = "S2C0002"
   public const val INDIVIDUATION_TASK_URL: String = "S2C0007"
   public const val Not_Read_MSG_URL: String = "S2C0001"
   public const val PLANNER_DELETE_TASK_URL: String = "S2C0010"
   public const val PLANNER_FINISH_TASK_URL: String = "S2C0006"
   public const val PLANNER_NEW_TASK_URL: String = "S2C0005"
   public const val POP_Task_MSG_URL: String = "S2C0003"
   public const val ROB_GOLD_MSG_URL: String = "S2C0004"
   public final var loganUrlDev: String = "https://dev-log-logan.tope365.com/logan-web/logan/upload.json"
      internal set
   public final var loganUrlProd: String = "https://prod-log-logan.tope365.com/logan-web/logan/upload.json"
      internal set
   public final var loganUrlQa: String = "https://qa-log-logan.tope365.com/logan-web/logan/upload.json"
      internal set
   public final var nettyConnectedTime: Long
      internal set

}
