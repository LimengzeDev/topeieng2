package com.tpln.netty.socket

import android.os.Handler
import android.os.Looper
import com.tpln.netty.util.NetUti
import java.util.ArrayList
import kotlin.jvm.internal.Intrinsics

class SocketResp {
   private final val mListeners: MutableList<SocketResListener> = new ArrayList()


   @JvmStatic
   fun `dispatchResp$lambda-4$lambda-3$lambda-2`(var0: SocketResListener, var1: ByteArray) {
      Intrinsics.g(var0, "$callBack");
      Intrinsics.g(var1, "$resp");
      var0.onResponse(0, var1);
   }

   public fun addListener(listener: SocketResListener) {
      Intrinsics.g(var1, "listener");
      var var4: java.util.List = this.mListeners;
      synchronized (this.mListeners){} // $VF: monitorenter 
      var var3: Boolean = false;

      label44: {
         var var10000: java.lang.Throwable;
         label43: {
            var var5: java.util.Iterator;
            try {
               var5 = this.mListeners.iterator();
            } catch (java.lang.Throwable var8) {
               var10000 = var8;
               break label43;
            }

            while (true) {
               var var2: Boolean = var3;

               label39: {
                  try {
                     if (!var5.hasNext()) {
                        break label39;
                     }

                     if ((var5.next() as SocketResListener).getMTag() != var1.getMTag()) {
                        continue;
                     }
                  } catch (java.lang.Throwable var9) {
                     var10000 = var9;
                     break;
                  }

                  var2 = true;
               }

               if (!var2) {
                  try {
                     var1.setMAddTime(System.currentTimeMillis());
                     this.mListeners.add(var1);
                  } catch (java.lang.Throwable var7) {
                     var10000 = var7;
                     break;
                  }
               }

               try {
                  break label44;
               } catch (java.lang.Throwable var6) {
                  var10000 = var6;
                  break;
               }
            }
         }

         // $VF: monitorexit
         throw var10000;
      }

      // $VF: monitorexit
   }

   public fun clearListener() {
      this.mListeners.clear();
   }

   public fun dispatchResp(url: String, resp: ByteArray) {
      Intrinsics.g(var1, "url");
      Intrinsics.g(var2, "resp");
      var var3: java.util.List = this.mListeners;
      synchronized (this.mListeners){} // $VF: monitorenter 

      label41: {
         var var10000: java.lang.Throwable;
         label40: {
            var var23: java.util.Iterator;
            try {
               var var5: NetUti = NetUti.INSTANCE;
               var var4: StringBuilder = new StringBuilder();
               var4.append("receive ser Msg - mListeners size == ");
               var4.append(this.mListeners.size());
               var5.nettLog(var4.toString());
               var23 = this.mListeners.iterator();
            } catch (java.lang.Throwable var9) {
               var10000 = var9;
               break label40;
            }

            while (true) {
               try {
                  while (var23.hasNext()) {
                     var var6: SocketResListener = var23.next() as SocketResListener;
                     if (Intrinsics.b(var6.getUrl(), var1)) {
                        new Handler(Looper.getMainLooper()).post(new g(var6, var2));
                        if (var6.getOnce()) {
                           var23.remove();
                        }
                     }
                  }
               } catch (java.lang.Throwable var10) {
                  var10000 = var10;
                  break;
               }

               try {
                  break label41;
               } catch (java.lang.Throwable var8) {
                  var10000 = var8;
                  break;
               }
            }
         }

         // $VF: monitorexit
         throw var10000;
      }

      // $VF: monitorexit
   }

   public fun removeListener(listener: SocketResListener) {
      Intrinsics.g(var1, "listener");
      var var2: java.util.List = this.mListeners;
      synchronized (this.mListeners){} // $VF: monitorenter 

      label38: {
         var var10000: java.lang.Throwable;
         label37: {
            var var3: java.util.Iterator;
            try {
               var3 = this.mListeners.iterator();
            } catch (java.lang.Throwable var5) {
               var10000 = var5;
               break label37;
            }

            while (true) {
               try {
                  while (var3.hasNext()) {
                     if (Intrinsics.b(var3.next() as SocketResListener, var1)) {
                        var3.remove();
                     }
                  }
               } catch (java.lang.Throwable var6) {
                  var10000 = var6;
                  break;
               }

               try {
                  break label38;
               } catch (java.lang.Throwable var4) {
                  var10000 = var4;
                  break;
               }
            }
         }

         // $VF: monitorexit
         throw var10000;
      }

      // $VF: monitorexit
   }
}
