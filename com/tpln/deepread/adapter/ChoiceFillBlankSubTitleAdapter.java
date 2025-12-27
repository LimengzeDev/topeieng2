package com.tpln.deepread.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView.Adapter
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.tpln.deepread.databinding.DrItemViewChoiceFillMutipleBinding
import com.tpln.deepread.fill.FillChoiceManager
import com.tpln.deepread.fill.FillChoiceManager.OnFillBlankClickListener

class ChoiceFillBlankSubTitleAdapter(context: Context, list: List<String>?, listener: OnFillBlankClickListener) : Adapter<ViewHolder> {
   @JvmStatic
   public ChoiceFillBlankSubTitleAdapter.Companion Companion = new ChoiceFillBlankSubTitleAdapter.Companion(null);
   @JvmStatic
   private java.lang.String TAG_FILL = "_";

   public final val allItemSpan: Map<Int, FillChoiceManager>
      public final get() {
         return null;
      }

   public final val defalutFillChoiceManager: FillChoiceManager?
      public final get() {
         return null;
      }

   private final val inflater: LayoutInflater
   private final val lineWidth: Int
   private final var mDatas: List<String>?
   private final var mDefalutFillChoiceManager: FillChoiceManager?
   private final val mOnFillBlankClickListener: OnFillBlankClickListener
   private final val mapSpanManager: MutableMap<Int, FillChoiceManager>


   public fun getFillChoiceManager(position: Int): FillChoiceManager? {
      return null;
   }

   public open fun getItemCount(): Int {
      return 0;
   }

   public open fun onBindViewHolder(holder: ViewHolder, position: Int) {
   }

   public open fun onCreateViewHolder(parent: ViewGroup, viewType: Int): com.tpln.deepread.adapter.ChoiceFillBlankSubTitleAdapter.ContentHolder {
      return null;
   }

   public fun removeText(fillChoiceManager: FillChoiceManager?) {
   }

   public fun spanSize(): Int {
      return 0;
   }

   companion object Companion private constructor() {
      private const val TAG_FILL: String

   }

   inner class ContentHolder(itemView: View?) : ViewHolder {
      ChoiceFillBlankSubTitleAdapter this$0;

      public final var binding: DrItemViewChoiceFillMutipleBinding?
         internal set

   }
}
