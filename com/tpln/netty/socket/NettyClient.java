package com.tpln.netty.socket

import android.os.Build.VERSION
import androidx.annotation.RequiresApi
import com.google.protobuf.ByteString
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.L
import com.tpln.netty.RespErrCode
import com.tpln.netty.TpNetty
import com.tpln.netty.TpNettyConstants
import com.tpln.netty.net.ApiService
import com.tpln.netty.pd.TopeProto2RequestBody
import com.tpln.netty.util.MsgType
import com.tpln.netty.util.NetUti
import io.netty.buffer.ByteBufAllocator
import io.netty.channel.Channel
import io.netty.channel.ChannelFuture
import io.netty.channel.ChannelFutureListener
import io.netty.channel.EventLoop
import io.netty.channel.EventLoopGroup
import io.netty.channel.socket.SocketChannel
import io.netty.handler.codec.http2.Http2SecurityUtil
import io.netty.handler.ssl.SslContextBuilder
import io.netty.handler.ssl.SslProvider
import io.netty.handler.ssl.SupportedCipherSuiteFilter
import io.netty.handler.ssl.util.InsecureTrustManagerFactory
import io.netty.util.HashedWheelTimer
import java.nio.charset.Charset
import java.util.Objects
import java.util.concurrent.TimeUnit
import javax.net.ssl.SNIHostName
import javax.net.ssl.SNIMatcher
import javax.net.ssl.SNIServerName
import javax.net.ssl.SSLContext
import javax.net.ssl.SSLEngine
import javax.net.ssl.SSLParameters
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

class NettyClient(messageSource_: Int, cluster_: String, callBack_: NettyConnectListener?, messageDest_: Int) {
   @JvmStatic
   public NettyClient.Companion Companion = new NettyClient.Companion(null);

   public final val TAG: String
      public final get() {
         return this.TAG$delegate.getValue() as java.lang.String;
      }

   private final val apiService: ApiService
      private final get() {
         return this.apiService$delegate.getValue() as ApiService;
      }

   public final val callBack: NettyConnectListener?
   private final val channelFutureListener: ChannelFutureListener
   public final val cluster: String
   public final var communicationTimeDuration: Long
      internal set
   private final var eventLoopGroup: EventLoopGroup?
   private final var future: ChannelFuture?
   private final var host: String
   public final val isConnectedAndAuth: Boolean
      public final get() {
         return this.mManager.getMIsChannelActiveAndAuth();
      }

   public final var lastCommunicationTime: Long
      internal set
   private final var lastPingTime: Long
   private final var mConnectedCallback: com.tpln.netty.socket.NettyClient.ConnectedCallback
   private final var mIsConnecting: Boolean
   private final val mManager: NettyClientHandlerManager
   private final val mResp: SocketResp
   private final var mUserIsOnline: Boolean
   public final val messageDest: Int
   public final val messageSource: Int
   private final var port: Int
   private final var reconnectCount: Int
   private final var socketChannel: SocketChannel?
   private final var timer: HashedWheelTimer?

   init {
      Intrinsics.g(var2, "cluster_");
      super();
      this.port = 8981;
      this.host = "";
      this.mResp = new SocketResp();
      this.mManager = new NettyClientHandlerManager();
      this.apiService$delegate = LazyKt.b(<unrepresentable>.INSTANCE);
      this.messageSource = var1;
      this.messageDest = var4;
      this.cluster = var2;
      this.callBack = var3;
      this.TAG$delegate = LazyKt.b(new Function0<java.lang.String>(this) {
         final NettyClient this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         @NotNull
         public final java.lang.String invoke() {
            var var1: StringBuilder = new StringBuilder();
            var1.append("NettyClient-");
            var1.append(this.this$0.hashCode());
            return var1.toString();
         }
      });
      this.mConnectedCallback = new NettyClient.ConnectedCallback(this) {
         final NettyClient this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onConnected() {
            this.this$0.connected();
            NetUti.INSTANCE.nettLog("onConnected");
         }
      };
      this.channelFutureListener = new f(this);
   }

