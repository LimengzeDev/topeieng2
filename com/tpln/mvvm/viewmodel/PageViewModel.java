package com.tpln.mvvm.viewmodel

import com.tpln.mvvm.bean.PageState
import com.tpln.network.entity.Result
import okhttp3.RequestBody

abstract class PageViewModel<T> : BaseViewModel {
   @JvmStatic
   public PageViewModel.Companion Companion = new PageViewModel.Companion(null);
   @JvmStatic
   public java.lang.String page_key = "page_key";

   private final var otherParams: Map<String, Any>
   public final var pageIndex: Int
      internal set
   public final var pageState: PageState
      internal set

   private suspend fun checkPostGet(emptyText: Int?, emptyImage: Int?) {
      return null;
   }

   public fun addParams(vararg pair: Pair<String, Any>) {
   }

   public abstract fun getPageSize(): Int {
   }

   public fun inCreaseIndex() {
   }

   public fun loadMore() {
   }

   public fun refresh() {
   }

   public open suspend fun remoteApiByGet(pageNo: Int, pageSize: Int): Result<Any>? {
      return null;
   }

   public open suspend fun remoteApiByPost(requestBody: RequestBody): Result<Any>? {
      return null;
   }

   public fun startLoad(showLoading: Int, emptyText: Int?, emptyImage: Int?) {
   }

   companion object Companion private constructor() {
      public const val page_key: String

   }
}
