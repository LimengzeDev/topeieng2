package com.tpln.passbook.adapter

import android.content.Context
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.passbook.adapter.base.BaseAdapter
import com.tpln.passbook.databinding.PassbookItemPersonalDetailDateBinding
import com.tpln.passbook.net.bean.PassBookBean

class PersonalDateAdapter(context: Context, parentPage_: Int, sunMoonPosition_: Int) : BaseAdapter<PassBookBean> {
   private final var dateStr: String?
   private final var isShowTotalSecond: Int
   private final var mCurrentParentPageType: Int
   private final var sunMoonPosition: Int


   private fun bindAudioVisualHolder(
      binding: PassbookItemPersonalDetailDateBinding?,
      holder: com.tpln.passbook.adapter.PersonalDateAdapter.ContentHolder,
      position: Int
   ) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `bindAudioVisualHolder$lambda-12`(var0: PersonalDateAdapter, var1: Int, var2: PassBookBean, var3: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `bindAudioVisualHolder$lambda-13`(var0: PersonalDateAdapter, var1: Int, var2: PassBookBean, var3: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `bindAudioVisualHolder$lambda-14`(var0: PersonalDateAdapter, var1: Int, var2: PassBookBean, var3: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `onBindViewHolder$lambda-0`(var0: PersonalDateAdapter, var1: Int, var2: PassBookBean, var3: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `onBindViewHolder$lambda-10`(var0: PersonalDateAdapter, var1: Int, var2: PassBookBean, var3: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `onBindViewHolder$lambda-11`(var0: PersonalDateAdapter, var1: Int, var2: PassBookBean, var3: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `onBindViewHolder$lambda-2`(var0: PersonalDateAdapter, var1: Int, var2: PassBookBean, var3: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `onBindViewHolder$lambda-3`(var0: PersonalDateAdapter, var1: Int, var2: PassBookBean, var3: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `onBindViewHolder$lambda-4`(var0: PersonalDateAdapter, var1: Int, var2: PassBookBean, var3: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `onBindViewHolder$lambda-5`(var0: PersonalDateAdapter, var1: Int, var2: PassBookBean, var3: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `onBindViewHolder$lambda-8`(var0: PersonalDateAdapter, var1: Int, var2: PassBookBean, var3: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `onBindViewHolder$lambda-9`(var0: PersonalDateAdapter, var1: Int, var2: PassBookBean, var3: View) {
   }

   public override fun onBindViewHolder(holder: ViewHolder, position: Int) {
   }

   public override fun onCreateHolderChild(parent: ViewGroup, viewType: Int): ViewHolder {
      return null;
   }

   public fun setData(parentPage: Int, sunMoonPosition: Int) {
   }

   public fun setShowTotalSecond(isShowTotalSecond: Int?) {
   }

   private class ContentHolder(itemView: View?) : ViewHolder {
      public final var binding: PassbookItemPersonalDetailDateBinding?
         internal set

   }
}
