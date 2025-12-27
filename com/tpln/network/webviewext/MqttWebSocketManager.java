package com.tpln.network.webviewext

import com.tpln.network.entity.MqttConfig
import java.util.HashMap
import okhttp3.OkHttpClient
import okhttp3.WebSocket

class MqttWebSocketManager(config: MqttConfig, onMessageReceived: (String) -> Unit) {
   private final val client: OkHttpClient
   private final val config: MqttConfig
   private final var isConnected: Boolean
   private final val maxReconnectAttempts: Int
   private final val onMessageReceived: (String) -> Unit
   private final var reconnectAttempts: Int
   private final var webSocket: WebSocket?


   private fun createWebSocketListener(): <unrepresentable> {
      return null;
   }

   private fun getAuthToken(): String {
      return null;
   }

   private fun getBuilderMap(): HashMap<String, String> {
      return null;
   }

   private fun scheduleReconnect() {
   }

   @JvmStatic
   fun `scheduleReconnect$lambda-0`(var0: MqttWebSocketManager) {
   }

   private fun sendHandshakeMessage() {
   }

   public fun connect() {
   }

   public fun disconnect() {
   }

   public fun sendSubscribe() {
   }
}
