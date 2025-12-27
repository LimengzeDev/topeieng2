package com.tpln.module.personal.word.space

import android.graphics.Rect
import android.view.View
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.ItemDecoration
import androidx.recyclerview.widget.RecyclerView.State

class FlexSpaceItemDecoration(verticalSpace: Int, horizontalSpace: Int) : ItemDecoration {
   private final val horizontalSpace: Int
   private final val verticalSpace: Int


   public open fun getItemOffsets(outRect: Rect, view: View, parent: RecyclerView, state: State) {
   }
}
