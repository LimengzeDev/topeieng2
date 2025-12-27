package com.tpln.passbook.adapter.base

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView.Adapter
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.tpln.passbook.databinding.PassbookFootviewBinding

abstract class BaseAdapter<T> : Adapter<ViewHolder> {
   @JvmStatic
   public BaseAdapter.Companion Companion = new BaseAdapter.Companion(null);
   @JvmStatic
   public int LOAD_COMPLETE = 100;
   @JvmStatic
   public int LOAD_EMPTY_FOOTER = 103;
   @JvmStatic
   public int LOAD_ING = 101;
   @JvmStatic
   public int LOAD_OTHERS = 104;
   @JvmStatic
   public int LOAD_OVER = 102;
   @JvmStatic
   public int TYPE_FOOTER = 1;
   @JvmStatic
   public int TYPE_NORMAL = 0;

   public final var datas: MutableList<Any>
      public final get() {
         return null;
      }

      public final set(list) {
      }

   public final var deleteClickListener: com.tpln.passbook.adapter.base.BaseAdapter.OnItemDeleteClickListenerTP<Any>?
      internal set
   public final var inflater: LayoutInflater
      internal set
   public final val lastEntity: Any?
      public final get() {
         return null;
      }

   public final var loadType: Int
      internal set
   public final var mContext: Context
      internal set
   public final var mDatas: MutableList<Any>
      internal set
   public final var mNeedFootView: Boolean
      internal set
   public final var onItemClickListener: com.tpln.passbook.adapter.base.BaseAdapter.OnItemClickListenerTP<Any>?
      internal set

   open fun BaseAdapter(var1: Context, var2: MutableList<T>) {
   }

   public fun cancelLoadding() {
   }

   public fun currentLoadType(): Int {
      return 0;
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

   public open fun onBindViewHolder(holder: ViewHolder, position: Int) {
   }

   public abstract fun onCreateHolderChild(parent: ViewGroup, viewType: Int): ViewHolder {
   }

   public open fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
      return null;
   }

   public fun setDatas(currentPage: Int, list: MutableList<Any>) {
   }

   public fun setDeleteClickListenerTP(listener: com.tpln.passbook.adapter.base.BaseAdapter.OnItemDeleteClickListenerTP<Any>?) {
   }

   public fun setOnItemClickListenerTP(listener: com.tpln.passbook.adapter.base.BaseAdapter.OnItemClickListenerTP<Any>?) {
   }

   public fun showLoadding() {
   }

   companion object Companion private constructor() {
      public const val LOAD_COMPLETE: Int
      public const val LOAD_EMPTY_FOOTER: Int
      public const val LOAD_ING: Int
      public const val LOAD_OTHERS: Int
      public const val LOAD_OVER: Int
      public const val TYPE_FOOTER: Int
      public const val TYPE_NORMAL: Int

   }

   class FootLoadHolder(itemView: View?) : ViewHolder {
      public final var binding: PassbookFootviewBinding?
         internal set

   }

   interface OnItemClickListenerTP<T> {
      public abstract fun onItemClickListenerTP(position: Int, t: Any) {
      }
   }

   interface OnItemDeleteClickListenerTP<T> {
      public abstract fun onItemDeleteClickListenerTP(position: Int, t: Any) {
      }
   }
}
