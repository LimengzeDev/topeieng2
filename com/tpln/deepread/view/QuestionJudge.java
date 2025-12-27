package com.tpln.deepread.view

import android.content.Context
import android.view.View
import android.view.View.OnClickListener
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.deepread.bean.DeepReadData
import com.tpln.deepread.databinding.DrStateQuestionJudgeBinding
import com.tpln.deepread.impl.OnQuestionListener
import java.util.ArrayList

class QuestionJudge {
   private final var FILE_BASE: String?
   private final var binding: DrStateQuestionJudgeBinding?
   private final var inputAns: String?
   private final var model: DeepReadData?
   private final val onClickListener: OnClickListener
   private final var optionList: ArrayList<String>?
   private final var questionListener: OnQuestionListener?


   @SensorsDataInstrumented
   @JvmStatic
   fun `initQuestionJudge$lambda-0`(var0: QuestionJudge, var1: ArrayList, var2: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `onClickListener$lambda-1`(var0: QuestionJudge, var1: View) {
   }

   public fun initQuestionJudge(context: Context?, model: DeepReadData): View? {
      return null;
   }
}
