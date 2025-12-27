package com.tpln.module.personal.word

import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.core.utils.tts.TextToSpeechProxy
import com.tpln.mvvm.activity.PageSourceActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import com.tpln.refactor.databinding.ActivityFavoriteWordListDetailBinding
import com.tpln.refactor.databinding.ItemEtpFourClassifyBinding
import com.tpln.view.adapter.BaseRVSimpleAdapter
import com.tpln.view.widget.xrecyclerview.XRecyclerView

@Route(name = "etp4单词详情", path = "/mainmoudlehome/favorite_etp_five_word_list")
class ETPWordActivity : PageSourceActivity<ActivityFavoriteWordListDetailBinding, java.lang.String> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val adapter: BaseRVSimpleAdapter<String, ItemEtpFourClassifyBinding>
      private final get() {
         return null;
      }

   private final val mLayoutManager: LinearLayoutManager
      private final get() {
         return null;
      }

   private final var module: Int
   private final val textToSpeechProxy: TextToSpeechProxy
      private final get() {
         return null;
      }

   private final val viewModel: EtpFivePageViewModel
      private final get() {
         return null;
      }



   private fun hideStateView() {
   }

   @JvmStatic
   fun `initObserve$lambda-0`(var0: ETPWordActivity, var1: Result) {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun bindVm(): BaseViewModel {
      return null;
   }

   public open fun bindXRecyclerView(): XRecyclerView {
      return null;
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun initArgus() {
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
   }

   protected open fun onDestroy() {
   }

   public fun removeItem(items: String, position: Int) {
   }
}
