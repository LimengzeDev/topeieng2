package com.tpln.deepread.view

import android.content.Context
import android.view.View
import com.tpln.deepread.bean.DeepReadData
import com.tpln.deepread.fill.MultipleFillBlankChoiceView
import com.tpln.deepread.fill.OnCompleteListener
import com.tpln.deepread.impl.OnQuestionListener

class QuestionFillMultiple(questionListener: OnQuestionListener?) {
   private final var fillBlankChoiceView: MultipleFillBlankChoiceView?
   private final val mOnCompleteListener: OnCompleteListener
   private final var model: DeepReadData?


   public fun initFillQuestion(context: Context?, model: DeepReadData): View {
      return null;
   }
}
