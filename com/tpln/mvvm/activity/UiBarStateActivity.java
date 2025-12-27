package com.tpln.mvvm.activity

import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.TextView
import androidx.databinding.ViewDataBinding
import com.tpln.core.databinding.ViewNavigationBarBinding
import com.tpln.core.utils.HeaderController
import com.tpln.core.utils.UiBarController
import com.tpln.core.utils.UiBarController.DefaultImpls
import com.tpln.mvvm.R

abstract class UiBarStateActivity<T extends ViewDataBinding> : UiStateActivity<T>, HeaderController, UiBarController {
   open fun getHeaderLayoutBinding(var1: FrameLayout): ViewDataBinding? {
      return DefaultImpls.getHeaderLayoutBinding(this, var1);
   }

   open fun getHeaderView(var1: ViewGroup): View? {
      return com.tpln.core.utils.HeaderController.DefaultImpls.getHeaderView(this, var1);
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

   open fun providerHeaderBinding(var1: ViewNavigationBarBinding) {
      DefaultImpls.providerHeaderBinding(this, var1);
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

   public open fun updateTitle(title: String?) {
      if (var1 != null) {
         (this.findViewById(R.id.tv_view_navigation_bar_title) as TextView).setText(var1);
      }
   }
}
