package com.tpln.deepread.view

import android.content.Context
import android.util.AttributeSet
import android.widget.RelativeLayout
import androidx.recyclerview.widget.GridLayoutManager
import com.tpln.deepread.databinding.ChoiceResultViewBinding

class ChoiceImageResultView : RelativeLayout {
   public final lateinit var binding: ChoiceResultViewBinding
      internal set
   private final var layoutManager: GridLayoutManager?




   private fun init(context: Context) {
   }

   public fun setDatas(isSingle: Boolean, rootPath: String, selectedList: List<String>, answerList: List<String>, optionList: List<String>?) {
   }
}
