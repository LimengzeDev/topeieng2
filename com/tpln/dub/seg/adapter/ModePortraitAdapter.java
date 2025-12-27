package com.tpln.dub.seg.adapter

import android.content.Context
import com.tpln.dub.databinding.ItemModeportDubBinding
import com.tpln.dub.seg.mode.ModePortModel
import com.tpln.view.adapter.BaseRVSimpleAdapter

class ModePortraitAdapter(context: Context, disableDubbing: Boolean, itemClick: (Int, ModePortModel) -> Unit)
   : BaseRVSimpleAdapter<ModePortModel, ItemModeportDubBinding> {
   private final var disableDubbing: Boolean


   public open fun bindOtherViewIfNeed(binding: ItemModeportDubBinding, t: ModePortModel, position: Int) {
   }

   public fun updateDisableDubbing(disableDubbing: Boolean) {
   }
}
