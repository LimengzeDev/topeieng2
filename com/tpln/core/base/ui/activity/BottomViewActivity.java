package com.tpln.core.base.ui.activity

import android.content.Context
import android.view.View
import androidx.databinding.ViewDataBinding
import com.tpln.core.base.ui.fragment.BaseFragment
import com.tpln.core.base.widget.bottom.BottomView
import com.tpln.core.utils.BottomViewController

abstract class BottomViewActivity<T extends ViewDataBinding> : BaseActivity<T>, BottomViewController {
   private final var bottomViews: MutableList<BottomView>?
   public final var currentIndex: Int
      internal set
   public final var lastFragment: BaseFragment<*>?
      internal set

   private fun changeBottomStatus(expectView: BottomView) {
   }

   private fun showOrHideFragment(fragment: BaseFragment<*>) {
   }

   public override fun addFooterViews(): MutableList<BottomView> {
      return null;
   }

   public override fun bottomClick(): (BottomView, Int) -> Unit {
      return null;
   }

   public override fun getContext(): Context {
      return this;
   }

   override fun getFooterLayoutId(): Void? {
      return null;
   }

   override fun getFooterView(): View? {
      return null;
   }

   public abstract fun initFooterViews(): MutableList<BottomView> {
   }

   public abstract fun initFragment(): List<BaseFragment<*>> {
   }
}
