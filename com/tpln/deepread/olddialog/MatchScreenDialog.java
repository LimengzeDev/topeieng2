package com.tpln.deepread.olddialog

import android.content.Context
import android.view.ViewGroup.LayoutParams

abstract class MatchScreenDialog : DialogEx {
   protected open val params: LayoutParams?
      protected open get() {
         return null;
      }


   open fun MatchScreenDialog(var1: Context?) {
   }
}
