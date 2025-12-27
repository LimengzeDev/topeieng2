package com.tpln.netty.socket;

import io.netty.channel.ChannelFuture;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;

// $VF: synthetic class
public final class b implements GenericFutureListener {
   public final ChannelFuture a;
   public final ConnectionWatchdog b;

   public final void operationComplete(Future var1) {
      ConnectionWatchdog.a(this.a, this.b, var1);
   }
}
