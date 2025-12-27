package com.tpln.netty.net;

import java.security.cert.X509Certificate;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

public class MyTrustManager {
   public static HostnameVerifier getHostnameVerifier() {
      return new HostnameVerifier() {
         @Override
         public boolean verify(String var1, SSLSession var2) {
            return true;
         }
      };
   }

   public static SSLSocketFactory getSSLSocketFactory() {
      try {
         return new MySSLSocketFactory(getX509TrustManager());
      } catch (Exception var1) {
         throw new RuntimeException(var1);
      }
   }

   public static X509TrustManager getX509TrustManager() {
      return new X509TrustManager() {
         @Override
         public void checkClientTrusted(X509Certificate[] var1, String var2) {
         }

         @Override
         public void checkServerTrusted(X509Certificate[] var1, String var2) {
         }

         @Override
         public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
         }
      };
   }
}
