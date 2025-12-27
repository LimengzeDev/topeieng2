package com.tpln.netty.net;

import android.os.Build.VERSION;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

public class MySSLSocketFactory extends SSLSocketFactory {
   static String[] cipherSuites;
   static String[] protocols;
   private SSLSocketFactory defaultFactory;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   static {
      label51: {
         IOException var10000;
         label53: {
            SSLSocket var2;
            try {
               var2 = (SSLSocket)SSLSocketFactory.getDefault().createSocket();
            } catch (IOException var9) {
               var10000 = var9;
               boolean var10001 = false;
               break label53;
            }

            if (var2 == null) {
               break label51;
            }

            int var1;
            String[] var4;
            LinkedList var5;
            try {
               var5 = new LinkedList();
               var4 = var2.getSupportedProtocols();
               var1 = var4.length;
            } catch (IOException var8) {
               var10000 = var8;
               boolean var15 = false;
               break label53;
            }

            for (int var0 = 0; var0 < var1; var0++) {
               String var3 = var4[var0];

               try {
                  if (!var3.toUpperCase().contains("SSL")) {
                     var5.add(var3);
                  }
               } catch (IOException var7) {
                  var10000 = var7;
                  boolean var16 = false;
                  break label53;
               }
            }

            try {
               protocols = var5.toArray(new String[var5.size()]);
               if (VERSION.SDK_INT < 21) {
                  List var14 = Arrays.asList(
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
                  List var12 = Arrays.asList(var2.getSupportedCipherSuites());
                  HashSet var11 = new HashSet(var14);
                  var11.retainAll(var12);
                  HashSet var13 = new HashSet<>(Arrays.asList(var2.getEnabledCipherSuites()));
                  var11.addAll(var13);
                  cipherSuites = var11.toArray(new String[var11.size()]);
               }
               break label51;
            } catch (IOException var6) {
               var10000 = var6;
               boolean var17 = false;
            }
         }

         IOException var10 = var10000;
         throw new RuntimeException(var10);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public MySSLSocketFactory(X509TrustManager var1) {
      SSLContext var3;
      try {
         var3 = SSLContext.getInstance("TLS");
      } catch (GeneralSecurityException var6) {
         boolean var10001 = false;
         throw new AssertionError();
      }

      X509TrustManager[] var7;
      if (var1 != null) {
         X509TrustManager[] var2;
         try {
            var2 = new X509TrustManager[1];
         } catch (GeneralSecurityException var5) {
            boolean var8 = false;
            throw new AssertionError();
         }

         var2[0] = var1;
         var7 = var2;
      } else {
         var7 = null;
      }

      try {
         var3.init(null, var7, null);
         this.defaultFactory = var3.getSocketFactory();
      } catch (GeneralSecurityException var4) {
         boolean var9 = false;
         throw new AssertionError();
      }
   }

   private void upgradeTLS(SSLSocket var1) {
      String[] var2 = protocols;
      if (var2 != null) {
         var1.setEnabledProtocols(var2);
      }

      if (VERSION.SDK_INT < 21) {
         var2 = cipherSuites;
         if (var2 != null) {
            var1.setEnabledCipherSuites(var2);
         }
      }
   }

   @Override
   public Socket createSocket(String var1, int var2) throws IOException, UnknownHostException {
      Socket var3 = this.defaultFactory.createSocket(var1, var2);
      if (var3 instanceof SSLSocket) {
         this.upgradeTLS((SSLSocket)var3);
      }

      return var3;
   }

   @Override
   public Socket createSocket(String var1, int var2, InetAddress var3, int var4) throws IOException, UnknownHostException {
      Socket var5 = this.defaultFactory.createSocket(var1, var2, var3, var4);
      if (var5 instanceof SSLSocket) {
         this.upgradeTLS((SSLSocket)var5);
      }

      return var5;
   }

   @Override
   public Socket createSocket(InetAddress var1, int var2) throws IOException {
      Socket var3 = this.defaultFactory.createSocket(var1, var2);
      if (var3 instanceof SSLSocket) {
         this.upgradeTLS((SSLSocket)var3);
      }

      return var3;
   }

   @Override
   public Socket createSocket(InetAddress var1, int var2, InetAddress var3, int var4) throws IOException {
      Socket var5 = this.defaultFactory.createSocket(var1, var2, var3, var4);
      if (var5 instanceof SSLSocket) {
         this.upgradeTLS((SSLSocket)var5);
      }

      return var5;
   }

   @Override
   public Socket createSocket(Socket var1, String var2, int var3, boolean var4) throws IOException {
      var1 = this.defaultFactory.createSocket(var1, var2, var3, var4);
      if (var1 instanceof SSLSocket) {
         this.upgradeTLS((SSLSocket)var1);
      }

      return var1;
   }

   @Override
   public String[] getDefaultCipherSuites() {
      return cipherSuites;
   }

   @Override
   public String[] getSupportedCipherSuites() {
      return cipherSuites;
   }
}
