package com.tpln.deepread.utilsremote

import android.os.Build.VERSION
import java.io.IOException
import java.net.InetAddress
import java.net.Socket
import java.util.Arrays
import java.util.HashSet
import java.util.LinkedList
import javax.net.ssl.SSLSocket
import javax.net.ssl.SSLSocketFactory
import javax.net.ssl.X509TrustManager
import kotlin.jvm.internal.Intrinsics

class SSLSocketFactoryCompat(tm: X509TrustManager?) : SSLSocketFactory {
   @JvmStatic
   public SSLSocketFactoryCompat.Companion Companion = new SSLSocketFactoryCompat.Companion(null);
   @JvmStatic
   private java.lang.String[] cipherSuites;
   @JvmStatic
   private java.lang.String[] protocols;

   private final var defaultFactory: SSLSocketFactory?

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @JvmStatic
   fun {
      var var10000: IOException;
      label56: {
         var var2: Socket;
         try {
            var2 = SSLSocketFactory.getDefault().createSocket();
         } catch (IOException var11) {
            var10000 = var11;
            break label56;
         }

         label53:
         if (var2 != null) {
            var var1: Int;
            var var4: LinkedList;
            var var5: Array<java.lang.String>;
            try {
               var2 = var2;
               var4 = new LinkedList();
               var5 = var2.getSupportedProtocols();
               Intrinsics.f(var5, "socket.supportedProtocols");
               var1 = var5.length;
            } catch (IOException var9) {
               var10000 = var9;
               break label53;
            }

            for (int var0 = 0; var0 < var1; var0++) {
               var var3: java.lang.String = var5[var0];

               try {
                  Intrinsics.f(var3, "protocol");
                  var var6: java.lang.String = var3.toUpperCase();
                  Intrinsics.f(var6, "this as java.lang.String).toUpperCase()");
                  if (!StringsKt.P(var6, "SSL", false, 2, null)) {
                     var4.add(var3);
                  }
               } catch (IOException var8) {
                  var10000 = var8;
                  break label53;
               }
            }

            try {
               var var17: Array<Any> = var4.toArray(new java.lang.String[0]);
               Intrinsics.e(var17, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
               protocols = var17 as java.lang.String[];
               if (VERSION.SDK_INT < 21) {
                  var var20: java.util.List = Arrays.asList(
                     "TLS_RSA_WITH_AES_256_GCM_SHA384",
                     "TLS_RSA_WITH_AES_128_GCM_SHA256",
                     "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256",
                     "TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256",
                     "TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384",
                     "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256",
                     "TLS_ECHDE_RSA_WITH_AES_128_GCM_SHA256",
                     "TLS_RSA_WITH_3DES_EDE_CBC_SHA",
                     "TLS_RSA_WITH_AES_128_CBC_SHA",
                     "TLS_RSA_WITH_AES_256_CBC_SHA",
                     "TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA",
                     "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA",
                     "TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA",
                     "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA"
                  );
                  var var18: Array<java.lang.String> = var2.getSupportedCipherSuites();
                  var var22: java.util.List = Arrays.asList(Arrays.copyOf(var18, var18.length));
                  var var19: HashSet = new HashSet(var20);
                  Intrinsics.f(var22, "availableCiphers");
                  var19.retainAll(var22);
                  var var13: Array<java.lang.String> = var2.getEnabledCipherSuites();
                  var19.addAll(new HashSet<>(Arrays.asList(Arrays.copyOf(var13, var13.length))));
                  var var14: Array<Any> = var19.toArray(new java.lang.String[0]);
                  Intrinsics.e(var14, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                  cipherSuites = var14 as java.lang.String[];
               }

               return;
            } catch (IOException var7) {
               var10000 = var7;
            }
         } else {
            try {
               throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            } catch (IOException var10) {
               var10000 = var10;
            }
         }
      }

      throw new RuntimeException(var10000);
   }


   private fun upgradeTLS(ssl: SSLSocket) {
   }

   @Throws(java/io/IOException::class, java/net/UnknownHostException::class)
   public override fun createSocket(host: String, port: Int): Socket {
      return null;
   }

   @Throws(java/io/IOException::class, java/net/UnknownHostException::class)
   public override fun createSocket(host: String, port: Int, localHost: InetAddress, localPort: Int): Socket {
      return null;
   }

   @Throws(java/io/IOException::class)
   public override fun createSocket(host: InetAddress, port: Int): Socket {
      return null;
   }

   @Throws(java/io/IOException::class)
   public override fun createSocket(address: InetAddress, port: Int, localAddress: InetAddress, localPort: Int): Socket {
      return null;
   }

   @Throws(java/io/IOException::class)
   public override fun createSocket(s: Socket, host: String, port: Int, autoClose: Boolean): Socket {
      return null;
   }

   public override fun getDefaultCipherSuites(): Array<String> {
      return null;
   }

   public override fun getSupportedCipherSuites(): Array<String> {
      return null;
   }

   companion object Companion private constructor() {
      public final var cipherSuites: Array<String>?
         internal set
      public final var protocols: Array<String>?
         internal set

   }
}
