package com.tpln.passbook.adapter

import android.content.Context
import androidx.databinding.ViewDataBinding
import com.tpln.passbook.net.bean.PersonalTitleBean

class PassBookInfoAdapter(context: Context, clickListener_: (Int, Int) -> Unit) : BaseInfoAdapter {
   private final val clickListener_: (Int, Int) -> Unit
   private final val context: Context


   protected override fun bindData(binding: ViewDataBinding, item: PersonalTitleBean, position: Int) {
   }

   protected override fun getLayoutId(): Int {
      return 0;
   }
}
