package com.tpln.deepread.view

import android.content.Context
import android.util.AttributeSet
import android.widget.RelativeLayout
import androidx.recyclerview.widget.GridLayoutManager
import com.tpln.deepread.adapter.ChoiceImageAdapter.OnItemImgChangeListener
import com.tpln.deepread.databinding.ChoiceViewBinding

class ChoiceImageView : RelativeLayout {
   private final var binding: ChoiceViewBinding?
   private final var layoutManager: GridLayoutManager?




   private fun init(context: Context) {
   }

   public fun setDatas(isSingle: Boolean, rootPath: String?, parentPosition: Int, list: List<String>?, listener: OnItemImgChangeListener?) {
   }

   public fun setDatas(
      isSingle: Boolean,
      rootPath: String?,
      mapSelect: MutableMap<Int, String>?,
      parentPosition: Int,
      list: List<String>?,
      listener: OnItemImgChangeListener?
   ) {
   }
}
