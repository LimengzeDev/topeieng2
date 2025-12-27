package com.tpln.deepread.view

import android.content.Context
import android.view.View
import android.widget.RadioGroup
import androidx.recyclerview.widget.GridLayoutManager
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.deepread.adapter.ChoiceFlowAdapter
import com.tpln.deepread.adapter.ChoiceFlowAdapter.OnTagCancelClickListener
import com.tpln.deepread.adapter.ChoiceFlowAdapter.OnTagClickListener
import com.tpln.deepread.bean.DeepReadData
import com.tpln.deepread.databinding.DrStateQuestionFerruleBinding
import com.tpln.deepread.impl.OnQuestionListener
import com.tpln.deepread.widgetremote.FerruleAdapter
import com.tpln.deepread.widgetremote.FerruleAdapter.OnItemClickListener

class QuestionFerrule(questionListener: OnQuestionListener?) {
   @JvmStatic
   public QuestionFerrule.Companion Companion = new QuestionFerrule.Companion(null);
   @JvmStatic
   private int TYPE_SELECT_BOTH = 2;
   @JvmStatic
   private int TYPE_SELECT_LEFT = 1;
   @JvmStatic
   private int TYPE_SELECT_RIGHT = 3;

   private final var layoutManagerBoth: GridLayoutManager?
   private final var layoutManagerLeft: GridLayoutManager?
   private final var layoutManagerRight: GridLayoutManager?
   private final var mBothAdapter: FerruleAdapter?
   private final var mFlowTagAdapter: ChoiceFlowAdapter?
   private final var mLeftAdapter: FerruleAdapter?
   private final val mOnItemClickListener: OnItemClickListener
   private final val mOnTagCancelClickListener: OnTagCancelClickListener
   private final val mOnTagClickListener: OnTagClickListener
   private final var mRightAdapter: FerruleAdapter?
   private final var model: DeepReadData?
   private final val questionListener: OnQuestionListener?
   private final var selectType: Int


   @SensorsDataInstrumented
   @JvmStatic
   fun `initFerruleQuestion$lambda-1`(var0: DrStateQuestionFerruleBinding, var1: QuestionFerrule, var2: RadioGroup, var3: Int) {
   }

   public fun initFerruleQuestion(context: Context, model: DeepReadData): View {
      return null;
   }

   companion object Companion private constructor() {
      private const val TYPE_SELECT_BOTH: Int
      private const val TYPE_SELECT_LEFT: Int
      private const val TYPE_SELECT_RIGHT: Int

   }
}
