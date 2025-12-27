package com.tpln.deepread.adapter

import android.content.Context
import com.tpln.deepread.bean.DrLevelState
import com.tpln.deepread.databinding.DrItemLevelAreaBinding
import com.tpln.view.adapter.BaseRVSimpleAdapter

class ChoiceLevelAreaAdapter(context: Context, mDataList: List<DrLevelState>?, itemClick: ((Int, DrLevelState) -> Unit)?)
   : BaseRVSimpleAdapter<DrLevelState, DrItemLevelAreaBinding> {
   public final val context: Context
   public final var currentPos: Int
      internal set
   private final val itemClick: ((Int, DrLevelState) -> Unit)?
   public final var lastPos: Int
      internal set


   public open fun bindOtherViewIfNeed(binding: DrItemLevelAreaBinding, t: DrLevelState, position: Int) {
   }

   public fun setSelectLevel(level: Int) {
   }
}
