package com.tpln.core.base.ui.activity

import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.databinding.ViewDataBinding
import com.tpln.core.utils.ActionBarController

abstract class ActionBarActivity<T extends ViewDataBinding> : BaseActivity<T>, ActionBarController {
   public override fun bindAction() {
   }

   override fun getHeaderLayoutBinding(var1: FrameLayout): Void? {
      return null;
   }

   override fun getHeaderView(var1: ViewGroup): View? {
      return null;
   }
}
