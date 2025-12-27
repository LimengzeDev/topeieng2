package com.tpln.mailbox.adapter

import android.view.View
import androidx.recyclerview.widget.RecyclerView.Adapter
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.tpln.mailbox.databinding.LetterMailFootviewBinding
import java.util.ArrayList

abstract class BaseAdapter<T> : Adapter<ViewHolder> {
   public final var deleteClickListener: com.tpln.mailbox.adapter.BaseAdapter.OnItemDeleteClickListener<Any>?
      internal set
   protected final var loadType: Int
      internal set
   public final var mData: ArrayList<Any>
      internal set
   public final var onItemClickListener: com.tpln.mailbox.adapter.BaseAdapter.OnItemClickListener<Any>?
      internal set

   @JvmOverloads
   open fun BaseAdapter() {
   }

   @JvmOverloads
   open fun BaseAdapter(var1: ArrayList<T>) {
   }

   public fun getIndexEntity(index: Int): Any? {
      return null;
   }

   public open fun getItemCount(): Int {
      return 0;
   }

   public open fun getItemViewType(position: Int): Int {
      return 0;
   }

   class FootLoadHolder(itemView: View) : ViewHolder {
      public final var binding: LetterMailFootviewBinding?
         internal set

   }

   interface OnItemClickListener<T> {
      public abstract fun onItemClickListener(position: Int, model: Any) {
      }
   }

   interface OnItemDeleteClickListener<T> {
      public abstract fun onItemDeleteClickListener(position: Int, model: Any) {
      }
   }
}
