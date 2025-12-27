package com.tpln.core.exts

import android.graphics.drawable.Drawable
import android.text.TextUtils
import android.widget.ImageView
import androidx.core.content.ContextCompat
import com.bumptech.glide.Glide
import com.bumptech.glide.RequestBuilder
import com.bumptech.glide.load.DataSource
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.load.engine.GlideException
import com.bumptech.glide.request.RequestListener
import com.bumptech.glide.request.RequestOptions
import com.bumptech.glide.request.target.Target
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.GlideHelper
import com.tpln.core.utils.L
import com.tpln.core.utils.glidetransform.RoundDirection
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

public fun ImageView.showBothSidesRadius(target: ImageView, url: String?, leftRadius: Float, rightRadius: Float, placeHolderId: Int) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "target");
   GlideHelper.INSTANCE.showSpecifyRoundImageViewByBothSides(var1, var2, var3, var4, var5);
}

public fun ImageView.showCircleImage(url: String?) {
   Intrinsics.g(var0, "<this>");
   if (var1 != null) {
      GlideHelper.INSTANCE.showCircleImageView(var0, var1);
   }
}

public fun ImageView.showGifImage(gif: Int) {
   Intrinsics.g(var0, "<this>");
   GlideHelper.playGifImageView$default(GlideHelper.INSTANCE, var0, var1, null, 4, null);
}

public fun ImageView.showGifImage(gif: Int, count: Int) {
   Intrinsics.g(var0, "<this>");
   GlideHelper.INSTANCE.playGifImageView(var0, var1, var2);
}

public fun ImageView.showGifImage(gif: Drawable) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "gif");
   GlideHelper.playGifImageView$default(GlideHelper.INSTANCE, var0, var1, null, 4, null);
}

public fun ImageView.showGifImage(url: String?) {
   Intrinsics.g(var0, "<this>");
   GlideHelper.INSTANCE.showGif(var0, var1);
}

@JvmSynthetic
fun `showGifImage$default`(var0: ImageView, var1: Int, var2: Int, var3: Int, var4: Any) {
   if ((var3 and 2) != 0) {
      var2 = 1;
   }

   showGifImage(var0, var1, var2);
}

public fun ImageView.showGifImageCircle(gif: Int) {
   Intrinsics.g(var0, "<this>");
   GlideHelper.INSTANCE.playGifImageViewCircle(var0, var1);
}

public fun ImageView.showImage(resId: Int) {
   Intrinsics.g(var0, "<this>");
   if (Intrinsics.b(AppManagerKt.isPlugin(), java.lang.Boolean.TRUE)) {
      L.i("当前是插件");
      (Glide.D(var0.getContext()).load(ContextCompat.getDrawable(var0.getContext(), var1)).diskCacheStrategy(DiskCacheStrategy.b) as RequestBuilder).into(var0);
   } else {
      (Glide.D(var0.getContext()).load(var1).diskCacheStrategy(DiskCacheStrategy.b) as RequestBuilder).into(var0);
   }
}

public fun ImageView.showImage(url: String?) {
   Intrinsics.g(var0, "<this>");
   if (var1 != null) {
      Glide.D(var0.getContext()).load(var1).into(var0);
   } else {
      var0.setImageDrawable(null);
   }
}

public fun ImageView.showNoCache(url: String?) {
   Intrinsics.g(var0, "<this>");
   var var2: GlideHelper = GlideHelper.INSTANCE;
   if (var1 != null) {
      ((Glide.D(var0.getContext()).load(var1).skipMemoryCache(true) as RequestBuilder).diskCacheStrategy(DiskCacheStrategy.b) as RequestBuilder).into(var0);
   }
}

public fun ImageView.showRadiusImage(url: String, radius: Int) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "url");
   showRadiusImage$default(var0, var1, var2, -1, null, 8, null);
}

