package com.tpln.player.ali.widget;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.TextureView.SurfaceTextureListener;

public class TextureRenderView extends TextureView implements IRenderView, SurfaceTextureListener {
   private IRenderView.IRenderCallback mRenderCallback;
   private Surface mSurface;

   public TextureRenderView(Context var1) {
   }

   public TextureRenderView(Context var1, AttributeSet var2) {
   }

   public TextureRenderView(Context var1, AttributeSet var2, int var3) {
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

   public void onSurfaceTextureAvailable(SurfaceTexture var1, int var2, int var3) {
   }

   public boolean onSurfaceTextureDestroyed(SurfaceTexture var1) {
      return false;
   }

   public void onSurfaceTextureSizeChanged(SurfaceTexture var1, int var2, int var3) {
   }

   public void onSurfaceTextureUpdated(SurfaceTexture var1) {
   }
}
