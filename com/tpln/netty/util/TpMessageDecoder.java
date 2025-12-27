package com.tpln.netty.util

import io.netty.buffer.ByteBuf
import io.netty.channel.ChannelHandlerContext
import io.netty.handler.codec.ByteToMessageDecoder
import java.nio.ByteBuffer

class TpMessageDecoder : ByteToMessageDecoder {
   protected open fun decode(ctx: ChannelHandlerContext?, byf: ByteBuf?, out: MutableList<Any>?) {
      if (var2 != null && var1 != null && var2.readableBytes() >= 4) {
         var2.markReaderIndex();
         var var4: Int = var2.readInt();
         var var5: ByteArray = ByteBuffer.allocate(4).putInt(var4).array();
         if (var4 < 0) {
            var1.close();
         }

         if (var2.readableBytes() < var4) {
            var2.resetReaderIndex();
         } else {
            var var6: ByteArray = new byte[var4];
            var2.readBytes(var6);
            var var8: ByteArray = new byte[var4 + 4];
            System.arraycopy(var5, 0, var8, 0, 4);
            System.arraycopy(var6, 0, var8, 4, var4);
            if (var3 != null) {
               try {
                  var3.add(var8);
               } catch (Exception var7) {
                  var1.close();
               }
            }
         }
      }
   }
}
