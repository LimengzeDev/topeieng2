package com.tpln.dub.studycircle.adapter.holder

import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.dub.book.adapter.BaseHolder
import com.tpln.dub.studycircle.model.EBookSepicallModel

class WorkListTopHolder(mContext: Context, mItemView: ViewGroup) : BaseHolder {
   public final val height: Int
      public final get() {
         return 0;
      }

   private final val linearLayout: LinearLayout
   private final var mClickListener: com.tpln.dub.studycircle.adapter.holder.WorkListTopHolder.OnSpecialClickListener?
   private final var mEbookType: Int
   private final val mItemView: ViewGroup
   private final var mList: List<EBookSepicallModel>?
   private final val mRealView: ViewGroup


   @SensorsDataInstrumented
   @JvmStatic
   fun `bindData$lambda-0`(var0: WorkListTopHolder, var1: java.util.List, var2: Int, var3: View) {
   }

   private fun setChildData(result: EBookSepicallModel, viewGroup: ViewGroup) {
   }

   public fun bindData(result: List<EBookSepicallModel>?, ebookType: Int) {
   }

   public fun setOnSpecialClickListener(listener: com.tpln.dub.studycircle.adapter.holder.WorkListTopHolder.OnSpecialClickListener?) {
   }

   interface OnSpecialClickListener {
      public abstract fun toDetail(result: EBookSepicallModel?) {
      }
   }
}
