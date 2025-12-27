package com.tpln.passbook.adapter

import android.content.Context
import android.view.View
import android.view.ViewGroup
import androidx.databinding.ViewDataBinding
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.passbook.adapter.base.BaseAdapter
import com.tpln.passbook.net.bean.PersonalTitleBean

abstract class BaseInfoAdapter : BaseAdapter<PersonalTitleBean> {
   private final val clickListener_: (Int, Int) -> Unit

   open fun BaseInfoAdapter(var1: Context, var2: (Int?, Int?) -> Unit) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `onBindViewHolder$lambda-0`(var0: BaseInfoAdapter, var1: Int, var2: View) {
   }

   protected abstract fun bindData(binding: ViewDataBinding, item: PersonalTitleBean, position: Int) {
   }

   public override fun getItemCount(): Int {
      return 0;
   }

   protected abstract fun getLayoutId(): Int {
   }

   public override fun onBindViewHolder(holder: ViewHolder, position: Int) {
   }

   public override fun onCreateHolderChild(parent: ViewGroup, viewType: Int): ViewHolder {
      return null;
   }

   private class ContentHolder(itemView: View) : ViewHolder {
      public final val binding: ViewDataBinding

   }
}
