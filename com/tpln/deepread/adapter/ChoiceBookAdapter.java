package com.tpln.deepread.adapter

import android.content.Context
import com.tpln.deepread.bean.BookState
import com.tpln.deepread.databinding.DrItemLevelBookBinding
import com.tpln.view.adapter.BaseRVSimpleAdapter

class ChoiceBookAdapter(context: Context, mDataList: List<BookState>?, itemClick: ((Int, BookState) -> Unit)?)
   : BaseRVSimpleAdapter<BookState, DrItemLevelBookBinding> {
   public final val context: Context
   public final var currentPos: Int
      internal set
   public final val itemClick: ((Int, BookState) -> Unit)?
   public final var lastPos: Int
      internal set


   public open fun bindOtherViewIfNeed(binding: DrItemLevelBookBinding, t: BookState, position: Int) {
   }

   public fun setSelectLevel(level: Int) {
   }
}