   @JvmStatic
   fun `channelFutureListener$lambda-1`(var0: NettyClient, var1: ChannelFuture) {
      Intrinsics.g(var0, "this$0");
      var var2: Boolean = true;
      if (var0.future == null || !var0.future.isSuccess()) {
         var2 = false;
      }

      var var7: Channel = null;
      if (var2) {
         var var4: NetUti = NetUti.INSTANCE;
         var var14: StringBuilder = new StringBuilder();
         var14.append(var0.getTAG());
         var14.append(" 连接socket:");
         var14.append(var0.cluster);
         var14.append(" host:");
         var14.append(var0.host);
         var14.append("  port:");
         var14.append(var0.port);
         var14.append("  messageSource:");
         var14.append(var0.messageSource);
         var14.append(" connect success !");
         var4.nettLog(var14.toString());
         var0.reconnectCount = 0;
         if (var0.future != null) {
            var7 = var0.future.channel();
         }

         Objects.requireNonNull(var7, "null cannot be cast to non-null type io.netty.channel.socket.SocketChannel");
         var0.socketChannel = var7 as SocketChannel;
         Thread.sleep(200L);
         var0.mConnectedCallback.onConnected();
      } else {
         var var5: StringBuilder;
         var var16: NetUti;
         label41: {
            var0.mIsConnecting = false;
            var16 = NetUti.INSTANCE;
            var5 = new StringBuilder();
            var5.append("连接失败原因: ");
            if (var0.future != null) {
               var var9: java.lang.Throwable = var0.future.cause();
               if (var9 != null) {
                  var10 = var9.getMessage();
                  break label41;
               }
            }

            var10 = null;
         }

         var5.append(var10);
         var16.nettLog(var5.toString());
         if (var0.future != null) {
            var var12: java.lang.Throwable = var0.future.cause();
            if (var12 != null) {
               var12.printStackTrace();
            }
         }

         if (var0.reconnectCount > 10) {
            var16.nettLog("connect failed with max retry times 10,do nothing and return");
            var0.reconnectCount = 0;
            return;
         }

         var var13: EventLoop = null;
         if (var0.future != null) {
            var var18: Channel = var0.future.channel();
            var13 = null;
            if (var18 != null) {
               var13 = var18.eventLoop();
            }
         }

         if (var13 != null) {
            var13.schedule(new d(var0), 5L, TimeUnit.SECONDS);
         }
      }
   }

   @JvmStatic
   fun `channelFutureListener$lambda-1$lambda-0`(var0: NettyClient) {
      Intrinsics.g(var0, "this$0");
      var var2: NetUti = NetUti.INSTANCE;
      var var1: StringBuilder = new StringBuilder();
      var1.append("netty reconnect...");
      var1.append(var0.reconnectCount);
      var2.nettLog(var1.toString());
      var0.updateReadAndWriteTime();
      var0.connect();
      var0.reconnectCount++;
   }

   @JvmStatic
   fun `connected$lambda-8$lambda-7`(var0: ChannelFuture) {
      if (var0.isSuccess()) {
         NetUti.INSTANCE.nettLog("send success");
      } else {
         var var2: NetUti = NetUti.INSTANCE;
         var var1: StringBuilder = new StringBuilder();
         var1.append("send fail,reason is {}");
         var1.append(var0.cause().getMessage());
         var2.nettLog(var1.toString());
      }
   }

   @RequiresApi(24)
   private fun createSslEngine(host: String): SSLEngine {
      var var3: SSLEngine = SslContextBuilder.forClient()
         .sslProvider(SslProvider.JDK)
         .protocols(new java.lang.String[]{"TLSv1.1", "TLSv1.2"})
         .ciphers(Http2SecurityUtil.CIPHERS, SupportedCipherSuiteFilter.INSTANCE)
         .trustManager(InsecureTrustManagerFactory.INSTANCE)
         .build()
         .newEngine(ByteBufAllocator.DEFAULT, var1, this.port);
      var3.setUseClientMode(true);
      var3.setEnabledProtocols(this.getEnabledProtocol());
      var var4: SSLParameters = var3.getSSLParameters();
      var var5: java.lang.String = this.getTAG();
      var var2: StringBuilder = new StringBuilder();
      var2.append("createSslEngine - SSL host: ");
      var2.append(var1);
      L.el(var5, var2.toString());
      var4.setServerNames(CollectionsKt.e(new SNIHostName(var1)));
      var3.setSSLParameters(var4);
      Intrinsics.f(var3, "sslEngine");
      return var3;
   }

