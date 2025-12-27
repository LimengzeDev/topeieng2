package com.tpln.netty

enum class RespErrCode {
   @JvmStatic
   ERR_1(-1, "socket通道不通"),
   @JvmStatic
   ERR_2(-2, "发送失败"),
   @JvmStatic
   ERR_3(-3, "socket已连接，但没有验证成功, 可以尝试重新初始化"),
   @JvmStatic
   ERR_4(-4, "没有获取到设备注册码");

   @JvmStatic
   private RespErrCode[] $VALUES = $values();

   public final val code: Int
   public final val msg: String

   init {
      this.code = var3;
      this.msg = var4;
   }
}
