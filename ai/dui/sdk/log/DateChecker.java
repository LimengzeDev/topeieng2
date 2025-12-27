package ai.dui.sdk.log;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class DateChecker {
   private String a = "DateChecker";
   private String b;
   private int c;
   private String d;
   private ExecutorService e;

   public DateChecker(Context var1, int var2, String var3, String var4) {
      this.c = var2;
      this.b = var3;
      this.d = var4;
      this.e = Executors.newCachedThreadPool();
      Log.d(this.a, "register android.intent.action.DATE_CHANGED");
      IntentFilter var5 = new IntentFilter();
      var5.addAction("android.intent.action.DATE_CHANGED");
      var5.addAction("android.intent.action.TIME_SET");
      var1.registerReceiver(new BroadcastReceiver(this) {
         final DateChecker a;

         public final void onReceive(Context var1, Intent var2) {
         }
      }, var5);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void b() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label190: {
         File[] var5;
         try {
            File var4 = new File(this.b);
            var5 = var4.listFiles();
         } catch (Throwable var28) {
            var10000 = var28;
            boolean var10001 = false;
            break label190;
         }

         label187:
         if (var5 == null) {
            try {
               Log.e("ALOG", "Local log file not found");
            } catch (Throwable var25) {
               var10000 = var25;
               boolean var33 = false;
               break label187;
            }

            // $VF: monitorexit
            return;
         } else {
            label194: {
               int var2;
               try {
                  var2 = var5.length;
               } catch (Throwable var27) {
                  var10000 = var27;
                  boolean var34 = false;
                  break label194;
               }

               int var1 = 0;

               while (true) {
                  if (var1 >= var2) {
                     // $VF: monitorexit
                     return;
                  }

                  File var29 = var5[var1];

                  try {
                     String var7 = this.a;
                     StringBuilder var6 = new StringBuilder("file name : ");
                     var6.append(var29.getName());
                     Log.d(var7, var6.toString());
                     String var8 = var29.getName();
                     if (var29.isFile() && var8.endsWith(".xlog")) {
                        String var31 = var8.replace(this.d, "").replace(".xlog", "").replace("_", "");
                        Log.d(this.a, "fileDate : ".concat(String.valueOf(var31)));
                        var7 = TimeUtil.getDateString(System.currentTimeMillis());
                        Log.d("ALOG", "curDay is : ".concat(String.valueOf(var7)));
                        int var3 = TimeUtil.getDayDiffer(var31, var7);
                        Log.d(this.a, "differ : ".concat(String.valueOf(var3)));
                        if (var3 >= this.c) {
                           Log.d(this.a, "delete : ".concat(String.valueOf(var8)));
                           var29.delete();
                        }
                     }
                  } catch (Throwable var26) {
                     var10000 = var26;
                     boolean var35 = false;
                     break;
                  }

                  var1++;
               }
            }
         }
      }

      Throwable var30 = var10000;
      // $VF: monitorexit
      throw var30;
   }
}
