package com.tpln.core.utils

import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import com.tpln.core.base.widget.actionbar.TpActionBar
import com.tpln.core.base.widget.actionbar.TpActionBar.Builder

internal interface ActionBarController : HeaderController {
   public open fun getHeaderLayoutBinding(headerContent: FrameLayout): Nothing? {
   }

   public override fun getHeaderView(headerContent: ViewGroup): View? {
   }

   public abstract fun onCreateActionBar(builder: Builder): TpActionBar {
   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
      @JvmStatic
      fun getHeaderLayoutBinding(var0: ActionBarController, var1: FrameLayout): Void? {
         return null;
      }

      @JvmStatic
      fun getHeaderView(var0: ActionBarController, var1: ViewGroup): View? {
         return null;
      }
   }
}
