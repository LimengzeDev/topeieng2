package com.tpln.module.quickest.fragment

import android.view.View
import com.readapp.basecommonnet.retrofit.newModel.Record
import com.tope365.readapp.books.viewModel.BookViewModel
import com.tope365.readapp.maincomponent.ui.adapter.FavoriteETPListenAdapter
import com.tpln.mvvm.fragment.UiStateFragment
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.refactor.databinding.FragmentFavoriteEtplistenBinding
import java.util.ArrayList

class FavoriteETPListenFragment : UiStateFragment<FragmentFavoriteEtplistenBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val TAG: String
   private final var favoriteAdapter: FavoriteETPListenAdapter?
   private final var loadingNo: Long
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

   public fun setUnique(position: Int) {
   }
}
