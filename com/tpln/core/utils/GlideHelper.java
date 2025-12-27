package com.tpln.core.utils

import android.annotation.SuppressLint
import android.app.Activity
import android.graphics.Bitmap
import android.graphics.drawable.Drawable
import android.os.Build.VERSION
import android.widget.ImageView
import android.widget.ImageView.ScaleType
import com.bumptech.glide.Glide
import com.bumptech.glide.RequestBuilder
import com.bumptech.glide.load.DataSource
import com.bumptech.glide.load.MultiTransformation
import com.bumptech.glide.load.Transformation
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.load.engine.GlideException
import com.bumptech.glide.load.resource.bitmap.CenterCrop
import com.bumptech.glide.load.resource.bitmap.CenterInside
import com.bumptech.glide.load.resource.bitmap.CircleCrop
import com.bumptech.glide.load.resource.bitmap.FitCenter
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.bumptech.glide.load.resource.gif.GifDrawable
import com.bumptech.glide.request.RequestListener
import com.bumptech.glide.request.RequestOptions
import com.bumptech.glide.request.target.SimpleTarget
import com.bumptech.glide.request.target.Target
import com.bumptech.glide.request.transition.Transition
import com.tpln.core.R
import com.tpln.core.utils.glidetransform.GlideRoundCornersBothSidesTransform
import com.tpln.core.utils.glidetransform.GlideRoundedCornersTransform
import com.tpln.core.utils.glidetransform.RoundDirection
import com.tpln.core.utils.glidetransform.RoundUtilsKt
import kotlin.coroutines.Continuation
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.GlobalScope
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

object GlideHelper private constructor() {
   @JvmStatic
   public GlideHelper INSTANCE = new GlideHelper();


   private fun buildCircleTransformation(imageView: ImageView): MultiTransformation<Bitmap> {
      var var3: ScaleType = var1.getScaleType();
      var var2: Int;
      if (var3 == null) {
         var2 = -1;
      } else {
         var2 = GlideHelper.WhenMappings.$EnumSwitchMapping$0[var3.ordinal()];
      }

      var var4: MultiTransformation;
      switch (var2) {
         case 1:
         case 2:
         case 3:
         case 4:
            var4 = new MultiTransformation(new Transformation[]{new FitCenter(), new CircleCrop()});
            break;
         case 5:
         case 6:
            var4 = new MultiTransformation(new Transformation[]{new CenterCrop(), new CircleCrop()});
            break;
         default:
            var4 = new MultiTransformation(new Transformation[]{new CenterCrop(), new CircleCrop()});
      }

      return var4;
   }

   public fun buildRoundCornerTransformation(imageView: ImageView, cornerRadius: Int): MultiTransformation<Bitmap> {
      Intrinsics.g(var1, "imageView");
      var var4: ScaleType = var1.getScaleType();
      var var3: Int;
      if (var4 == null) {
         var3 = -1;
      } else {
         var3 = GlideHelper.WhenMappings.$EnumSwitchMapping$0[var4.ordinal()];
      }

      var var5: MultiTransformation;
      switch (var3) {
         case 1:
         case 2:
         case 3:
         case 4:
            var5 = new MultiTransformation(new Transformation[]{new FitCenter(), new RoundedCorners(var2)});
            break;
         case 5:
            var5 = new MultiTransformation(new Transformation[]{new CenterCrop(), new RoundedCorners(var2)});
            break;
         case 6:
            var5 = new MultiTransformation(new Transformation[]{new CenterInside(), new RoundedCorners(var2)});
            break;
         default:
            var5 = new MultiTransformation(new Transformation[]{new CenterCrop(), new RoundedCorners(var2)});
      }

      return var5;
   }

   public fun isDestroy(mActivity: Activity?): Boolean {
      var var2: Boolean;
      if (var1 == null || var1.isFinishing() || VERSION.SDK_INT >= 17 && var1.isDestroyed()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public fun playGifImageView(gifImageView: ImageView, drawable: Int, views: Int?) {
      Intrinsics.g(var1, "gifImageView");
      if (Intrinsics.b(AppManagerKt.isPlugin(), java.lang.Boolean.TRUE)) {
         L.i("当前是插件");
         BuildersKt.d(GlobalScope.a, null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, var2, var3, null) {
            final int $drawable;
            final ImageView $gifImageView;
            final Integer $views;
            int label;

            @NotNull
            public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
               return null;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
               return null;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object var1) {
               return null;
            }
         }, 3, null);
      } else {
         L.i("当前不是插件");
         Glide.D(var1.getContext()).load(var2).into(new SimpleTarget<Drawable>(var1, var3) {
            final ImageView $gifImageView;
            final Integer $views;

            public void onResourceReady(@NotNull Drawable var1, @Nullable Transition<? super Drawable> var2) {
            }
         });
      }
   }

