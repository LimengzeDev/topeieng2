package com.tpln.netty.socket

import com.tpln.netty.RepCode
import com.tpln.netty.TpNetty
import com.tpln.netty.pd.TopeProto2ResponseBody
import com.tpln.netty.util.NetUti
import io.netty.channel.Channel
import io.netty.channel.ChannelHandlerContext
import io.netty.channel.SimpleChannelInboundHandler
import java.nio.charset.Charset
import kotlin.jvm.internal.Intrinsics

class NettyClientHandler(messageSource: Int, mManager: NettyClientHandlerManager) : SimpleChannelInboundHandler<byte[]> {
   private final val mManager: NettyClientHandlerManager
   private final val messageSource: Int

   init {
      Intrinsics.g(var2, "mManager");
      super();
      this.messageSource = var1;
      this.mManager = var2;
   }

   private fun decode(da: ByteArray) {
      var var10000: Exception;
      label273: {
         var var48: java.lang.String;
         label260: {
            try {
               if (var1.length == 36) {
                  var48 = new java.lang.String(ArraysKt.l(var1, 33, var1.length), Charsets.b);
                  if (Intrinsics.b(var48, RepCode.C102.getCode())) {
                     return;
                  }
                  break label260;
               }
            } catch (Exception var38) {
               var10000 = var38;
               break label273;
            }

            try {
               if (var1.length < 33) {
                  NetUti.INSTANCE.nettLog("receive ser Msg but size < 33");
                  return;
               }
            } catch (Exception var37) {
               var10000 = var37;
               break label273;
            }

            try {
               var var3: NetUti = NetUti.INSTANCE;
               var var6: StringBuilder = new StringBuilder();
               var6.append("receive ser Msg size == ");
               var6.append(var1.length);
               var6.append(",content=");
               var var4: Charset = Charsets.b;
               var6.append(new java.lang.String(var1, Charsets.b));
               var3.nettLog(var6.toString());
               var39 = TopeProto2ResponseBody.ResponseBody.parseFrom(ArraysKt.l(var1, 33, var1.length));
               var var7: StringBuilder = new StringBuilder();
               var7.append("receive ser Msg - url == ");
               var7.append(var39.getUrl());
               var7.append(" , code == ");
               var7.append(var39.getCode());
               var7.append(" , message == ");
               var7.append(var39.getMessage());
               var7.append(" , dataSize == ");
               var7.append(var39.getData().size());
               var7.append(", data == ");
               var var59: ByteArray = var39.getData().toByteArray();
               Intrinsics.f(var59, "resp.data.toByteArray()");
               var7.append(new java.lang.String(var59, var4));
               var3.nettLog(var7.toString());
               var46 = TpNetty.INSTANCE.getNettyClient(this.messageSource);
            } catch (Exception var36) {
               var10000 = var36;
               break label273;
            }

            if (var46 == null) {
               return;
            }

            var var54: SocketResp;
            try {
               var54 = var46.getSocketResp();
            } catch (Exception var35) {
               var10000 = var35;
               break label273;
            }

            if (var54 == null) {
               return;
            }

            try {
               var48 = var39.getUrl();
               Intrinsics.f(var48, "resp.url");
               var1 = var39.getData().toByteArray();
               Intrinsics.f(var1, "resp.data.toByteArray()");
               var54.dispatchResp(var48, var1);
               return;
            } catch (Exception var34) {
               var10000 = var34;
               break label273;
            }
         }

         var var57: Int;
         label274: {
            try {
               var42 = RepCode.C101;
               if (Intrinsics.b(var48, RepCode.C101.getCode())) {
                  var var51: NetUti = NetUti.INSTANCE;
                  var var56: StringBuilder = new StringBuilder();
                  var56.append("self=");
                  var56.append(this.hashCode());
                  var56.append("-manager:");
                  var56.append(Integer.valueOf(this.mManager.hashCode()));
                  var51.nettLog(var56.toString());
                  this.mManager.setMIsChannelActiveAndAuth(true);
                  var52 = this.mManager;
                  var57 = StringsKt.k(var42.getCode());
                  break label274;
               }
            } catch (Exception var33) {
               var10000 = var33;
               break label273;
            }

            label263: {
               try {
                  var43 = RepCode.C103;
                  if (Intrinsics.b(var48, RepCode.C103.getCode())) {
                     break label263;
                  }
               } catch (Exception var32) {
                  var10000 = var32;
                  break label273;
               }

               try {
                  var43 = RepCode.C104;
                  if (Intrinsics.b(var48, RepCode.C104.getCode())) {
                     break label263;
                  }
               } catch (Exception var31) {
                  var10000 = var31;
                  break label273;
               }

               try {
                  var43 = RepCode.C105;
                  if (Intrinsics.b(var48, RepCode.C105.getCode())) {
                     break label263;
                  }
               } catch (Exception var30) {
                  var10000 = var30;
                  break label273;
               }

               try {
                  var43 = RepCode.C106;
                  if (Intrinsics.b(var48, RepCode.C106.getCode())) {
                     break label263;
                  }
               } catch (Exception var29) {
                  var10000 = var29;
                  break label273;
               }

               try {
                  var43 = RepCode.C107;
                  if (Intrinsics.b(var48, RepCode.C107.getCode())) {
                     break label263;
                  }
               } catch (Exception var28) {
                  var10000 = var28;
                  break label273;
               }

               try {
                  var43 = RepCode.C108;
                  if (Intrinsics.b(var48, RepCode.C108.getCode())) {
                     break label263;
                  }
               } catch (Exception var27) {
                  var10000 = var27;
                  break label273;
               }

               try {
                  var43 = RepCode.C109;
                  if (Intrinsics.b(var48, RepCode.C109.getCode())) {
                     break label263;
                  }
               } catch (Exception var26) {
                  var10000 = var26;
                  break label273;
               }

               try {
                  var43 = RepCode.C110;
                  if (Intrinsics.b(var48, RepCode.C110.getCode())) {
                     break label263;
                  }
               } catch (Exception var25) {
                  var10000 = var25;
                  break label273;
               }

               try {
                  var43 = RepCode.C111;
                  if (Intrinsics.b(var48, RepCode.C111.getCode())) {
                     break label263;
                  }
               } catch (Exception var24) {
                  var10000 = var24;
                  break label273;
               }

               try {
                  var43 = RepCode.C112;
                  if (Intrinsics.b(var48, RepCode.C112.getCode())) {
                     break label263;
                  }
               } catch (Exception var23) {
                  var10000 = var23;
                  break label273;
               }

               try {
                  var43 = RepCode.C113;
                  if (Intrinsics.b(var48, RepCode.C113.getCode())) {
                     break label263;
                  }
               } catch (Exception var22) {
                  var10000 = var22;
                  break label273;
               }

               try {
                  var43 = RepCode.C114;
                  if (Intrinsics.b(var48, RepCode.C114.getCode())) {
                     break label263;
                  }
               } catch (Exception var21) {
                  var10000 = var21;
                  break label273;
               }

               try {
                  var43 = RepCode.C115;
                  if (Intrinsics.b(var48, RepCode.C115.getCode())) {
                     break label263;
                  }
               } catch (Exception var20) {
                  var10000 = var20;
                  break label273;
               }

               try {
                  var43 = RepCode.C116;
                  if (Intrinsics.b(var48, RepCode.C116.getCode())) {
                     break label263;
                  }
               } catch (Exception var19) {
                  var10000 = var19;
                  break label273;
               }

               try {
                  var43 = RepCode.C117;
                  if (Intrinsics.b(var48, RepCode.C117.getCode())) {
                     break label263;
                  }
               } catch (Exception var18) {
                  var10000 = var18;
                  break label273;
               }

               try {
                  var43 = RepCode.C118;
                  if (Intrinsics.b(var48, RepCode.C118.getCode())) {
                     break label263;
                  }
               } catch (Exception var17) {
                  var10000 = var17;
                  break label273;
               }

               var43 = null;
            }

            if (var43 != null) {
               try {
                  if (var43 != RepCode.C115) {
                     this.mManager.setMIsChannelActiveAndAuth(false);
                  }
               } catch (Exception var12) {
                  var10000 = var12;
                  break label273;
               }

               label167: {
                  try {
                     if (var43 != RepCode.C106) {
                        break label167;
                     }

                     var49 = TpNetty.INSTANCE.getNettyClient(this.messageSource);
                  } catch (Exception var16) {
                     var10000 = var16;
                     break label273;
                  }

                  if (var49 != null) {
                     try {
                        var49.backReadAndWriteTime();
                     } catch (Exception var11) {
                        var10000 = var11;
                        break label273;
                     }
                  }
               }

               try {
                  var55 = this.mManager;
                  var50 = StringsKt.k(var43.getCode());
               } catch (Exception var10) {
                  var10000 = var10;
                  break label273;
               }

               var var2: Int;
               if (var50 != null) {
                  try {
                     var2 = var50;
                  } catch (Exception var9) {
                     var10000 = var9;
                     break label273;
                  }
               } else {
                  var2 = 0;
               }

               try {
                  var55.callBackResult(false, var2, var43.getMsg());
                  if (var43 != RepCode.C118 && var43 != RepCode.C116) {
                     return;
                  }
               } catch (Exception var15) {
                  var10000 = var15;
                  break label273;
               }

               try {
                  TpNetty.INSTANCE.logOut();
               } catch (Exception var8) {
                  var10000 = var8;
                  break label273;
               }
            }

            return;
         }

         var var45: Int;
         if (var57 != null) {
            try {
               var45 = var57;
            } catch (Exception var14) {
               var10000 = var14;
               break label273;
            }
         } else {
            var45 = 101;
         }

         try {
            var52.callBackResult(true, var45, var42.getMsg());
         } catch (Exception var13) {
            var10000 = var13;
            break label273;
         }

         return;
      }

      var10000.printStackTrace();
      var var44: NetUti = NetUti.INSTANCE;
      var var53: StringBuilder = new StringBuilder();
      var53.append("netty exception ");
      var53.append(var10000.getMessage());
      var44.nettLog(var53.toString());
   }

