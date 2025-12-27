package com.tpln.deepread.adapter.holder

import androidx.databinding.ViewDataBinding
import androidx.recyclerview.widget.RecyclerView.ViewHolder

class DrListBaseHolder<T extends ViewDataBinding>(binding: Any) : ViewHolder {
   private T binding;

   public final var binding: Any
      internal set

}
