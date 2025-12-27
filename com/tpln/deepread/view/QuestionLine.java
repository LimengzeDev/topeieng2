package com.tpln.deepread.view

import android.content.Context
import android.view.View
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.deepread.bean.DeepReadData
import com.tpln.deepread.impl.OnQuestionListener

class QuestionLine(FILE_BASE: String, questionListener: OnQuestionListener?) {
   private final val FILE_BASE: String
   private final val questionListener: OnQuestionListener?


   @SensorsDataInstrumented
   @JvmStatic
   fun `initLineQuestion$lambda-0`(var0: QuestionLine, var1: DeepReadData, var2: View) {
   }

   public fun initLineQuestion(context: Context?, model: DeepReadData?): View {
      return null;
   }
}
