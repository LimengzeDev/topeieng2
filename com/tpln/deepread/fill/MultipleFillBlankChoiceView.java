package com.tpln.deepread.fill

import android.content.Context
import android.util.AttributeSet
import android.widget.RelativeLayout
import com.tpln.deepread.adapter.ChoiceFillBlankSubTitleAdapter
import com.tpln.deepread.adapter.ChoiceFlowAdapter
import com.tpln.deepread.adapter.ChoiceFlowAdapter.OnTagClickListener
import com.tpln.deepread.databinding.DrViewChoiceFillMutipleBinding
import com.tpln.deepread.fill.FillChoiceManager.OnFillBlankClickListener
import java.util.ArrayList

class MultipleFillBlankChoiceView : RelativeLayout {
   public final val answer: ArrayList<String>
      public final get() {
         return null;
      }

   private final var binding: DrViewChoiceFillMutipleBinding?
   private final var mAdapter: ChoiceFillBlankSubTitleAdapter?
   private final var mChoiceFlowAdapter: ChoiceFlowAdapter?
   private final var mOnCompleteListener: OnCompleteListener?
   private final val mOnFillBlankClickListener: OnFillBlankClickListener
   private final val mOnTagClickListener: OnTagClickListener
   private final var mSpansManager: FillChoiceManager?




   private fun excuteNext(isEndCheck: Boolean, position: Int) {
   }

   private fun init(context: Context) {
   }

   public fun setDatas(bookName: String?, subTitleArray: Array<String>, mFlowDatas: List<String>?) {
   }

   public fun setOnCompleteListener(listener: OnCompleteListener?) {
   }
}
