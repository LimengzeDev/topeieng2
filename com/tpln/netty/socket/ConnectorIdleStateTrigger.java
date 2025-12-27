package com.tpln.netty.socket

import com.tpln.netty.TpNetty
import io.netty.channel.ChannelHandlerContext
import io.netty.channel.ChannelInboundHandlerAdapter
import io.netty.channel.ChannelHandler.Sharable
import io.netty.handler.timeout.IdleState
import io.netty.handler.timeout.IdleStateEvent

@Sharable
class ConnectorIdleStateTrigger(messageSource: Int) : ChannelInboundHandlerAdapter {
   private final val messageSource: Int

   init {
      this.messageSource = var1;
   }

   public open fun userEventTriggered(ctx: ChannelHandlerContext?, evt: Any?) {
      super.userEventTriggered(var1, var2);
      if (var2 is IdleStateEvent) {
         var var4: TpNetty = TpNetty.INSTANCE;
         var var5: NettyClient = TpNetty.INSTANCE.getNettyClient(this.messageSource);
         var var3: Boolean = true;
         if (var5 == null || !var5.getUserIsOnline()) {
            var3 = false;
         }

         if (var3) {
            if ((var2 as IdleStateEvent).state() === IdleState.WRITER_IDLE) {
               var var6: NettyClient = var4.getNettyClient(this.messageSource);
               if (var6 != null) {
                  var6.ping();
               }
            }

            var var7: IdleState = IdleState.READER_IDLE;
            return;
         }
      }

      super.userEventTriggered(var1, var2);
   }
}
