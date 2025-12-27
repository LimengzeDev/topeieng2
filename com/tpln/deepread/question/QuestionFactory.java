package com.tpln.deepread.question

import android.content.Context
import android.view.View
import com.tpln.deepread.bean.DeepReadData
import com.tpln.deepread.impl.OnQuestionListener

class QuestionFactory(FILE_BASE: String) {
   private final val FILE_BASE: String
   private final var questionListener: OnQuestionListener?


   public fun getQuestionDragFill(context: Context?, model: DeepReadData?): View {
      return null;
   }

   public fun getQuestionFerrule(context: Context, model: DeepReadData): View {
      return null;
   }

   public fun getQuestionFill(context: Context?, model: DeepReadData?): View {
      return null;
   }

   public fun getQuestionFrame(context: Context?, model: DeepReadData?): View {
      return null;
   }

   public fun getQuestionJudge(context: Context?, model: DeepReadData?): View {
      return null;
   }

   public fun getQuestionLine(context: Context?, model: DeepReadData?): View {
      return null;
   }

   public fun getQuestionSelect(context: Context?, model: DeepReadData?): View {
      return null;
   }

   public fun setOnQuestionListener(questionListener: OnQuestionListener?) {
   }
}
