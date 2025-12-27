package com.tpln.core.utils

import android.view.View
import androidx.annotation.LayoutRes

interface FooterController {
   @LayoutRes
   public abstract fun getFooterLayoutId(): Int? {
   }

   public abstract fun getFooterView(): View? {
   }
}
