package com.tpln.mvvm.activity

import androidx.databinding.ViewDataBinding
import com.tpln.core.base.ui.activity.BaseActivity

abstract class StateLessActivity<T extends ViewDataBinding> : BaseActivity<T> {
   public open fun bindAction() {
   }
}
