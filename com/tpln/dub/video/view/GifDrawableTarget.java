package com.tpln.dub.video.view;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;

public class GifDrawableTarget extends CustomTarget<GifDrawable> {
   private final ImageView imageView;
   private final int maxCount;

   public GifDrawableTarget(ImageView var1, int var2) {
   }

   public void onLoadCleared(@Nullable Drawable var1) {
   }

   public void onResourceReady(@NonNull GifDrawable var1, @Nullable Transition<? super GifDrawable> var2) {
   }
}
