package com.tpln.module.gold

import android.view.View
import android.widget.ImageView

interface GoldHandler {
   public abstract fun performAppearAnimation(isShow: Boolean, targetView: View, goldView: ImageView, aideView: ImageView, callback: () -> Boolean) {
   }

   public abstract fun performDisappearAnimation(targetView: View, aideView: ImageView) {
   }

   public abstract fun setDragListen(targetView: View, callback: (Int) -> Boolean) {
   }
}
