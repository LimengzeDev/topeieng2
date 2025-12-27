package com.tpln.netty.socket

import android.app.Application
import com.alibaba.sdk.android.httpdns.HttpDnsService
import com.alibaba.sdk.android.httpdns.InitConfig
import com.alibaba.sdk.android.httpdns.RequestIpType
import io.netty.resolver.AddressResolver
import io.netty.util.concurrent.EventExecutor
import io.netty.util.concurrent.Future
import io.netty.util.concurrent.Promise
import java.net.InetSocketAddress
import java.net.SocketAddress

class AliHttpDnsResolver(context: Application?, executor: EventExecutor?) : AddressResolver<InetSocketAddress> {
   private final val executorP: EventExecutor?
   private final val httpDnsService: HttpDnsService
   private final val maxRetries: Int
   private final val retryDelayMillis: Long


   private fun buildInitConfig(): InitConfig {
      return null;
   }

   @JvmStatic
   fun `buildInitConfig$lambda-5`(var0: java.lang.String, var1: RequestIpType, var2: Int): Int {
      return 0;
   }

   private fun String.isIpAddress(): Boolean {
      return false;
   }

   private fun resolveAllWithRetry(host: String, port: Int): MutableList<InetSocketAddress> {
      return null;
   }

   private fun resolveWithRetry(host: String, port: Int): InetSocketAddress? {
      return null;
   }

   public open fun close() {
   }

   public open fun isResolved(address: SocketAddress?): Boolean {
      return false;
   }

   public open fun isSupported(address: SocketAddress?): Boolean {
      return false;
   }

   public open fun resolve(address: SocketAddress?, promise: Promise<InetSocketAddress>?): Future<InetSocketAddress> {
      return null;
   }

   public open fun resolve(address: SocketAddress?): Promise<InetSocketAddress>? {
      return null;
   }

   public open fun resolveAll(address: SocketAddress?, promise: Promise<MutableList<InetSocketAddress>>?): Future<MutableList<InetSocketAddress>> {
      return null;
   }

   public open fun resolveAll(address: SocketAddress?): Promise<MutableList<InetSocketAddress>>? {
      return null;
   }
}
