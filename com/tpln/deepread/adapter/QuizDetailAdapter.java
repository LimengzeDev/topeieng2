package com.tpln.deepread.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView.Adapter
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.deepread.adapter.ChoiceImageAdapter.OnItemImgChangeListener
import com.tpln.deepread.adapter.ChoiceTextAdapter.OnItemTextChangeListener
import com.tpln.deepread.bean.ChoiceItem
import com.tpln.deepread.databinding.DrItemQuizDetailBinding

class QuizDetailAdapter(mContext: Context, list: List<ChoiceItem>?, listener: com.tpln.deepread.adapter.QuizDetailAdapter.OnItemChangeListener?)
   : Adapter<ViewHolder> {
   private final var imageWidth: Int
   private final val inflater: LayoutInflater
   private final val mContext: Context
   private final var mDatas: MutableList<ChoiceItem>
   private final var mOnItemChangeListener: com.tpln.deepread.adapter.QuizDetailAdapter.OnItemChangeListener?
   private final val mOnItemImgChangeListener: OnItemImgChangeListener
   private final val mOnItemTextChangeListener: OnItemTextChangeListener
   private final val mapSelect: MutableMap<Int, ChoiceItem>
   public final val selectDatas: Map<Int, ChoiceItem>
      public final get() {
         return null;
      }



   @SensorsDataInstrumented
   @JvmStatic
   fun `onBindViewHolder$lambda-0`(var0: Array<java.lang.String>, var1: View) {
   }

   public open fun getItemCount(): Int {
      return 0;
   }

   @SuppressLint(["UseCompatLoadingForDrawables"])
   public open fun onBindViewHolder(holder: ViewHolder, position: Int) {
   }

   public open fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
      return null;
   }

   private inner class ContentHolder(itemView: View?) : ViewHolder {
      QuizDetailAdapter this$0;

      public final var binding: DrItemQuizDetailBinding?
         internal set

   }

   interface OnItemChangeListener {
      public abstract fun onChange(exerciseID: String?, mapSelect: Map<Int, ChoiceItem>) {
      }
   }
}
