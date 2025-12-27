package com.tpln.deepread.fragment

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.DialogFragment
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.deepread.bean.DrSelfRankModel
import com.tpln.deepread.databinding.DrFragmentMyEmnlemBinding

class DrMyEmblemFragment : DialogFragment {
   private java.lang.String[] arrayTitles;

   private final val arrayTitles: Array<String>?
   private final lateinit var binding: DrFragmentMyEmnlemBinding
   private final var mClickEvent: ((Int) -> Unit)?
   private final var mDate: DrSelfRankModel?


   private fun initObserver() {
   }

   private fun initView() {
   }

   @SuppressLint(["SetTextI18n"])
   private fun setSelfData() {
   }

   public open fun onActivityCreated(savedInstanceState: Bundle?) {
   }

   public open fun onCreate(savedInstanceState: Bundle?) {
   }

   public open fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
      return null;
   }

   public open fun onDestroy() {
   }

   @SensorsDataInstrumented
   fun onHiddenChanged(var1: Boolean) {
   }

   @SensorsDataInstrumented
   public open fun onResume() {
   }

   public open fun onStart() {
   }

   @SensorsDataInstrumented
   fun onViewCreated(var1: View, var2: Bundle) {
   }

   public fun setData(model: DrSelfRankModel, clickListener: ((Int) -> Unit)?) {
   }

   @SensorsDataInstrumented
   fun setUserVisibleHint(var1: Boolean) {
   }
}
