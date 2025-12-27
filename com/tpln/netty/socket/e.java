package com.tpln.netty.socket;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.Future;

// $VF: synthetic class
public final class e implements ChannelFutureListener {
   public static final e a = new e();

   public final void operationComplete(Future var1) {
      NettyClient.c((ChannelFuture)var1);
   }
}
