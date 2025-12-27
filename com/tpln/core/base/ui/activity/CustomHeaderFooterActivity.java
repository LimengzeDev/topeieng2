package com.tpln.core.base.ui.activity

import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.databinding.ViewDataBinding
import com.tpln.core.utils.FooterController
import com.tpln.core.utils.HeaderController

abstract class CustomHeaderFooterActivity<T extends ViewDataBinding> : BaseActivity<T>, HeaderController, FooterController {
   override fun getHeaderLayoutBinding(var1: FrameLayout): ViewDataBinding? {
      return null;
   }

   override fun getHeaderView(var1: ViewGroup): View? {
      return null;
   }
}
