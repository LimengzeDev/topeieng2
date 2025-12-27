package com.tpln.module.home.lotterydraw

enum class LotteryDrawDialogType {
   @JvmStatic
   LOTTERY_DRAW_ADDRESS(2, "去填写地址"),
   @JvmStatic
   LOTTERY_DRAW_FINISHED(2, "抽奖完成"),
   @JvmStatic
   LOTTERY_DRAW_GO(1, "去抽奖"),
   @JvmStatic
   LOTTERY_DRAW_NONE(1, "不需要抽奖");

   @JvmStatic
   private LotteryDrawDialogType[] $VALUES = $values();

   public final val des: String
   public final val type: Int

   init {
      this.type = var3;
      this.des = var4;
   }
}
