package com.tpln.deepread.view

import android.content.Context
import android.view.View
import com.tpln.deepread.bean.DeepReadData
import com.tpln.deepread.impl.OnQuestionListener
import com.tpln.deepread.question.frameview.OnFrameViewListener

class QuestionFrame(FILE_BASE: String, questionListener: OnQuestionListener?) {
   private final val FILE_BASE: String
   private final val mOnFrameViewListener: OnFrameViewListener
   private final var model: DeepReadData?
   private final val questionListener: OnQuestionListener?


   public fun initFrameQuestion(context: Context?, model: DeepReadData?): View {
      return null;
   }
}
