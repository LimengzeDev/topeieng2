package com.tpln.core.router

class Message {
   @JvmStatic
   public Message.Companion Companion = new Message.Companion(null);
   @JvmStatic
   public java.lang.String interactive_message_activity = "/tpmessage/interactivemessage_activity";
   @JvmStatic
   public java.lang.String message_activity = "/tpmessage/main";
   @JvmStatic
   public java.lang.String system_message_activity = "/tpmessage/systemmessage_activity";


   companion object Companion private constructor() {
      public const val interactive_message_activity: String
      public const val message_activity: String
      public const val system_message_activity: String

   }
}
