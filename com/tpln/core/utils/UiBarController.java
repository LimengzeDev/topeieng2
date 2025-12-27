package com.tpln.core.utils

import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.databinding.ViewDataBinding
import com.tpln.core.databinding.ViewNavigationBarBinding

interface UiBarController : HeaderController {
   public override fun getHeaderLayoutBinding(headerContent: FrameLayout): ViewDataBinding? {
   }

   public open fun isShowBack(): Boolean {
   }

   public open fun isShowRight(): Boolean {
   }

   public abstract fun onBackClick() {
   }

   public open fun onRightClick() {
   }

   public open fun providerHeaderBinding(headerBinding: ViewNavigationBarBinding) {
   }

   public open fun setNavigationBarBgColor(): Int {
   }

   public open fun setNavigationBarBgRes(): Int {
   }

   public open fun setRightDrawable(): Int {
   }

   public open fun setRightText(): Int {
   }

   public open fun setTextColor(): Int {
   }

   public open fun setTextTitle(): Int {
   }

   public open fun showNavigationBarTopView(): Boolean {
   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
      @JvmStatic
      fun getHeaderLayoutBinding(var0: UiBarController, var1: FrameLayout): ViewDataBinding? {
         return null;
      }

      @JvmStatic
      fun getHeaderView(var0: UiBarController, var1: ViewGroup): View? {
         return null;
      }

      @JvmStatic
      fun isShowBack(var0: UiBarController): Boolean {
         return true;
      }

      @JvmStatic
      fun isShowRight(var0: UiBarController): Boolean {
         return false;
      }

      @JvmStatic
      fun onRightClick(var0: UiBarController) {
      }

      @JvmStatic
      fun providerHeaderBinding(var0: UiBarController, var1: ViewNavigationBarBinding) {
      }

      @JvmStatic
      fun setNavigationBarBgColor(var0: UiBarController): Int {
         return 0;
      }

      @JvmStatic
      fun setNavigationBarBgRes(var0: UiBarController): Int {
         return 0;
      }

      @JvmStatic
      fun setRightDrawable(var0: UiBarController): Int {
         return 0;
      }

      @JvmStatic
      fun setRightText(var0: UiBarController): Int {
         return 0;
      }

      @JvmStatic
      fun setTextColor(var0: UiBarController): Int {
         return 0;
      }

      @JvmStatic
      fun setTextTitle(var0: UiBarController): Int {
         return 0;
      }

      @JvmStatic
      fun showNavigationBarTopView(var0: UiBarController): Boolean {
         return false;
      }
   }
}
