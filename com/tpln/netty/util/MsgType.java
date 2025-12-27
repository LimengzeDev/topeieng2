package com.tpln.netty.util

enum class MsgType {
   @JvmStatic
   TYPE_CONNECT("建立连接"),
   @JvmStatic
   TYPE_MSG("发送消息"),
   @JvmStatic
   TYPE_PING("发送心跳");
   @JvmStatic
   private MsgType[] $VALUES = $values();

}
