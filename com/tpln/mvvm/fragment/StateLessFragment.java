package com.tpln.mvvm.fragment

import androidx.databinding.ViewDataBinding
import com.tpln.core.base.ui.fragment.BaseFragment

abstract class StateLessFragment<T extends ViewDataBinding> : BaseFragment<T> {
   public open fun bindAction() {
   }
}
