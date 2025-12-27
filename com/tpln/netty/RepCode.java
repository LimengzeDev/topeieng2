package com.tpln.netty

enum class RepCode {
   @JvmStatic
   C101("101", "客户端连接成功"),
   @JvmStatic
   C102("102", "客户端心跳确认"),
   @JvmStatic
   C103("103", "客户端消息处理失败"),
   @JvmStatic
   C104("104", "客户端连接正常断开"),
   @JvmStatic
   C105("105", "客户端连接异常断开"),
   @JvmStatic
   C106("106", "客户端连接心跳断开"),
   @JvmStatic
   C107("107", "客户端连接未认证"),
   @JvmStatic
   C108("108", "客户端认证失败，设备密码不能为空"),
   @JvmStatic
   C109("109", "客户端认证失败，设备未注册"),
   @JvmStatic
   C110("110", "客户端认证失败，设备密码错误"),
   @JvmStatic
   C111("111", "客户端认证失败，静态服务器访问失败"),
   @JvmStatic
   C112("112", "客户端配置失败，消息协议客户端来源不能小于0"),
   @JvmStatic
   C113("113", "客户端配置失败，消息协议服务器来源不能小于0"),
   @JvmStatic
   C114("114", "客户端配置失败，消息协议未配置"),
   @JvmStatic
   C115("115", "服务器不在线"),
   @JvmStatic
   C116("116", "用户强制退出，用户已在其他pad登录"),
   @JvmStatic
   C117("117", "客户端配置不正确，消息与配置不一致"),
   @JvmStatic
   C118("118", "用户强制退出，用户重复登录");

   @JvmStatic
   private RepCode[] $VALUES = $values();

   public final val code: String
   public final val msg: String

   init {
      this.code = var3;
      this.msg = var4;
   }
}
