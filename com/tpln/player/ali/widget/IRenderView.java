package com.tpln.player.ali.widget;

import android.view.Surface;
import android.view.View;

public interface IRenderView {
   void addRenderCallback(IRenderView.IRenderCallback var1);

   View getView();

   public interface IRenderCallback {
      void onSurfaceChanged(int var1, int var2);

      void onSurfaceCreate(Surface var1);

      void onSurfaceDestroyed();
   }
}
