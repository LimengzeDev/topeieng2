package com.tpln.deepread.common.adapter

import android.content.Context
import android.view.View
import com.tpln.deepread.bean.base.LookUpModel
import com.tpln.deepread.bean.base.LookUpModel.BaseLookUpBean
import com.tpln.deepread.common.adapter.holder.BaseHolder

class LookUpSentenceAdapter(context: Context, list: List<BaseLookUpBean?>?) : BasicListAdapter<LookUpModel.BaseLookUpBean> {
   protected open fun fillData(baseHolder: BaseHolder?, item: BaseLookUpBean?, position: Int) {
   }

   protected override fun getHolder(convertView: View?): BaseHolder {
      return null;
   }

   protected override fun setItemXML(): Int {
      return 0;
   }
}
