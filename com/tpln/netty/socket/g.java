package com.tpln.netty.socket;

// $VF: synthetic class
public final class g implements Runnable {
   public final SocketResListener a;
   public final byte[] b;

   @Override
   public final void run() {
      SocketResp.a(this.a, this.b);
   }
}
