package com.tpln.network.entity

data class MqttConfig(mqttAddr: String, mqttPort: String, userName: String, password: String, mainTopic: String, replyTopic: String, groupId: String) {
   public final val groupId: String
   public final val mainTopic: String
   public final val mqttAddr: String
   public final val mqttPort: String
   public final val password: String
   public final val replyTopic: String
   public final val userName: String


   public operator fun component1(): String {
      return null;
   }

   public operator fun component2(): String {
      return null;
   }

   public operator fun component3(): String {
      return null;
   }

   public operator fun component4(): String {
      return null;
   }

   public operator fun component5(): String {
      return null;
   }

   public operator fun component6(): String {
      return null;
   }

   public operator fun component7(): String {
      return null;
   }

   public fun copy(mqttAddr: String, mqttPort: String, userName: String, password: String, mainTopic: String, replyTopic: String, groupId: String): MqttConfig {
      return null;
   }

   public override operator fun equals(other: Any?): Boolean {
      return false;
   }

   public fun getWsUrl(): String {
      return null;
   }

   public override fun hashCode(): Int {
      return 0;
   }

   public override fun toString(): String {
      return null;
   }
}
