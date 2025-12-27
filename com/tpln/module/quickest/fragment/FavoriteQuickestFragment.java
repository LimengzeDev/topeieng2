package com.tpln.module.quickest.fragment

import android.view.View
import com.readapp.basecommonnet.retrofit.newModel.Record
import com.tope365.readapp.books.viewModel.BookViewModel
import com.tope365.readapp.maincomponent.ui.adapter.FavoriteQuickestAdapter
import com.tpln.mvvm.fragment.UiStateFragment
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.refactor.databinding.FragmentFavoriteQuickestBinding
import java.util.ArrayList

class FavoriteQuickestFragment : UiStateFragment<FragmentFavoriteQuickestBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val TAG: String
   private final var favoriteQuickestAdapter: FavoriteQuickestAdapter?
   private final var mPosition: Int
   private final var unique: String?
   private final val viewModel: BookViewModel
      private final get() {
         return null;
      }



   private fun showDeleteDialog(recordsBeans: ArrayList<Record>, position: Int) {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public override fun bindVm(): BaseViewModel {
      return null;
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
   }

   public open fun onResume() {
   }

   public fun setUnique(position: Int) {
   }
}