   public fun playGifImageView(gifImageView: ImageView, drawable: Drawable, views: Int?) {
      Intrinsics.g(var1, "gifImageView");
      Intrinsics.g(var2, "drawable");
      Glide.D(var1.getContext()).load(var2).into(new SimpleTarget<Drawable>(var1, var3) {
         final ImageView $gifImageView;
         final Integer $views;

         public void onResourceReady(@NotNull Drawable var1, @Nullable Transition<? super Drawable> var2) {
         }
      });
   }

   public fun playGifImageViewCircle(gifImageView: ImageView, drawable: Int) {
      Intrinsics.g(var1, "gifImageView");
      Glide.D(var1.getContext()).load(var2).into(new SimpleTarget<Drawable>(var1) {
         final ImageView $gifImageView;

         public void onResourceReady(@NotNull Drawable var1, @Nullable Transition<? super Drawable> var2) {
         }
      });
   }

   public fun showCircleImageView(target: ImageView, url: String?) {
      Intrinsics.g(var1, "target");
      if (var2 != null) {
         var var3: Int;
         if (!AppManagerKt.isIEnglish() && !AppManagerKt.isInternationChannel()) {
            var3 = R.drawable.default_head_portrait;
         } else {
            var3 = R.drawable.default_head_portrait_english;
         }

         (Glide.D(var1.getContext()).load(var2).placeholder(var3) as RequestBuilder)
            .apply(RequestOptions.bitmapTransform(INSTANCE.buildCircleTransformation(var1)))
            .into(var1);
      }
   }

   public fun showGif(gifImageView: ImageView, url: String?) {
      Intrinsics.g(var1, "gifImageView");
      if (var2 != null) {
         INSTANCE.showGif(var1, var2, -1);
      }
   }

   public fun showGif(gifImageView: ImageView, url: String?, placeHolderId: Int) {
      Intrinsics.g(var1, "gifImageView");
      this.showGif(var1, var2, var3, <unrepresentable>.INSTANCE);
   }

   public fun showGif(gifImageView: ImageView, url: String?, placeHolderId: Int, listener: (Boolean) -> Unit) {
      Intrinsics.g(var1, "gifImageView");
      Intrinsics.g(var4, "listener");
      if (var2 != null) {
         var var5: RequestListener = new RequestListener<GifDrawable>(var4) {
            final Function1<java.lang.Boolean, Unit> $listener;

            public boolean onLoadFailed(@Nullable GlideException var1, @Nullable Object var2, @NotNull Target<GifDrawable> var3, boolean var4) {
               return false;
            }

            public boolean onResourceReady(
               @NotNull GifDrawable var1, @NotNull Object var2, @Nullable Target<GifDrawable> var3, @NotNull DataSource var4, boolean var5
            ) {
               return false;
            }
         };
         if (var3 != -1) {
            ((Glide.D(var1.getContext()).asGif().load(var2).placeholder(var3) as RequestBuilder).addListener(var5).diskCacheStrategy(DiskCacheStrategy.e) as RequestBuilder)
               .into(var1);
         } else {
            (Glide.D(var1.getContext()).asGif().load(var2).addListener(var5).diskCacheStrategy(DiskCacheStrategy.e) as RequestBuilder).into(var1);
         }
      }
   }

   public fun showRightRadiusImageView(target: ImageView, url: String, radius: Int, placeHolderId: Int) {
      Intrinsics.g(var1, "target");
      Intrinsics.g(var2, "url");
      var var5: RequestOptions = new RequestOptions();
      var5.optionalTransform(new GlideRoundedCornersTransform((float)var3, GlideRoundedCornersTransform.CornerType.RIGHT));
      (Glide.D(var1.getContext()).load(var2).apply(var5).placeholder(var4) as RequestBuilder).into(var1);
   }

   public fun showSpecifyRoundImageView(target: ImageView, url: String?, radius: Int, placeHolderId: Int, direction: RoundDirection) {
      Intrinsics.g(var1, "target");
      Intrinsics.g(var5, "direction");
      var var6: RequestOptions = new RequestOptions();
      var6.optionalTransform(new GlideRoundedCornersTransform((float)var3, RoundUtilsKt.directionToCornerType(var5)));
      if (var2 != null) {
         (Glide.D(var1.getContext()).load(var2).apply(var6).placeholder(var4) as RequestBuilder).into(var1);
      }
   }

   @SuppressLint(["CheckResult"])
   public fun showSpecifyRoundImageViewByBothSides(target: ImageView, url: String?, leftRadius: Float, rightRadius: Float, placeHolderId: Int) {
      Intrinsics.g(var1, "target");
      var var6: RequestOptions = new RequestOptions();
      var6.optionalTransform(new GlideRoundCornersBothSidesTransform(var3, var4));
      if (var2 != null) {
         var var7: RequestBuilder = Glide.D(var1.getContext()).load(var2).apply(var6);
         if (var5 != 0) {
            var7.placeholder(var5);
         }

         var7.into(var1);
      }
   }
}
