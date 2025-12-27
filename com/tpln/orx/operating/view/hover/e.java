package com.tpln.orx.operating.view.hover;

import android.graphics.Bitmap;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieImageAsset;
import java.io.File;

// $VF: synthetic class
public final class e implements ImageAssetDelegate {
   public final File a;

   public final Bitmap fetchBitmap(LottieImageAsset var1) {
      return HoverView.e(this.a, var1);
   }
}
