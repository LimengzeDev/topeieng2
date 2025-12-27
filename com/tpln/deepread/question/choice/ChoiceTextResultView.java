package com.tpln.deepread.question.choice

import android.annotation.SuppressLint
import android.content.Context
import android.util.AttributeSet
import android.widget.RelativeLayout
import androidx.recyclerview.widget.LinearLayoutManager
import com.tpln.deepread.databinding.ChoiceResultViewBinding

class ChoiceTextResultView : RelativeLayout {
   public final lateinit var binding: ChoiceResultViewBinding
      internal set
   private final var itemTextSize: Float
   private final var layoutManager: LinearLayoutManager?




   private fun init(context: Context) {
   }

   public fun setQuizData(selectedList: List<String>, answerList: List<String>, optionList: List<String>?) {
   }
}
