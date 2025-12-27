package com.tpln.netty.socket

import android.app.Application
import io.netty.resolver.AddressResolver
import io.netty.resolver.AddressResolverGroup
import io.netty.util.concurrent.EventExecutor
import java.net.InetSocketAddress

class AliHttpDnsResolverGroup(context: Application?) : AddressResolverGroup<InetSocketAddress> {
   private final val context: Application?

   init {
      this.context = var1;
   }

   protected open fun newResolver(executor: EventExecutor?): AddressResolver<InetSocketAddress> {
      return new AliHttpDnsResolver(this.context, var1);
   }
}
