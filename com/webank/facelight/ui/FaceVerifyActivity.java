package com.webank.facelight.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.webank.facelight.process.d;
import com.webank.facelight.ui.fragment.b;
import com.webank.facelight.ui.fragment.c;
import java.util.HashMap;
import java.util.Map;
import s.h.e.l.l.C;

public class FaceVerifyActivity extends Activity {
   private static Map<FaceVerifyActivity.a, Class<?>> g;
   private static int h;
   private Activity a;
   private com.webank.facelight.ui.widget.a b;
   private d c;
   private boolean d;
   private boolean e;
   private com.webank.mbank.permission_request.a f;

   static {
      C.i(167772195);
      HashMap var0 = new HashMap();
      g = var0;
      var0.put(FaceVerifyActivity.a.a, b.class);
      g.put(FaceVerifyActivity.a.b, c.class);
   }

   private void e(com.webank.facelight.ui.widget.a.a var1) {
   }

   private void f(String var1) {
   }

   private void k() {
   }

   public void b() {
   }

   public void c(FaceVerifyActivity.a var1, Bundle var2) {
   }

   public boolean g(String[] var1, int[] var2) {
      return false;
   }

   public boolean h(String[] var1, int[] var2, com.webank.mbank.permission_request.a.c var3) {
      return false;
   }

   protected void i() {
   }

   public void j() {
   }

   public void onActivityResult(int var1, int var2, Intent var3) {
   }

   protected native void onCreate(Bundle var1);

   protected void onDestroy() {
   }

   protected void onPause() {
   }

   public void onRequestPermissionsResult(int var1, String[] var2, int[] var3) {
   }

   protected void onResume() {
   }

   protected void onStart() {
   }

   protected void onStop() {
   }

   public static enum a {
      a,
      b;

      private static final FaceVerifyActivity.a[] c;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         FaceVerifyActivity.a var1 = new FaceVerifyActivity.a();
         a = var1;
         FaceVerifyActivity.a var0 = new FaceVerifyActivity.a();
         b = var0;
         c = new FaceVerifyActivity.a[]{var1, var0};
      }
   }
}
