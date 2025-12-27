package com.tpln.deepread.adapter

import android.annotation.SuppressLint
import android.view.View
import android.view.ViewGroup
import androidx.databinding.ViewDataBinding
import androidx.recyclerview.widget.RecyclerView.Adapter
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.deepread.bean.ChoiceItem

class QuizResultAdapter(quizQuestions: List<ChoiceItem>?) : Adapter<QuizResultAdapter.QuizResultViewHolder> {
   private final val imageWidth: Int
      private final get() {
         return 0;
      }

   private final val itemIsExpandList: MutableList<Boolean>
      private final get() {
         return null;
      }

   private final val quizQuestions: List<ChoiceItem>?


   private fun getNumberDiffLanguage(position: Int): String {
      return null;
   }

   private fun getSelectedList(item: ChoiceItem): List<String> {
      return null;
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `onBindViewHolder$lambda-9$lambda-8$lambda-7$lambda-4`(var0: QuizResultAdapter, var1: Int, var2: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `onBindViewHolder$lambda-9$lambda-8$lambda-7$lambda-6$lambda-5`(var0: java.lang.String, var1: View) {
   }

   public open fun getItemCount(): Int {
      return 0;
   }

   @SuppressLint(["UseCompatLoadingForDrawables", "SetTextI18n", "NotifyDataSetChanged"])
   public open fun onBindViewHolder(holder: com.tpln.deepread.adapter.QuizResultAdapter.QuizResultViewHolder, position: Int) {
   }

   public open fun onCreateViewHolder(parent: ViewGroup, viewType: Int): com.tpln.deepread.adapter.QuizResultAdapter.QuizResultViewHolder {
      return null;
   }

   class QuizResultViewHolder(viewDataBinding: ViewDataBinding) : ViewHolder {
   }
}
