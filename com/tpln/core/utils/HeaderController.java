package com.tpln.core.utils

import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.databinding.ViewDataBinding

interface HeaderController {
   public open fun getHeaderLayoutBinding(headerContent: FrameLayout): ViewDataBinding? {
   }

   public open fun getHeaderView(headerContent: ViewGroup): View? {
   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
      @JvmStatic
      fun getHeaderLayoutBinding(var0: HeaderController, var1: FrameLayout): ViewDataBinding? {
         return null;
      }

      @JvmStatic
      fun getHeaderView(var0: HeaderController, var1: ViewGroup): View? {
         return null;
      }
   }
}
