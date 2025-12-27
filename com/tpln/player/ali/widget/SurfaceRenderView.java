package com.tpln.player.ali.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.SurfaceHolder.Callback;

public class SurfaceRenderView extends SurfaceView implements IRenderView, Callback {
   private IRenderView.IRenderCallback mRenderCallback;

   public SurfaceRenderView(Context var1) {
   }

   public SurfaceRenderView(Context var1, AttributeSet var2) {
   }

   public SurfaceRenderView(Context var1, AttributeSet var2, int var3) {
   }

   private void init(Context var1) {
   }

   @Override
   public void addRenderCallback(IRenderView.IRenderCallback var1) {
   }

   @Override
   public View getView() {
      return this;
   }

   public void surfaceChanged(SurfaceHolder var1, int var2, int var3, int var4) {
   }

   public void surfaceCreated(SurfaceHolder var1) {
   }

   public void surfaceDestroyed(SurfaceHolder var1) {
   }
}
