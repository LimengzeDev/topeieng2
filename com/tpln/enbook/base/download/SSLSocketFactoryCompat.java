package com.tpln.enbook.base.download;

import android.os.Build.VERSION;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

public class SSLSocketFactoryCompat extends SSLSocketFactory {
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
            String[] var3;
            LinkedList var4;
            try {
               var4 = new LinkedList();
               var3 = var2.getSupportedProtocols();
               var1 = var3.length;
            } catch (IOException var8) {
               var10000 = var8;
               boolean var15 = false;
               break label53;
            }

            for (int var0 = 0; var0 < var1; var0++) {
               String var5 = var3[var0];

               try {
                  if (!var5.toUpperCase().contains("SSL")) {
                     var4.add(var5);
                  }
               } catch (IOException var7) {
                  var10000 = var7;
                  boolean var16 = false;
                  break label53;
               }
            }

            try {
               protocols = var4.toArray(new String[var4.size()]);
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

   public SSLSocketFactoryCompat(X509TrustManager var1) {
   }

   private void upgradeTLS(SSLSocket var1) {
   }

   @Override
   public Socket createSocket(String var1, int var2) throws IOException, UnknownHostException {
      return null;
   }

   @Override
   public Socket createSocket(String var1, int var2, InetAddress var3, int var4) throws IOException, UnknownHostException {
      return null;
   }

   @Override
   public Socket createSocket(InetAddress var1, int var2) throws IOException {
      return null;
   }

   @Override
   public Socket createSocket(InetAddress var1, int var2, InetAddress var3, int var4) throws IOException {
      return null;
   }

   @Override
   public Socket createSocket(Socket var1, String var2, int var3, boolean var4) throws IOException {
      return null;
   }

   @Override
   public String[] getDefaultCipherSuites() {
      return null;
   }

   @Override
   public String[] getSupportedCipherSuites() {
      return null;
   }
}