public fun ImageView.showRadiusImage(url: String, radius: Int, placeHolderId: Int, listener: (Boolean) -> Unit) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "url");
   Intrinsics.g(var4, "listener");
   var var6: GlideHelper = GlideHelper.INSTANCE;
   var var5: RequestOptions = new RequestOptions();
   var5.transform(var6.buildRoundCornerTransformation(var0, var2));
   var var7: RequestListener = new RequestListener<Drawable>(var4) {
      final Function1<java.lang.Boolean, Unit> $listener;

      public boolean onLoadFailed(@Nullable GlideException var1, @Nullable Object var2, @NotNull Target<Drawable> var3, boolean var4) {
         return false;
      }

      public boolean onResourceReady(@NotNull Drawable var1, @NotNull Object var2, @Nullable Target<Drawable> var3, @NotNull DataSource var4, boolean var5) {
         return false;
      }
   };
   if (var3 == -1) {
      Glide.D(var0.getContext()).load(var1).apply(var5).addListener(var7).into(var0);
   } else {
      (Glide.D(var0.getContext()).load(var1).placeholder(var3) as RequestBuilder).addListener(var7).apply(var5).into(var0);
   }
}

@JvmSynthetic
fun `showRadiusImage$default`(var0: ImageView, var1: java.lang.String, var2: Int, var3: Int, var4: Function1, var5: Int, var6: Any) {
   if ((var5 and 8) != 0) {
      var4 = <unrepresentable>.INSTANCE;
   }

   showRadiusImage(var0, var1, var2, var3, (Function1<? super java.lang.Boolean, Unit>)var4);
}

public fun ImageView.showRadiusImageRight(url: String?, radius: Int, placeHolderId: Int) {
   Intrinsics.g(var0, "<this>");
   if (var1 != null) {
      GlideHelper.INSTANCE.showRightRadiusImageView(var0, var1, var2, var3);
   }
}

public fun ImageView.showRadiusNoCache(url: String?, radius: Int) {
   Intrinsics.g(var0, "<this>");
   if (!TextUtils.isEmpty(var1)) {
      var var4: GlideHelper = GlideHelper.INSTANCE;
      Intrinsics.d(var1);
      var var3: RequestOptions = new RequestOptions();
      var3.transform(var4.buildRoundCornerTransformation(var0, var2));
      ((Glide.D(var0.getContext()).load(var1).skipMemoryCache(true) as RequestBuilder).diskCacheStrategy(DiskCacheStrategy.b) as RequestBuilder)
         .apply(var3)
         .into(var0);
   }
}

@JvmSynthetic
fun `showRadiusNoCache$default`(var0: ImageView, var1: java.lang.String, var2: Int, var3: Int, var4: Any) {
   if ((var3 and 2) != 0) {
      var2 = 10;
   }

   showRadiusNoCache(var0, var1, var2);
}

public fun ImageView.showSpecifyRound(target: ImageView, url: String?, radius: Int, placeHolderId: Int, direction: RoundDirection) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "target");
   Intrinsics.g(var5, "direction");
   GlideHelper.INSTANCE.showSpecifyRoundImageView(var1, var2, var3, var4, var5);
}

public fun ImageView.showUrl(url: String?, placeHolderId: Int) {
   Intrinsics.g(var0, "<this>");
   if (var1 != null) {
      if (StringsKt.t(var1, ".gif", false, 2, null)) {
         GlideHelper.INSTANCE.showGif(var0, var1, var2);
      } else {
         var var3: GlideHelper = GlideHelper.INSTANCE;
         if (var2 == -1) {
            Glide.D(var0.getContext()).load(var1).into(var0);
         } else {
            (Glide.D(var0.getContext()).load(var1).placeholder(var2) as RequestBuilder).into(var0);
         }
      }
   } else {
      var0.setImageDrawable(null);
   }
}

@JvmSynthetic
fun `showUrl$default`(var0: ImageView, var1: java.lang.String, var2: Int, var3: Int, var4: Any) {
   if ((var3 and 2) != 0) {
      var2 = -1;
   }

   showUrl(var0, var1, var2);
}

