package com.tpln.player.ali.view.round

import android.graphics.Outline
import android.view.View
import android.view.ViewOutlineProvider
import androidx.annotation.RequiresApi

@RequiresApi(api = 21)
class RoundViewOutlineProvider(mRadius: Float) : ViewOutlineProvider {
   private final val mRadius: Float


   public open fun getOutline(view: View, outline: Outline) {
   }
}
