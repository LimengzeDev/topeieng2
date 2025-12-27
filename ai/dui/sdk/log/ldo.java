package ai.dui.sdk.log;

import com.aispeech.common.lif;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.TreeMap;
import java.util.UUID;
import org.json.JSONException;

final class ldo {
   private final String a;
   private final String b;
   private final String c;
   private final File d;
   private final File e;

   ldo(String var1, String var2, String var3, String var4, String var5) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = new File(var4);
      File var7 = new File(var5);
      this.e = var7;
      if (!var7.exists() && !var7.mkdirs()) {
         StringBuilder var6 = new StringBuilder("output dir mkdir failure, ");
         var6.append(var7);
         Log.e("ALOG", var6.toString());
      }
   }

   private String b(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.c);
      var2.append("_");
      var2.append(var1);
      var2.append("_");
      var2.append(System.currentTimeMillis());
      var2.append(".zip");
      return var2.toString();
   }

   private String c() throws IOException {
      if (this.e.canWrite()) {
         File var2 = new File(this.e, "upload.zip");
         var2.delete();
         lif.j(this.d, var2);
         return var2.getAbsolutePath();
      } else {
         StringBuilder var1 = new StringBuilder("output dir can not write to: ");
         var1.append(this.e);
         throw new IOException(var1.toString());
      }
   }

   public final SalvageTask a() throws Exception {
      Log.flushSync();
      String var4 = UUID.randomUUID().toString();
      long var1 = System.currentTimeMillis();
      StringBuilder var6 = new StringBuilder("https://pdca.duiopen.com/lowcode/api/reclaim?sig=");
      String var7 = this.a;
      String var3 = this.b;
      TreeMap var5 = new TreeMap();
      var5.put("apikey", var7);
      var5.put("nonce", var4);
      var5.put("timestamp", String.valueOf(var1));
      var6.append(lif.f(var5, var3));
      var6.append('&');
      var6.append("apikey=");
      var6.append(this.a);
      var6.append('&');
      var6.append("nonce=");
      var6.append(var4);
      var6.append('&');
      var6.append("timestamp=");
      var6.append(var1);
      var6.append('&');
      var6.append("device_sn=");
      var6.append(this.c);
      var6.append('&');
      var6.append("start_log_time=1621320329000");
      var4 = var6.toString();
      StringBuilder var8 = new StringBuilder("Check task, from=");
      var8.append(this.c);
      var8.append(", startTime=1621320329000");
      Log.v("ALOG", var8.toString());
      Log.v("ALOG", "Check task, url=".concat(String.valueOf(var4)));
      ai.dui.sdk.log.ldo.ldo var9 = ai.dui.sdk.log.ldo.ldo.a(lif.d(var4));
      StringBuilder var11 = new StringBuilder("Task manual return: ");
      var11.append(var9.toString());
      Log.v("ALOG", var11.toString());
      return var9.b() ? new SalvageTask(this.b("manual"), this.c(), var9.b) : new SalvageTask(this.b("manual"), this.c(), null);
   }

   static final class ldo {
      private int a;
      final List<Integer> b;

      private ldo(int var1, String var2, String var3, List<Integer> var4) {
      }

      static ai.dui.sdk.log.ldo.ldo a(String var0) throws JSONException {
         return null;
      }

      public final boolean b() {
         return false;
      }

      @Override
      public final String toString() {
         return null;
      }
   }
}
