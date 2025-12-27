package com.image.crop.widget;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import java.io.IOException;
import s.h.e.l.l.C;

public class CropImageActivity extends MonitoredActivity {
   private final Handler b;
   private int c;
   private int d;
   private int e;
   private int f;
   private int g;
   private boolean h;
   private Uri i;
   private Uri j;
   private boolean k;
   private int l;
   private RotateBitmap m;
   private CropImageView n;
   private HighlightView o;

   static {
      C.i(167772163);
   }

   private int l(Uri var1) throws IOException {
      return 0;
   }

   private void m() {
   }

   private Bitmap n(Rect var1, int var2, int var3) {
      return null;
   }

   private int o() {
      return 0;
   }

   private int p() {
      return 0;
   }

   private void r() {
   }

   private void s() {
   }

   private void t(Bitmap var1) {
   }

   private void u(Bitmap var1) {
   }

   private void v(Throwable var1) {
   }

   private void w(Uri var1) {
   }

   private void x() {
   }

   @TargetApi(19)
   private void y() {
   }

   private void z() {
   }

   public native void onCreate(Bundle var1);

   protected void onDestroy() {
   }

   public boolean onSearchRequested() {
      return false;
   }

   public boolean q() {
      return false;
   }

   private class Cropper {
      final CropImageActivity a;

      private Cropper(CropImageActivity var1) {
      }

      private void c() {
      }

      public void b() {
      }
   }
}
