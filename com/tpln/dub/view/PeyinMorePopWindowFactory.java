package com.tpln.dub.view

import android.content.Context

object PeyinMorePopWindowFactory private constructor() {
   @JvmStatic
   public PeyinMorePopWindowFactory INSTANCE = new PeyinMorePopWindowFactory();


   public fun createPeiyinMoreFavPopWindow(context: Context): PeyinMorePopFavoriteWindow {
      return null;
   }

   public fun createPeiyinMoreWorkPopWindow(context: Context, isMatch: Boolean): PeyinMorePopWorkWindow {
      return null;
   }
}
