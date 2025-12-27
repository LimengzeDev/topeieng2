package com.tpln.deepread.adapter

import android.content.Context
import com.tpln.deepread.bean.Level
import com.tpln.deepread.databinding.DrItemLevelUnitBinding
import com.tpln.view.adapter.BaseRVSimpleAdapter

class ChoiceLevelAdapter(context: Context, mDataList: List<Level>?, itemClick: ((Int, Level) -> Unit)?) : BaseRVSimpleAdapter<Level, DrItemLevelUnitBinding> {
   public final val context: Context
   public final var currentPos: Int
      internal set
   public final val itemClick: ((Int, Level) -> Unit)?
   public final var lastPos: Int
      internal set


   public open fun bindOtherViewIfNeed(binding: DrItemLevelUnitBinding, t: Level, position: Int) {
   }

   public fun setSelectLevel(level: Int) {
   }
}
