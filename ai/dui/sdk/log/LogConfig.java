package ai.dui.sdk.log;

import android.content.Context;
import java.io.File;

public class LogConfig {
   public final String apiKey;
   public final String apiSecret;
   public final int cacheDays;
   public final int consoleLogLevel;
   public final int delayTime;
   public final String deviceId;
   public final String fileLogDir;
   public final int fileLogLevel;
   public final int intervalTime;
   public final String outputCacheDir;
   public final boolean salvageEnabled;

   private LogConfig(LogConfig.Builder var1) {
      this.consoleLogLevel = var1.a;
      this.fileLogLevel = var1.b;
      this.fileLogDir = var1.c;
      this.outputCacheDir = var1.d;
      this.apiKey = var1.e;
      this.apiSecret = var1.f;
      this.deviceId = var1.g;
      this.salvageEnabled = var1.h;
      this.intervalTime = var1.i;
      this.delayTime = var1.j;
      this.cacheDays = var1.k;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder("LogConfig{consoleLogLevel=");
      var1.append(this.consoleLogLevel);
      var1.append(", fileLogLevel=");
      var1.append(this.fileLogLevel);
      var1.append(", fileLogDir='");
      var1.append(this.fileLogDir);
      var1.append('\'');
      var1.append(", outputCacheDir='");
      var1.append(this.outputCacheDir);
      var1.append('\'');
      var1.append(", appId='");
      var1.append(this.apiKey);
      var1.append('\'');
      var1.append(", deviceId='");
      var1.append(this.deviceId);
      var1.append('\'');
      var1.append(", salvageEnabled=");
      var1.append(this.salvageEnabled);
      var1.append(", intervalTime=");
      var1.append(this.intervalTime);
      var1.append(", delayTime=");
      var1.append(this.delayTime);
      var1.append('}');
      return var1.toString();
   }

   public static class Builder {
      private int a;
      private int b;
      private String c;
      private String d;
      private String e;
      private String f;
      private String g;
      private boolean h;
      private int i;
      private int j;
      private int k;

      public Builder(Context var1) {
         File var2;
         label11: {
            super();
            this.a = 0;
            this.b = 2;
            this.e = null;
            this.f = null;
            this.g = null;
            this.h = false;
            this.i = 600000;
            this.j = 30000;
            File var3 = var1.getExternalCacheDir();
            if (var3 != null) {
               var2 = var3;
               if (var3.canWrite()) {
                  break label11;
               }
            }

            var2 = var1.getCacheDir();
         }

         this.c = new File(var2, "alog").getAbsolutePath();
         this.d = new File(var2, "alog-output-cache").getAbsolutePath();
      }

      public LogConfig build() {
         return new LogConfig(this, (byte)0);
      }

      public LogConfig.Builder setApiKey(String var1) {
         this.e = var1;
         return this;
      }

      public LogConfig.Builder setApiSecret(String var1) {
         this.f = var1;
         return this;
      }

      public LogConfig.Builder setCacheDays(int var1) {
         this.k = var1;
         return this;
      }

      public LogConfig.Builder setConsoleLogLevel(int var1) {
         this.a = var1;
         return this;
      }

      public LogConfig.Builder setDelayTime(int var1) {
         this.j = var1;
         return this;
      }

      public LogConfig.Builder setDeviceId(String var1) {
         this.g = var1;
         return this;
      }

      public LogConfig.Builder setFileLogDir(String var1) {
         this.c = var1;
         return this;
      }

      public LogConfig.Builder setFileLogLevel(int var1) {
         this.b = var1;
         return this;
      }

      public LogConfig.Builder setIntervalTime(int var1) {
         this.i = var1;
         return this;
      }

      public LogConfig.Builder setOutputCacheDir(String var1) {
         this.d = var1;
         return this;
      }

      public LogConfig.Builder setSalvageEnabled(boolean var1) {
         this.h = var1;
         return this;
      }
   }
}
