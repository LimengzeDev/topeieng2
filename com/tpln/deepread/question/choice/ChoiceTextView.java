package com.tpln.deepread.question.choice

import android.content.Context
import android.util.AttributeSet
import android.widget.RelativeLayout
import androidx.recyclerview.widget.LinearLayoutManager
import com.tpln.deepread.adapter.ChoiceTextAdapter.OnItemTextChangeListener
import com.tpln.deepread.databinding.ChoiceViewBinding

class ChoiceTextView : RelativeLayout {
   private final var binding: ChoiceViewBinding?
   private final var itemTextSize: Float
   private final var layoutManager: LinearLayoutManager?




   private fun init(context: Context) {
   }

   public fun setDatas(isSingle: Boolean, parentPosition: Int, list: List<String>?, listener: OnItemTextChangeListener?) {
   }

   public fun setQuizData(isSingle: Boolean, mapSelect: MutableMap<Int, String>?, parentPosition: Int, list: List<String>?, listener: OnItemTextChangeListener?) {
   }
}
