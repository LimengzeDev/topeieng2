package com.tpln.dub.studycircle.fragment

import android.content.Context
import android.view.View
import androidx.fragment.app.Fragment
import com.tpln.dub.BaseDubFragment
import com.tpln.dub.databinding.DubFragmentEbookTabBinding
import com.tpln.dub.studycircle.adapter.TabFragmentAdapter
import com.tpln.dub.studycircle.model.EbookArgsBean

abstract class TabFragment : BaseDubFragment<DubFragmentEbookTabBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;
   private java.lang.String[] titles;

   private final var mAdapter: TabFragmentAdapter?
   private final var mArgsBeans: List<EbookArgsBean>?
   private final var mFirstLoad: Boolean
   private final var mSecondHasInit: Boolean
   private final val titles: Array<String>

   private fun assignView() {
   }

   override fun `_$_clearFindViewByIdCache`() {
   }

   override fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public abstract fun initFragment(): List<EbookArgsBean>? {
   }

   public open fun initView() {
   }

   public fun initdata() {
   }

   public open fun onAttach(context: Context) {
   }

   public abstract fun selectFragmentItem(position: Int, fragment: Fragment?) {
   }

   public fun setTag(): String {
      return null;
   }

   public fun setTitles(titles: Array<String>) {
   }
}