   private fun getEnabledProtocol(): Array<String> {
      var var2: Array<java.lang.String> = this.getSupportedTLSProtocols();
      var var1: Array<java.lang.String> = SSLContext.getDefault().getSupportedSSLParameters().getProtocols();
      Intrinsics.f(var1, "availableProtocols");
      var var3: Array<Any> = ArraysKt.P(var2, ArraysKt.y0(var1)).toArray(new java.lang.String[0]);
      Intrinsics.e(var3, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
      return var3 as java.lang.String[];
   }

   private fun getSupportedTLSProtocols(): Array<String> {
      var var1: Array<java.lang.String>;
      if (VERSION.SDK_INT >= 29) {
         var1 = new java.lang.String[]{"TLSv1.1", "TLSv1.2", "TLSv1.3"};
      } else {
         var1 = new java.lang.String[]{"TLSv1.1", "TLSv1.2"};
      }

      return var1;
   }

   @JvmStatic
   fun `send$lambda-12`(var0: NettyClient, var1: SocketResListener, var2: ChannelFuture) {
      Intrinsics.g(var0, "this$0");
      var0.updateReadAndWriteTime();
      if (var2.isSuccess()) {
         NetUti.INSTANCE.nettLog("send success");
      } else {
         if (var1 != null) {
            var1.onResponse(RespErrCode.ERR_2.getCode(), null);
         }

         if (var1 != null) {
            var0.mResp.removeListener(var1);
         }

         var var3: NetUti = NetUti.INSTANCE;
         var var4: StringBuilder = new StringBuilder();
         var4.append("send fail,reason is {}");
         var4.append(var2.cause().getMessage());
         var3.nettLog(var4.toString());
      }
   }

   private fun setHost(host: String, port: Int) {
      var var3: Boolean;
      if (var1 != null && var1.length() != 0) {
         var3 = false;
      } else {
         var3 = true;
      }

      if (!var3 && var2 != 0) {
         this.host = var1;
         this.port = var2;
      }
   }

   public fun addRespListener(callback: SocketResListener) {
      Intrinsics.g(var1, "callback");
      this.mResp.addListener(var1);
   }

   public fun backReadAndWriteTime() {
      var var1: NetUti = NetUti.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("-----回退上次读写时间，减");
      var2.append(this.communicationTimeDuration);
      var2.append(" 毫秒-----");
      var1.nettLog(var2.toString());
      this.lastCommunicationTime = this.lastCommunicationTime - this.communicationTimeDuration;
      this.communicationTimeDuration = 0L;
   }

   public fun clearListener() {
      this.mResp.clearListener();
      this.mManager.clearListener();
   }

   public fun connect() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
      //
      // Bytecode:
      // 000: aload 0
      // 001: monitorenter
      // 002: aload 0
      // 003: monitorenter
      // 004: getstatic com/tpln/netty/TpNetty.INSTANCE Lcom/tpln/netty/TpNetty;
      // 007: invokevirtual com/tpln/netty/TpNetty.isDeviceIdle ()Z
      // 00a: ifeq 020
      // 00d: aload 0
      // 00e: bipush 0
      // 00f: putfield com/tpln/netty/socket/NettyClient.reconnectCount I
      // 012: getstatic com/tpln/netty/util/NetUti.INSTANCE Lcom/tpln/netty/util/NetUti;
      // 015: ldc_w "设备在休眠模式，不需要连接-1"
      // 018: invokevirtual com/tpln/netty/util/NetUti.nettLog (Ljava/lang/String;)V
      // 01b: aload 0
      // 01c: monitorexit
      // 01d: aload 0
      // 01e: monitorexit
      // 01f: return
      // 020: aload 0
      // 021: invokevirtual com/tpln/netty/socket/NettyClient.isPingTimeOut ()Z
      // 024: ifeq 03a
      // 027: aload 0
      // 028: bipush 0
      // 029: putfield com/tpln/netty/socket/NettyClient.reconnectCount I
      // 02c: getstatic com/tpln/netty/util/NetUti.INSTANCE Lcom/tpln/netty/util/NetUti;
      // 02f: ldc_w "设备在休眠模式，不需要连接-2"
      // 032: invokevirtual com/tpln/netty/util/NetUti.nettLog (Ljava/lang/String;)V
      // 035: aload 0
      // 036: monitorexit
      // 037: aload 0
      // 038: monitorexit
      // 039: return
      // 03a: aload 0
      // 03b: getfield com/tpln/netty/socket/NettyClient.mUserIsOnline Z
      // 03e: ifne 04f
      // 041: getstatic com/tpln/netty/util/NetUti.INSTANCE Lcom/tpln/netty/util/NetUti;
      // 044: ldc_w "用户未登陆，不需要连接"
      // 047: invokevirtual com/tpln/netty/util/NetUti.nettLog (Ljava/lang/String;)V
      // 04a: aload 0
      // 04b: monitorexit
      // 04c: aload 0
      // 04d: monitorexit
      // 04e: return
      // 04f: aload 0
      // 050: getfield com/tpln/netty/socket/NettyClient.mIsConnecting Z
      // 053: ifeq 064
      // 056: getstatic com/tpln/netty/util/NetUti.INSTANCE Lcom/tpln/netty/util/NetUti;
      // 059: ldc_w "正在连接中..."
      // 05c: invokevirtual com/tpln/netty/util/NetUti.nettLog (Ljava/lang/String;)V
      // 05f: aload 0
      // 060: monitorexit
      // 061: aload 0
      // 062: monitorexit
      // 063: return
      // 064: aload 0
      // 065: getfield com/tpln/netty/socket/NettyClient.mManager Lcom/tpln/netty/socket/NettyClientHandlerManager;
      // 068: invokevirtual com/tpln/netty/socket/NettyClientHandlerManager.getMIsChannelActive ()Z
      // 06b: ifeq 07a
      // 06e: aload 0
      // 06f: ldc_w "断掉已有连接"
      // 072: invokevirtual com/tpln/netty/socket/NettyClient.disconnect (Ljava/lang/String;)V
      // 075: aload 0
      // 076: monitorexit
      // 077: aload 0
      // 078: monitorexit
      // 079: return
      // 07a: aload 0
      // 07b: bipush 1
      // 07c: putfield com/tpln/netty/socket/NettyClient.mIsConnecting Z
      // 07f: getstatic kotlin/Unit.a Lkotlin/Unit;
      // 082: astore 3
      // 083: aload 0
      // 084: monitorexit
      // 085: getstatic com/tpln/netty/util/NetUti.INSTANCE Lcom/tpln/netty/util/NetUti;
      // 088: astore 3
      // 089: new java/lang/StringBuilder
      // 08c: astore 4
      // 08e: aload 4
      // 090: invokespecial java/lang/StringBuilder.<init> ()V
      // 093: aload 4
      // 095: ldc_w "Connect host == "
      // 098: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 09b: pop
      // 09c: aload 4
      // 09e: aload 0
      // 09f: getfield com/tpln/netty/socket/NettyClient.host Ljava/lang/String;
      // 0a2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0a5: pop
      // 0a6: aload 3
      // 0a7: aload 4
      // 0a9: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0ac: invokevirtual com/tpln/netty/util/NetUti.nettLog (Ljava/lang/String;)V
      // 0af: aload 0
      // 0b0: getfield com/tpln/netty/socket/NettyClient.timer Lio/netty/util/HashedWheelTimer;
      // 0b3: astore 4
      // 0b5: aload 4
      // 0b7: ifnull 0c5
      // 0ba: aload 4
      // 0bc: invokevirtual io/netty/util/HashedWheelTimer.stop ()Ljava/util/Set;
      // 0bf: pop
      // 0c0: aload 0
      // 0c1: aconst_null
      // 0c2: putfield com/tpln/netty/socket/NettyClient.timer Lio/netty/util/HashedWheelTimer;
      // 0c5: new io/netty/util/HashedWheelTimer
      // 0c8: astore 4
      // 0ca: aload 4
      // 0cc: invokespecial io/netty/util/HashedWheelTimer.<init> ()V
      // 0cf: aload 0
      // 0d0: aload 4
      // 0d2: putfield com/tpln/netty/socket/NettyClient.timer Lio/netty/util/HashedWheelTimer;
      // 0d5: aload 0
      // 0d6: getfield com/tpln/netty/socket/NettyClient.eventLoopGroup Lio/netty/channel/EventLoopGroup;
      // 0d9: ifnonnull 0ec
      // 0dc: new io/netty/channel/nio/NioEventLoopGroup
      // 0df: astore 4
      // 0e1: aload 4
      // 0e3: invokespecial io/netty/channel/nio/NioEventLoopGroup.<init> ()V
      // 0e6: aload 0
      // 0e7: aload 4
      // 0e9: putfield com/tpln/netty/socket/NettyClient.eventLoopGroup Lio/netty/channel/EventLoopGroup;
      // 0ec: new io/netty/bootstrap/Bootstrap
      // 0ef: astore 4
      // 0f1: aload 4
      // 0f3: invokespecial io/netty/bootstrap/Bootstrap.<init> ()V
      // 0f6: aload 0
      // 0f7: getfield com/tpln/netty/socket/NettyClient.timer Lio/netty/util/HashedWheelTimer;
      // 0fa: astore 6
      // 0fc: aload 0
      // 0fd: getfield com/tpln/netty/socket/NettyClient.port I
      // 100: istore 1
      // 101: aload 0
      // 102: getfield com/tpln/netty/socket/NettyClient.host Ljava/lang/String;
      // 105: astore 7
      // 107: aload 0
      // 108: getfield com/tpln/netty/socket/NettyClient.messageSource I
      // 10b: istore 2
      // 10c: new com/tpln/netty/socket/NettyClient$connect$watchDog$1
      // 10f: astore 5
      // 111: aload 5
      // 113: aload 4
      // 115: aload 0
      // 116: aload 6
      // 118: iload 1
      // 119: aload 7
      // 11b: iload 2
      // 11c: invokespecial com/tpln/netty/socket/NettyClient$connect$watchDog$1.<init> (Lio/netty/bootstrap/Bootstrap;Lcom/tpln/netty/socket/NettyClient;Lio/netty/util/HashedWheelTimer;ILjava/lang/String;I)V
      // 11f: aload 4
      // 121: monitorenter
      // 122: aload 4
      // 124: aload 0
      // 125: getfield com/tpln/netty/socket/NettyClient.eventLoopGroup Lio/netty/channel/EventLoopGroup;
      // 128: invokevirtual io/netty/bootstrap/AbstractBootstrap.group (Lio/netty/channel/EventLoopGroup;)Lio/netty/bootstrap/AbstractBootstrap;
      // 12b: checkcast io/netty/bootstrap/Bootstrap
      // 12e: ldc_w io/netty/channel/socket/nio/NioSocketChannel
      // 131: invokevirtual io/netty/bootstrap/AbstractBootstrap.channel (Ljava/lang/Class;)Lio/netty/bootstrap/AbstractBootstrap;
      // 134: checkcast io/netty/bootstrap/Bootstrap
      // 137: getstatic io/netty/channel/ChannelOption.CONNECT_TIMEOUT_MILLIS Lio/netty/channel/ChannelOption;
      // 13a: sipush 10000
      // 13d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 140: invokevirtual io/netty/bootstrap/AbstractBootstrap.option (Lio/netty/channel/ChannelOption;Ljava/lang/Object;)Lio/netty/bootstrap/AbstractBootstrap;
      // 143: checkcast io/netty/bootstrap/Bootstrap
      // 146: astore 7
      // 148: getstatic io/netty/channel/ChannelOption.SO_KEEPALIVE Lio/netty/channel/ChannelOption;
      // 14b: astore 8
      // 14d: getstatic java/lang/Boolean.TRUE Ljava/lang/Boolean;
      // 150: astore 6
      // 152: aload 7
      // 154: aload 8
      // 156: aload 6
      // 158: invokevirtual io/netty/bootstrap/AbstractBootstrap.option (Lio/netty/channel/ChannelOption;Ljava/lang/Object;)Lio/netty/bootstrap/AbstractBootstrap;
      // 15b: checkcast io/netty/bootstrap/Bootstrap
      // 15e: getstatic io/netty/channel/ChannelOption.TCP_NODELAY Lio/netty/channel/ChannelOption;
      // 161: aload 6
      // 163: invokevirtual io/netty/bootstrap/AbstractBootstrap.option (Lio/netty/channel/ChannelOption;Ljava/lang/Object;)Lio/netty/bootstrap/AbstractBootstrap;
      // 166: checkcast io/netty/bootstrap/Bootstrap
      // 169: astore 7
      // 16b: new com/tpln/netty/socket/NettyClient$connect$3$1
      // 16e: astore 6
      // 170: aload 6
      // 172: aload 0
      // 173: aload 5
      // 175: invokespecial com/tpln/netty/socket/NettyClient$connect$3$1.<init> (Lcom/tpln/netty/socket/NettyClient;Lcom/tpln/netty/socket/ConnectionWatchdog;)V
      // 178: aload 7
      // 17a: aload 6
      // 17c: invokevirtual io/netty/bootstrap/AbstractBootstrap.handler (Lio/netty/channel/ChannelHandler;)Lio/netty/bootstrap/AbstractBootstrap;
      // 17f: pop
      // 180: getstatic com/tpln/network/AliyunDnsResolver.Companion Lcom/tpln/network/AliyunDnsResolver$Companion;
      // 183: invokevirtual com/tpln/network/AliyunDnsResolver$Companion.isEnable ()Z
      // 186: ifeq 19e
      // 189: new com/tpln/netty/socket/AliHttpDnsResolverGroup
      // 18c: astore 5
      // 18e: aload 5
      // 190: invokestatic com/tpln/core/utils/AppManagerKt.getApplication ()Landroid/app/Application;
      // 193: invokespecial com/tpln/netty/socket/AliHttpDnsResolverGroup.<init> (Landroid/app/Application;)V
      // 196: aload 4
      // 198: aload 5
      // 19a: invokevirtual io/netty/bootstrap/Bootstrap.resolver (Lio/netty/resolver/AddressResolverGroup;)Lio/netty/bootstrap/Bootstrap;
      // 19d: pop
      // 19e: new java/net/InetSocketAddress
      // 1a1: astore 5
      // 1a3: aload 5
      // 1a5: aload 0
      // 1a6: getfield com/tpln/netty/socket/NettyClient.host Ljava/lang/String;
      // 1a9: aload 0
      // 1aa: getfield com/tpln/netty/socket/NettyClient.port I
      // 1ad: invokespecial java/net/InetSocketAddress.<init> (Ljava/lang/String;I)V
      // 1b0: aload 4
      // 1b2: aload 5
      // 1b4: invokevirtual io/netty/bootstrap/Bootstrap.remoteAddress (Ljava/net/SocketAddress;)Lio/netty/bootstrap/Bootstrap;
      // 1b7: pop
      // 1b8: new java/lang/StringBuilder
      // 1bb: astore 5
      // 1bd: aload 5
      // 1bf: invokespecial java/lang/StringBuilder.<init> ()V
      // 1c2: aload 5
      // 1c4: aload 0
      // 1c5: invokevirtual com/tpln/netty/socket/NettyClient.getTAG ()Ljava/lang/String;
      // 1c8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1cb: pop
      // 1cc: aload 5
      // 1ce: ldc_w " 连接socket:"
      // 1d1: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1d4: pop
      // 1d5: aload 5
      // 1d7: aload 0
      // 1d8: getfield com/tpln/netty/socket/NettyClient.cluster Ljava/lang/String;
      // 1db: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1de: pop
      // 1df: aload 5
      // 1e1: ldc_w " host:"
      // 1e4: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1e7: pop
      // 1e8: aload 5
      // 1ea: aload 0
      // 1eb: getfield com/tpln/netty/socket/NettyClient.host Ljava/lang/String;
      // 1ee: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1f1: pop
      // 1f2: aload 5
      // 1f4: ldc_w "  ip:   port:"
      // 1f7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1fa: pop
      // 1fb: aload 5
      // 1fd: aload 0
      // 1fe: getfield com/tpln/netty/socket/NettyClient.port I
      // 201: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 204: pop
      // 205: aload 5
      // 207: ldc_w "  messageSource:"
      // 20a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 20d: pop
      // 20e: aload 5
      // 210: aload 0
      // 211: getfield com/tpln/netty/socket/NettyClient.messageSource I
      // 214: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 217: pop
      // 218: aload 5
      // 21a: bipush 32
      // 21c: invokevirtual java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
      // 21f: pop
      // 220: aload 3
      // 221: aload 5
      // 223: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 226: invokevirtual com/tpln/netty/util/NetUti.nettLog (Ljava/lang/String;)V
      // 229: aload 4
      // 22b: invokevirtual io/netty/bootstrap/Bootstrap.connect ()Lio/netty/channel/ChannelFuture;
      // 22e: astore 3
      // 22f: aload 0
      // 230: aload 3
      // 231: putfield com/tpln/netty/socket/NettyClient.future Lio/netty/channel/ChannelFuture;
      // 234: aload 3
      // 235: ifnull 243
      // 238: aload 3
      // 239: aload 0
      // 23a: getfield com/tpln/netty/socket/NettyClient.channelFutureListener Lio/netty/channel/ChannelFutureListener;
      // 23d: invokeinterface io/netty/channel/ChannelFuture.addListener (Lio/netty/util/concurrent/GenericFutureListener;)Lio/netty/channel/ChannelFuture; 2
      // 242: pop
      // 243: aload 4
      // 245: monitorexit
      // 246: goto 259
      // 249: astore 3
      // 24a: aload 4
      // 24c: monitorexit
      // 24d: aload 3
      // 24e: athrow
      // 24f: astore 3
      // 250: aload 0
      // 251: bipush 0
      // 252: putfield com/tpln/netty/socket/NettyClient.mIsConnecting Z
      // 255: aload 3
      // 256: invokevirtual java/lang/Exception.printStackTrace ()V
      // 259: aload 0
      // 25a: monitorexit
      // 25b: return
      // 25c: astore 3
      // 25d: aload 0
      // 25e: monitorexit
      // 25f: aload 3
      // 260: athrow
      // 261: astore 3
      // 262: aload 0
      // 263: monitorexit
      // 264: aload 3
      // 265: athrow
   }

