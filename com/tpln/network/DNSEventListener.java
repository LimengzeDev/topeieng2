package com.tpln.network

import android.annotation.SuppressLint
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.L
import com.tpln.core.utils.gson.JsonUtil
import java.io.IOException
import java.net.InetAddress
import java.util.Arrays
import java.util.concurrent.atomic.AtomicLong
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.StringCompanionObject
import okhttp3.Call
import okhttp3.EventListener
import okhttp3.EventListener.Factory
import org.jetbrains.annotations.NotNull

class DNSEventListener(callId: Long, logUrl: String, callStartNanos: Long) : EventListener {
   @JvmStatic
   public DNSEventListener.Companion Companion = new DNSEventListener.Companion(null);
   @JvmStatic
   private Factory FACTORY = new Factory() {
      @NotNull
      private final AtomicLong nextCallId;

      {
         this.nextCallId = new AtomicLong(1L);
      }

      @NotNull
      public EventListener create(@NotNull Call var1) {
         Intrinsics.g(var1, "call");
         return new DNSEventListener(this.nextCallId.getAndIncrement(), var1.request().url().toString(), System.nanoTime());
      }

      @NotNull
      public final AtomicLong getNextCallId() {
         return this.nextCallId;
      }
   };

   private final val callId: Long
   private final val callStartNanos: Long
   private final var dnsDomainName: StringBuilder
   private final val dnsLogEnable: Boolean
   private final val logUrl: String

   init {
      Intrinsics.g(var3, "logUrl");
      super();
      this.callId = var1;
      this.logUrl = var3;
      this.callStartNanos = var4;
      var var6: Int = AppManagerKt.getMetaDataByInt("LOG_DNS_NET_ENABLE");
      var var7: Boolean = true;
      if (var6 != 1) {
         var7 = false;
      }

      this.dnsLogEnable = var7;
      this.dnsDomainName = new StringBuilder();
   }

   @SuppressLint(["DefaultLocale"])
   private fun calculate(methodName: String) {
      var var2: Double = (double)(System.nanoTime() - this.callStartNanos) / 1.0E9;
      if (var2 > 1.0) {
         var var4: StringBuilder = new StringBuilder();
         var4.append("网络请求消耗情况= ");
         var var5: StringCompanionObject = StringCompanionObject.a;
         var1 = java.lang.String.format(
            "%04d  %.3f  %s  %s  %s", Arrays.copyOf(new Object[]{this.callId, var2, var1, this.dnsDomainName.toString(), this.logUrl}, 5)
         );
         Intrinsics.f(var1, "format(format, *args)");
         var4.append(var1);
         L.el("网络请求", var4.toString());
         var var7: AliyunDnsResolver = AliyunDnsResolver.Companion.getInstance();
         var var8: java.lang.String = this.dnsDomainName.toString();
         Intrinsics.f(var8, "dnsDomainName.toString()");
         var7.clearCache(var8);
      }
   }

   private fun logEvents(methodName: String) {
      if (this.dnsLogEnable) {
         var var2: StringBuilder = new StringBuilder();
         var2.append("网络请求 -> ");
         var2.append(this.callId);
         var2.append(' ');
         var2.append(var1);
         var2.append(' ');
         L.dl("网络请求", var2.toString());
      }
   }

   public open fun callEnd(call: Call) {
      Intrinsics.g(var1, "call");
      super.callEnd(var1);
      this.calculate("callEnd");
   }

   public open fun callFailed(call: Call, ioe: IOException) {
      Intrinsics.g(var1, "call");
      Intrinsics.g(var2, "ioe");
      super.callFailed(var1, var2);
      this.calculate("callFailed");
   }

   public open fun callStart(call: Call) {
      Intrinsics.g(var1, "call");
      super.callStart(var1);
      this.logEvents("callStart");
   }

   public open fun dnsEnd(call: Call, domainName: String, inetAddressList: List<InetAddress>) {
      Intrinsics.g(var1, "call");
      Intrinsics.g(var2, "domainName");
      Intrinsics.g(var3, "inetAddressList");
      super.dnsEnd(var1, var2, var3);
      this.logEvents("dnsEnd");
      var var4: StringBuilder = this.dnsDomainName;
      this.dnsDomainName.append(JsonUtil.INSTANCE.toJson(var3));
      var4.append("  ");
   }

   public open fun dnsStart(call: Call, domainName: String) {
      Intrinsics.g(var1, "call");
      Intrinsics.g(var2, "domainName");
      super.dnsStart(var1, var2);
      this.logEvents("dnsStart");
      var var3: StringBuilder = this.dnsDomainName;
      this.dnsDomainName.append(var2);
      var3.append("  ");
   }

   companion object Companion private constructor() {
      public final val FACTORY: Factory

   }
}