   @Throws(java/lang/Exception::class)
   public open fun channelActive(ctx: ChannelHandlerContext) {
      Intrinsics.g(var1, "ctx");
      super.channelActive(var1);
      this.mManager.setMIsChannelActive(true);
      NetUti.INSTANCE.nettLog("服务端回调连接成功channelActive");
   }

   @Throws(java/lang/Exception::class)
   public open fun channelInactive(ctx: ChannelHandlerContext) {
      Intrinsics.g(var1, "ctx");
      super.channelInactive(var1);
      this.mManager.setMIsChannelActive(false);
      var var3: NetUti = NetUti.INSTANCE;
      NetUti.INSTANCE.nettLog("channelInactive");
      var var4: TpNetty = TpNetty.INSTANCE;
      var var2: NettyClient = TpNetty.INSTANCE.getNettyClient(this.messageSource);
      if (var2 != null) {
         var2.disconnect("channelInactive");
      }

      Thread.sleep(3000L);
      var3.nettLog("重连");
      this.mManager.callBackResult(false, -1, "与服务端断开 channelInactive");
      var var5: NettyClient = var4.getNettyClient(this.messageSource);
      if (var5 != null) {
         var5.connect();
      }
   }

   protected open fun channelRead0(channelHandlerContext: ChannelHandlerContext, baseMsg: ByteArray) {
      Intrinsics.g(var1, "channelHandlerContext");
      Intrinsics.g(var2, "baseMsg");
      var var3: NettyClient = TpNetty.INSTANCE.getNettyClient(this.messageSource);
      if (var3 != null) {
         var3.updateReadAndWriteTime();
      }

      this.decode(var2);
   }

   public open fun exceptionCaught(ctx: ChannelHandlerContext, cause: Throwable) {
      Intrinsics.g(var1, "ctx");
      Intrinsics.g(var2, "cause");
      var var3: NetUti = NetUti.INSTANCE;
      NetUti.INSTANCE.nettLog("出现异常了。。。。。。。。。。。。。");
      var2.printStackTrace();
      var var6: java.lang.String = var2.getMessage();
      Intrinsics.d(var6);
      var3.nettLog(var6);
      var var7: Channel = var1.channel();
      if (var7 != null && var7.isActive()) {
         var1.close();
      }

      this.mManager.callBackResult(false, -1, "出现异常了 exceptionCaught");
      this.mManager.setMIsChannelActive(false);
      var var4: TpNetty = TpNetty.INSTANCE;
      var var8: NettyClient = TpNetty.INSTANCE.getNettyClient(this.messageSource);
      if (var8 != null) {
         var8.disconnect("异常重连");
      }

      var var5: NettyClient = var4.getNettyClient(this.messageSource);
      if (var5 != null) {
         var5.connect();
      }
   }
}
