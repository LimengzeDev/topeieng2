package com.tpln.mvvm.activity

import android.view.View
import android.view.ViewGroup
import android.view.ViewParent
import android.widget.FrameLayout
import android.widget.TextView
import androidx.databinding.ViewDataBinding
import com.tpln.core.base.ui.activity.BaseActivity
import com.tpln.core.databinding.ViewNavigationBarBinding
import com.tpln.core.utils.HeaderController
import com.tpln.core.utils.UiBarController
import com.tpln.core.utils.UiBarController.DefaultImpls
import kotlin.jvm.internal.Intrinsics

abstract class StateBarLessActivity<T extends ViewDataBinding> : BaseActivity<T>, HeaderController, UiBarController {
   private final var headerBinding: ViewNavigationBarBinding?

   public open fun bindAction() {
   }

   open fun getHeaderLayoutBinding(var1: FrameLayout): ViewDataBinding? {
      return DefaultImpls.getHeaderLayoutBinding(this, var1);
   }

   open fun getHeaderView(var1: ViewGroup): View? {
      return com.tpln.core.utils.HeaderController.DefaultImpls.getHeaderView(this, var1);
   }

   public open fun hideHeader(visibility: Boolean) {
      var var4: ViewGroup;
      var var6: ViewParent;
      label26: {
         var4 = null;
         if (this.headerBinding != null) {
            var var5: View = this.headerBinding.getRoot();
            if (var5 != null) {
               var6 = var5.getParent();
               break label26;
            }
         }

         var6 = null;
      }

      if (var6 is ViewGroup) {
         var4 = var6 as ViewGroup;
      }

      if (var4 != null) {
         var var2: Byte;
         if (var1 xor true) {
            var2 = 0;
         } else {
            var2 = 8;
         }

         var4.setVisibility(var2);
      }
   }

   open fun isShowBack(): Boolean {
      return DefaultImpls.isShowBack(this);
   }

   open fun isShowRight(): Boolean {
      return DefaultImpls.isShowRight(this);
   }

   public open fun onBackClick() {
      this.finish();
   }

   open fun onRightClick() {
      DefaultImpls.onRightClick(this);
   }

   public open fun providerHeaderBinding(headerBinding: ViewNavigationBarBinding) {
      Intrinsics.g(var1, "headerBinding");
      this.headerBinding = var1;
   }

   open fun setNavigationBarBgColor(): Int {
      return DefaultImpls.setNavigationBarBgColor(this);
   }

   open fun setNavigationBarBgRes(): Int {
      return DefaultImpls.setNavigationBarBgRes(this);
   }

   open fun setRightDrawable(): Int {
      return DefaultImpls.setRightDrawable(this);
   }

   open fun setRightText(): Int {
      return DefaultImpls.setRightText(this);
   }

   open fun setTextColor(): Int {
      return DefaultImpls.setTextColor(this);
   }

   open fun setTextTitle(): Int {
      return DefaultImpls.setTextTitle(this);
   }

   public open fun showNavigationBarTopView(): Boolean {
      return DefaultImpls.showNavigationBarTopView(this);
   }

   public fun updateTitleText(title: String?) {
      if (var1 != null) {
         var var3: TextView;
         if (this.headerBinding != null) {
            var3 = this.headerBinding.tvViewNavigationBarTitle;
         } else {
            var3 = null;
         }

         if (var3 != null) {
            var3.setText(var1);
         }
      }
   }
}