   public fun connected() {
      this.mIsConnecting = false;
      this.mManager.setMIsChannelActive(true);

      var var10000: Exception;
      label49: {
         var var2: TpNettyConstants;
         var var3: java.lang.String;
         try {
            var2 = TpNettyConstants.INSTANCE;
            var3 = TpNettyConstants.INSTANCE.getRegistrationCode();
         } catch (Exception var7) {
            var10000 = var7;
            break label49;
         }

         if (var3 == null) {
            return;
         }

         var var9: ByteArray;
         try {
            var var1: StringBuilder = new StringBuilder();
            var1.append(var3);
            var1.append(',');
            var1.append(var2.getCurrentAppId());
            var1.append(',');
            var1.append(var2.getCurrentProductPower());
            var1.append(',');
            var1.append(var2.getCurrentChannel());
            var1.append(',');
            var1.append(AppManagerKt.getTPVersionCode());
            var var12: java.lang.String = var1.toString();
            var var8: NetUti = NetUti.INSTANCE;
            var var15: StringBuilder = new StringBuilder();
            var15.append(this.getTAG());
            var15.append(" 发送连接报文:");
            var15.append(this.cluster);
            var15.append(" host:");
            var15.append(this.host);
            var15.append("  port:");
            var15.append(this.port);
            var15.append("  messageSource:");
            var15.append(this.messageSource);
            var15.append(" messageDest:");
            var15.append(this.messageDest);
            var15.append(" ,msg=");
            var15.append(var12);
            var8.nettLog(var15.toString());
            var var16: Charset = Charset.forName("UTF-8");
            Intrinsics.f(var16, "forName(\"UTF-8\")");
            var var13: ByteArray = var12.getBytes(var16);
            Intrinsics.f(var13, "this as java.lang.String).getBytes(charset)");
            var9 = var8.packMsg(var13, MsgType.TYPE_CONNECT, this.messageSource, this.messageDest);
            var14 = this.socketChannel;
         } catch (Exception var6) {
            var10000 = var6;
            break label49;
         }

         if (var14 == null || var14 == null) {
            return;
         }

         try {
            var10 = var14.writeAndFlush(var9);
         } catch (Exception var5) {
            var10000 = var5;
            break label49;
         }

         if (var10 == null) {
            return;
         }

         try {
            var10.addListener(e.a);
            return;
         } catch (Exception var4) {
            var10000 = var4;
         }
      }

      NetUti.INSTANCE.nettLog(var10000.toString());
   }

