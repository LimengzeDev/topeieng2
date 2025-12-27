package com.tpln.deepread.view

import android.content.Context
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.deepread.adapter.ChoiceImageAdapter
import com.tpln.deepread.adapter.ChoiceTextAdapter
import com.tpln.deepread.bean.DeepReadData
import com.tpln.deepread.impl.OnQuestionListener
import com.tpln.deepread.question.choice.ChoiceTextView

class QuestionSelect(FILE_BASE: String, questionListener: OnQuestionListener?) :
   ChoiceTextAdapter.OnItemTextChangeListener,
   ChoiceImageAdapter.OnItemImgChangeListener {
   private final val FILE_BASE: String
   private final var choiceImageView: ChoiceImageView?
   private final var choiceTextView: ChoiceTextView?
   private final lateinit var model: DeepReadData
   private final var picture: ImageView?
   private final val questionListener: OnQuestionListener?
   private final var title: TextView?


   @SensorsDataInstrumented
   @JvmStatic
   fun `initSelectQuestion$lambda-0`(var0: QuestionSelect, var1: DeepReadData, var2: View) {
   }

   private fun switchKey(key: Int): String {
      return null;
   }

   public fun initSelectQuestion(context: Context?, model: DeepReadData): View {
      return null;
   }

   public override fun onChange(parentPosition: Int, mapSelect: MutableMap<Int, String>?) {
   }
}
