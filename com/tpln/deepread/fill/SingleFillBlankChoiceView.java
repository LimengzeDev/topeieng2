package com.tpln.deepread.fill

import android.content.Context
import android.util.AttributeSet
import android.view.View
import android.view.View.OnClickListener
import android.widget.RelativeLayout
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.deepread.adapter.ChoiceFlowAdapter
import com.tpln.deepread.adapter.ChoiceFlowAdapter.OnTagClickListener
import com.tpln.deepread.databinding.DrViewChoiceFillBinding
import com.tpln.deepread.fill.FillChoiceManager.OnFillBlankClickListener
import java.util.ArrayList

class SingleFillBlankChoiceView : RelativeLayout {
   @JvmStatic
   public SingleFillBlankChoiceView.Companion Companion = new SingleFillBlankChoiceView.Companion(null);
   @JvmStatic
   public int FLAG_TYPE_IMG = 1;
   @JvmStatic
   public int FLAG_TYPE_TEXT = 2;
   @JvmStatic
   private java.lang.String TAG_FILL = "_";

   public final val answer: ArrayList<String>
      public final get() {
         return null;
      }

   private final var binding: DrViewChoiceFillBinding?
   private final var flag: Int
   private final var mChoiceFlowAdapter: ChoiceFlowAdapter?
   private final var mContenxt: Context?
   private final val mOnClickListener: OnClickListener
   private final var mOnCompleteListener: OnCompleteListener?
   private final val mOnFillBlankClickListener: OnFillBlankClickListener
   private final val mOnTagClickListener: OnTagClickListener
   private final var mSpansManager: FillChoiceManager?




   private fun init(context: Context) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `mOnClickListener$lambda-1`(var0: SingleFillBlankChoiceView, var1: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `setDatas$lambda-0`(var0: java.lang.String, var1: View) {
   }

   public fun setDatas(flag: Int, bookName: String?, imagePath: String?, subTitleArray: Array<String?>, mFlowDatas: List<String>?) {
   }

   public fun setDatas(flag: Int, bookName: String?, subTitleArray: Array<String?>, mFlowDatas: List<String>?) {
   }

   public fun setOnCompleteListener(listener: OnCompleteListener?) {
   }

   companion object Companion private constructor() {
      public const val FLAG_TYPE_IMG: Int
      public const val FLAG_TYPE_TEXT: Int
      private const val TAG_FILL: String

   }
}
