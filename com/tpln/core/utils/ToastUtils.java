package com.tpln.core.utils;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import java.util.LinkedList;
import java.util.Queue;

public class ToastUtils {
   private static Toast currentToast;
   private static boolean isShowingToast;
   private static Queue<ToastUtils.ToastInfo> toastQueue = new LinkedList<>();

   public static void cancel() {
      Toast var0 = currentToast;
      if (var0 != null) {
         var0.cancel();
         currentToast = null;
      }

      toastQueue.clear();
   }

   public static void show(Context var0, int var1) {
      show(var0, var0.getString(var1), 0);
   }

   public static void show(Context var0, int var1, int var2) {
      show(var0, var0.getString(var1), var2);
   }

   public static void show(Context var0, String var1) {
      show(var0, var1, 0);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void show(Context var0, String var1, int var2) {
      Class<ToastUtils> var3 = ToastUtils.class;
      synchronized (var3){} // $VF: monitorenter 

      try {
         show(var0, var1, 80, var2);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void show(Context var0, String var1, int var2, int var3) {
      Class<ToastUtils> var4 = ToastUtils.class;
      synchronized (var4){} // $VF: monitorenter 
      if (var0 != null && var1 != null) {
         try {
            if (var1.isEmpty()) {
               return;
            }

            var0 = var0.getApplicationContext();
            ToastUtils.ToastInfo var5 = new ToastUtils.ToastInfo(var0, var1, var2, var3);
            toastQueue.offer(var5);
            if (!isShowingToast) {
               showNextToast(var0);
            }
         } finally {
            // $VF: monitorexit
         }
      }
   }

   public static void showInCenter(Context var0, String var1) {
      show(var0, var1, 17, 0);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void showInLandscape(Context var0, String var1) {
      Class<ToastUtils> var2 = ToastUtils.class;
      synchronized (var2){} // $VF: monitorenter 

      try {
         show(var0, var1, 80, 0);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void showNextToast(Context var0) {
      Class<ToastUtils> var1 = ToastUtils.class;
      synchronized (var1){} // $VF: monitorenter 

      try {
         if (!toastQueue.isEmpty()) {
            ToastUtils.ToastInfo var2 = toastQueue.poll();
            showToast(var2);
            isShowingToast = true;
            Handler var3 = new Handler(Looper.getMainLooper());
            Runnable var4 = new Runnable(var0) {
               final Context val$applicationContext;

               @Override
               public void run() {
               }
            };
            var3.postDelayed(var4, (long)var2.duration);
            return;
         }

         isShowingToast = false;
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void showToast(ToastUtils.ToastInfo var0) {
      Class<ToastUtils> var3 = ToastUtils.class;
      synchronized (var3){} // $VF: monitorenter 

      label131: {
         Throwable var10000;
         label135: {
            Toast var4;
            try {
               var4 = currentToast;
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var10001 = false;
               break label135;
            }

            if (var4 != null) {
               try {
                  var4.cancel();
                  currentToast = null;
               } catch (Throwable var23) {
                  var10000 = var23;
                  boolean var27 = false;
                  break label135;
               }
            }

            int var2;
            try {
               var4 = Toast.makeText(var0.context, var0.message, var0.duration);
               currentToast = var4;
               var2 = var0.gravity;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var28 = false;
               break label135;
            }

            byte var1;
            if (var2 == 80) {
               var1 = 50;
            } else {
               var1 = 0;
            }

            label119:
            try {
               var4.setGravity(var2, 0, var1);
               currentToast.show();
               break label131;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var29 = false;
               break label119;
            }
         }

         Throwable var25 = var10000;
         // $VF: monitorexit
         throw var25;
      }

      // $VF: monitorexit
   }

   private static class ToastInfo {
      final Context context;
      final int duration;
      final int gravity;
      final String message;

      public ToastInfo(Context var1, String var2, int var3, int var4) {
      }
   }
}
