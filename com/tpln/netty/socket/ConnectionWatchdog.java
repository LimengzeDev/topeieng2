package com.tpln.netty.socket

import com.tpln.netty.TpNetty
import com.tpln.netty.util.NetUti
import io.netty.bootstrap.Bootstrap
import io.netty.channel.Channel
import io.netty.channel.ChannelFuture
import io.netty.channel.ChannelHandler
import io.netty.channel.ChannelHandlerContext
import io.netty.channel.ChannelInboundHandlerAdapter
import io.netty.channel.ChannelInitializer
import io.netty.channel.ChannelPipeline
import io.netty.channel.ChannelHandler.Sharable
import io.netty.channel.socket.SocketChannel
import io.netty.util.Timeout
import io.netty.util.Timer
import io.netty.util.TimerTask
import io.netty.util.concurrent.Future
import java.util.Arrays
import java.util.Objects
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull

@Sharable
abstract class ConnectionWatchdog : ChannelInboundHandlerAdapter, TimerTask, ChannelHandlerHolder, ReconnectSuccessHolder {
   private final var attempts: Int
   private final val bootstrap: Bootstrap
   private final val host: String
   private final val messageSource: Int
   private final val port: Int
   private final val reconnect: Boolean
   private final val timer: Timer?

   open fun ConnectionWatchdog(var1: Bootstrap, var2: Timer?, var3: Int, var4: java.lang.String, var5: Boolean, var6: Int) {
      Intrinsics.g(var1, "bootstrap");
      Intrinsics.g(var4, "host");
      super();
      this.bootstrap = var1;
      this.timer = var2;
      this.port = var3;
      this.host = var4;
      this.reconnect = var5;
      this.messageSource = var6;
   }

   @JvmStatic
   fun `run$lambda-1`(var0: ChannelFuture, var1: ConnectionWatchdog, var2: Future) {
      Intrinsics.g(var0, "$future");
      Intrinsics.g(var1, "this$0");
      if (!var2.isSuccess()) {
         NetUti.INSTANCE.nettLog("reconnect fail");
         Objects.requireNonNull(var2, "null cannot be cast to non-null type io.netty.channel.ChannelFuture");
         (var2 as ChannelFuture).channel().pipeline().fireChannelInactive();
      } else {
         var var3: Channel = var0.channel();
         Objects.requireNonNull(var3, "null cannot be cast to non-null type io.netty.channel.socket.SocketChannel");
         var1.reconnectSuccess(var3 as SocketChannel);
         NetUti.INSTANCE.nettLog("reconnect success");
      }
   }

   public open fun channelActive(ctx: ChannelHandlerContext?) {
      super.channelActive(var1);
      var var3: NettyClient = TpNetty.INSTANCE.getNettyClient(this.messageSource);
      var var2: Boolean = true;
      if (var3 == null || !var3.getUserIsOnline()) {
         var2 = false;
      }

      if (var2) {
         this.attempts = 0;
         if (var1 != null) {
            var1.fireChannelActive();
         }
      }
   }

   public open fun channelInactive(ctx: ChannelHandlerContext?) {
      super.channelInactive(var1);
      if (this.timer != null) {
         this.timer.stop();
      }

      var var4: NettyClient = TpNetty.INSTANCE.getNettyClient(this.messageSource);
      var var2: Boolean = true;
      if (var4 == null || !var4.getUserIsOnline()) {
         var2 = false;
      }

      if (var2) {
         if (this.reconnect) {
            NetUti.INSTANCE.nettLog("channelInactive，will reconnect");
         }

         if (var1 != null) {
            var1.fireChannelInactive();
         }
      }
   }

   public open fun exceptionCaught(ctx: ChannelHandlerContext?, cause: Throwable?) {
      var var3: Channel;
      if (var1 != null) {
         var3 = var1.channel();
      } else {
         var3 = null;
      }

      if (var3 != null && var3.isActive()) {
         var1.close();
      }
   }

   public open fun run(p0: Timeout?) {
      label43: {
         var var7: NettyClient = TpNetty.INSTANCE.getNettyClient(this.messageSource);
         var var2: Boolean = true;
         if (var7 == null || !var7.getUserIsOnline()) {
            var2 = false;
         }

         if (var2) {
            var var8: Bootstrap = this.bootstrap;
            synchronized (this.bootstrap){} // $VF: monitorenter 

            try {
               this.bootstrap.handler(new ChannelInitializer<Channel>(this) {
                  final ConnectionWatchdog this$0;

                  {
                     this.this$0 = var1;
                  }

                  protected void initChannel(@NotNull Channel var1) {
                     Intrinsics.g(var1, "ch");
                     var var3: ChannelPipeline = var1.pipeline();
                     var var2: Array<ChannelHandler> = this.this$0.handlers();
                     var3.addLast(Arrays.copyOf(var2, var2.length));
                  }
               });
               var var9: ChannelFuture = this.bootstrap.connect(this.host, this.port);
            } catch (java.lang.Throwable var5) {
               // $VF: monitorexit
            }

            // $VF: monitorexit
         }
      }
   }
}