   public fun disconnect(where: String) {
      Intrinsics.g(var1, "where");
      var var3: NetUti = NetUti.INSTANCE;
      var var2: StringBuilder = new StringBuilder();
      var2.append("disconnect ");
      var2.append(var1);
      var3.nettLog(var2.toString());
      this.mManager.setMIsChannelActive(false);
      this.mIsConnecting = false;

      var var10000: Exception;
      label61: {
         try {
            var11 = this.timer;
         } catch (Exception var10) {
            var10000 = var10;
            break label61;
         }

         if (var11 != null) {
            try {
               var11.stop();
            } catch (Exception var9) {
               var10000 = var9;
               break label61;
            }
         }

         try {
            var12 = this.socketChannel;
         } catch (Exception var8) {
            var10000 = var8;
            break label61;
         }

         if (var12 != null) {
            try {
               var12.close();
            } catch (Exception var7) {
               var10000 = var7;
               break label61;
            }
         }

         try {
            this.socketChannel = null;
            var13 = this.eventLoopGroup;
         } catch (Exception var6) {
            var10000 = var6;
            break label61;
         }

         if (var13 != null) {
            try {
               var13.shutdownGracefully();
            } catch (Exception var5) {
               var10000 = var5;
               break label61;
            }
         }

         try {
            this.eventLoopGroup = null;
            return;
         } catch (Exception var4) {
            var10000 = var4;
         }
      }

      var10000.printStackTrace();
   }

