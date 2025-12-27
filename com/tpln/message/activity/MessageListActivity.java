package com.tpln.message.activity

import android.text.SpannableStringBuilder
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.message.databinding.MsgActivityMessageDetailBinding
import com.tpln.message.databinding.MsgItemMessageListDataBinding
import com.tpln.message.model.MainMesssageData
import com.tpln.message.viewmodel.MsgViewModel
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.view.adapter.BaseRVSimpleAdapter
import com.tpln.view.widget.xrecyclerview.XRecyclerView

class MessageListActivity : PageMessageActivity<MsgActivityMessageDetailBinding, MainMesssageData> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val adapter: BaseRVSimpleAdapter<MainMesssageData, MsgItemMessageListDataBinding>
      private final get() {
         return null;
      }

   private final val mLayoutManager: LinearLayoutManager
      private final get() {
         return null;
      }

   private final var mTitle: String?
   private final val messageArray: Array<String>
      private final get() {
         return null;
      }

   private final var messageReceiveID: String?
   private final var messageType: Int
   private final val viewModel: MsgViewModel
      private final get() {
         return null;
      }



   private fun blankDataDisplay() {
   }

   private fun conversionColor(text1: String, text2: String, color1: Int, color2: Int): SpannableStringBuilder {
      return null;
   }

   private fun doSomeThingWithPosition(position: Int) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `initView$lambda-3`(var0: MessageListActivity, var1: View) {
   }

   private fun itemClick(messageData: MainMesssageData?, position: Int) {
   }

   private fun requestMaskRead() {
   }

   override fun `_$_clearFindViewByIdCache`() {
   }

   override fun `_$_findCachedViewById`(var1: Int): View? {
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

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
   }
}
