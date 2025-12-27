package com.tpln.deepread.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Typeface
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.lifecycle.MutableLiveData
import androidx.recyclerview.widget.RecyclerView.Adapter
import com.tpln.deepread.adapter.holder.DrListBaseHolder
import com.tpln.deepread.bean.IntensiveMessageVo
import com.tpln.deepread.databinding.DrListItemBinding
import java.util.ArrayList

class DrListAdapter(context: Context, typeface: Typeface) : Adapter<DrListBaseHolder<DrListItemBinding>> {
   public final val context: Context
   public final val datas: ArrayList<IntensiveMessageVo>
      public final get() {
         return null;
      }

   private final val inflater: LayoutInflater
   public final var mDatas: ArrayList<IntensiveMessageVo>
      internal set
   public final var onClickLiveDate: MutableLiveData<IntensiveMessageVo>
      internal set
   public final val typeface: Typeface


   private fun dealLock(list: List<IntensiveMessageVo>?) {
   }

   private fun dealStartsView(position: Int, holder: DrListBaseHolder<DrListItemBinding>) {
   }

   @SuppressLint(["SetTextI18n"])
   private fun mInitImage(data: IntensiveMessageVo, imageView: ImageView, textView: TextView, binding: DrListItemBinding, type: Int, position: Int) {
   }

   public fun addMoreData(list: ArrayList<IntensiveMessageVo>?) {
   }

   public fun addMoreDataAtTop(list: List<IntensiveMessageVo>?) {
   }

   public fun addMoreDataTop(vo: IntensiveMessageVo) {
   }

   public fun bookStatusInit(imageView: ImageView, tvStatus: TextView, tvScale: TextView, data: IntensiveMessageVo) {
   }

   public fun clear() {
   }

   public open fun getItemCount(): Int {
      return 0;
   }

   public open fun onBindViewHolder(holder: DrListBaseHolder<DrListItemBinding>, position: Int) {
   }

   public open fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DrListBaseHolder<DrListItemBinding> {
      return null;
   }

   public fun setData(list: ArrayList<IntensiveMessageVo>) {
   }
}