   public fun getSocketResp(): SocketResp {
      return this.mResp;
   }

   public fun getUserIsOnline(): Boolean {
      return this.mUserIsOnline;
   }

   public fun isPingTimeOut(): Boolean {
      var var1: Boolean;
      if (System.currentTimeMillis() - this.lastCommunicationTime > 20000L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public fun ping() {
      if (this.mManager.getMIsChannelActiveAndAuth()) {
         if (System.currentTimeMillis() - this.lastPingTime >= 1000L) {
            this.lastPingTime = System.currentTimeMillis();

            var var10000: Exception;
            label43: {
               var var6: ByteArray;
               var var10: SocketChannel;
               try {
                  var var1: NetUti = NetUti.INSTANCE;
                  var var2: StringBuilder = new StringBuilder();
                  var2.append("ping: messageSource:");
                  var2.append(this.messageSource);
                  var2.append(" messageDest:");
                  var2.append(this.messageDest);
                  var1.nettLog(var2.toString());
                  var var8: Charset = Charset.forName("UTF-8");
                  Intrinsics.f(var8, "forName(\"UTF-8\")");
                  var var9: ByteArray = "".getBytes(var8);
                  Intrinsics.f(var9, "this as java.lang.String).getBytes(charset)");
                  var6 = var1.packMsg(var9, MsgType.TYPE_PING, this.messageSource, this.messageDest);
                  var10 = this.socketChannel;
               } catch (Exception var5) {
                  var10000 = var5;
                  break label43;
               }

               if (var10 != null && var10 != null) {
                  try {
                     var10.writeAndFlush(var6);
                  } catch (Exception var4) {
                     var10000 = var4;
                     break label43;
                  }
               }

               try {
                  this.updateReadAndWriteTime();
                  return;
               } catch (Exception var3) {
                  var10000 = var3;
               }
            }

            NetUti.INSTANCE.nettLog(var10000.toString());
         }
      }
   }

   public fun removeRespListener(callBack: NettyConnectListener) {
      Intrinsics.g(var1, "callBack");
      this.mManager.removeConnectListener(var1);
   }

   public fun removeRespListener(callback: SocketResListener) {
      Intrinsics.g(var1, "callback");
      this.mResp.removeListener(var1);
   }

   public fun requestHost(callBack: NettyConnectListener?) {
      if (var1 != null) {
         this.mManager.addConnectListener(var1);
      }

      this.getApiService().setNetType();
      var var2: NetUti = NetUti.INSTANCE;
      var var3: StringBuilder = new StringBuilder();
      var3.append(this.getTAG());
      var3.append(" 请求主机地址:");
      var3.append(this.cluster);
      var3.append(" messageSource:");
      var3.append(this.messageSource);
      var2.nettLog(var3.toString());
      this.getApiService().requireHost(this.cluster, new Function1<Pair<? extends java.lang.String, ? extends java.lang.String>, Unit>(this, var1) {
         final NettyConnectListener $callBack;
         final NettyClient this$0;

         {
            super(1);
            this.this$0 = var1;
            this.$callBack = var2;
         }

         public final void invoke(@Nullable Pair<java.lang.String, java.lang.String> var1) {
            if (var1 != null) {
               var var3: NettyClient = this.this$0;
               var var4: java.lang.String = var1.getFirst() as java.lang.String;
               var var5: Int = StringsKt.k(var1.getSecond() as java.lang.String);
               var var2: Int;
               if (var5 != null) {
                  var2 = var5;
               } else {
                  var2 = 8981;
               }

               NettyClient.access$setHost(var3, var4, var2);
               var3.updateReadAndWriteTime();
               var3.connect();
            } else if (this.$callBack != null) {
               this.$callBack.onConnect(false, -1, "获取主机地址失败");
            }
         }
      });
   }

   public fun send(byteArray: ByteArray, listener: SocketResListener?, url: String?) {
      Intrinsics.g(var1, "byteArray");
      if (this.socketChannel != null) {
         if (!this.mManager.getMIsChannelActiveAndAuth()) {
            if (var2 != null) {
               var var10: RespErrCode = RespErrCode.ERR_3;
               var var4: Int = RespErrCode.ERR_3.getCode();
               var3 = var10.getMsg();
               var var11: Charset = Charset.forName("UTF-8");
               Intrinsics.f(var11, "forName(\"UTF-8\")");
               var1 = var3.getBytes(var11);
               Intrinsics.f(var1, "this as java.lang.String).getBytes(charset)");
               var2.onResponse(var4, var1);
            }

            return;
         }

         var var5: NetUti = NetUti.INSTANCE;
         var var6: StringBuilder = new StringBuilder();
         var6.append("发送数据长度 = ");
         var6.append(var1.length);
         var5.nettLog(var6.toString());
         var var15: TopeProto2RequestBody.RequestBody.Builder = TopeProto2RequestBody.RequestBody.newBuilder();
         var15.setToken(TPSKV.INSTANCE.getStudentId());
         var15.setUrl(var3);
         var15.setData(ByteString.copyFrom(var1));
         var1 = var15.build().toByteArray();
         Intrinsics.f(var1, "requestBody.build().toByteArray()");
         var1 = var5.packMsg(var1, MsgType.TYPE_MSG, this.messageSource, this.messageDest);
         if (var2 != null) {
            this.mResp.addListener(var2);
         }

         if (this.socketChannel != null) {
            var var9: ChannelFuture = this.socketChannel.writeAndFlush(var1);
            if (var9 != null) {
               var9.addListener(new c(this, var2));
            }
         }
      } else {
         if (var2 != null) {
            var2.onResponse(RespErrCode.ERR_1.getCode(), null);
         }

         this.mIsConnecting = false;
      }
   }

   public fun setUserIsOnline(isOnline: Boolean) {
      this.mUserIsOnline = var1;
      if (!var1) {
         this.disconnect("用户已退出登陆");
      }
   }

   public fun updateReadAndWriteTime() {
      var var1: Long = System.currentTimeMillis();
      this.communicationTimeDuration = var1 - this.lastCommunicationTime;
      this.lastCommunicationTime = var1;
   }

   companion object Companion private constructor() {
      public fun getInstance(cluster: String, messageSource: Int, callBack: NettyConnectListener?, messageDest_: Int): NettyClient {
         Intrinsics.g(var1, "cluster");
         var var5: TpNetty = TpNetty.INSTANCE;
         if (TpNetty.INSTANCE.getTpNettyClientList().containsKey(var2) && var5.getTpNettyClientList().get(var2) != null) {
            var var6: Any = var5.getTpNettyClientList().get(var2);
            Intrinsics.d(var6);
            return var6 as NettyClient;
         } else {
            return new NettyClient(var2, var1, var3, var4);
         }
      }
   }

   interface ConnectedCallback {
      public abstract fun onConnected() {
      }
   }

   @RequiresApi(24)
   class CustomSNIMatcher(type: Int) : SNIMatcher {
      public override fun matches(serverName: SNIServerName): Boolean {
         return false;
      }
   }
}
