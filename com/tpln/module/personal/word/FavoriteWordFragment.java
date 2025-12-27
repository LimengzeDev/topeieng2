package com.tpln.module.personal.word

import android.view.View
import android.view.View.OnClickListener
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.Adapter
import com.readapp.common.mvvm.fragment.NetErrorFragment
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.mvvm.fragment.StateLessFragment
import com.tpln.network.entity.Result
import com.tpln.refactor.databinding.FragmentFavoriteWordBinding
import com.tpln.refactor.databinding.ItemWordListBinding
import com.tpln.view.adapter.BaseRVSimpleAdapter

class FavoriteWordFragment : StateLessFragment<FragmentFavoriteWordBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val etpFiveAdapter: BaseRVSimpleAdapter<String, ItemWordListBinding>
      private final get() {
         return null;
      }

   private final val etpFourAdapter: BaseRVSimpleAdapter<String, ItemWordListBinding>
      private final get() {
         return null;
      }

   private final val etpThreeAdapter: BaseRVSimpleAdapter<String, ItemWordListBinding>
      private final get() {
         return null;
      }

   private final val mNetErrorFragment: NetErrorFragment
      private final get() {
         return null;
      }

   private final var parentOnClickListener: OnClickListener
   private final val viewModel: WordViewModel
      private final get() {
         return null;
      }



   private fun buildAdapter(): BaseRVSimpleAdapter<String, ItemWordListBinding> {
      return null;
   }

   @JvmStatic
   fun `initObserve$lambda-1`(var0: FavoriteWordFragment, var1: Result) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `parentOnClickListener$lambda-4`(var0: FavoriteWordFragment, var1: View) {
   }

   private fun setupRecyclerView(recyclerView: RecyclerView, adapter: Adapter<*>) {
   }

   private fun showEmpty() {
   }

   private fun showEmptyView() {
   }

   private fun showNetError(res: Int, parentOnClickListener: OnClickListener?) {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public fun hide() {
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
   }

   public open fun onResume() {
   }

   public open fun resumeRemoteData() {
   }
}
