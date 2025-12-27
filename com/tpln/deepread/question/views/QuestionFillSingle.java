package com.tpln.deepread.question.views

import android.content.Context
import android.view.View
import com.tpln.deepread.bean.DeepReadData
import com.tpln.deepread.fill.OnCompleteListener
import com.tpln.deepread.fill.SingleFillBlankChoiceView
import com.tpln.deepread.impl.OnQuestionListener

class QuestionFillSingle(FILE_BASE: String, questionListener: OnQuestionListener) {
   private final val FILE_BASE: String
   private final var fillBlankChoiceView: SingleFillBlankChoiceView?
   private final val mOnCompleteListener: OnCompleteListener
   private final var model: DeepReadData?
   private final val questionListener: OnQuestionListener


   public fun initFillQuestion(context: Context?, model: DeepReadData): View {
      return null;
   }
}
