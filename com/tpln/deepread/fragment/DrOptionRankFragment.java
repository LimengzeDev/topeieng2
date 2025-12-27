package com.tpln.deepread.fragment

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.DialogFragment
import com.scwang.smartrefresh.layout.api.RefreshLayout
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.deepread.adapter.DrOptionRankAdapter
import com.tpln.deepread.bean.DrSelfRankModel
import com.tpln.deepread.databinding.DrFragmentOptionRankBinding
import com.tpln.deepread.model.DrOptionRankModel

class DrOptionRankFragment : DialogFragment {
   @JvmStatic
   public DrOptionRankFragment.Companion Companion = new DrOptionRankFragment.Companion(null);
   @JvmStatic
   private int NONE_RANK = -1;
   @JvmStatic
   private int PAGE_SIZE = 10;

   private final lateinit var binding: DrFragmentOptionRankBinding
   private final val countryRankList: Unit
      private final get() {
         return null;
      }

   private final val mAdapter: DrOptionRankAdapter
   private final var mPageNo: Int
   private final val selfRankList: Unit
      private final get() {
         return null;
      }

   public final val viewModel: DrOptionRankModel
      public final get() {
         return null;
      }



   private fun increasePage() {
   }

   private fun initObserver() {
   }

   private fun initView() {
   }

   @JvmStatic
   fun `initView$lambda-2`(var0: DrOptionRankFragment, var1: RefreshLayout) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `initView$lambda-3`(var0: DrOptionRankFragment, var1: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `initView$lambda-4`(var0: DrOptionRankFragment, var1: View) {
   }

   @SuppressLint(["SetTextI18n"])
   private fun setSelfData(model: DrSelfRankModel) {
   }

   private fun setSelfIconAnim(model: DrSelfRankModel) {
   }

   private fun toRegularPage() {
   }

   public open fun onActivityCreated(savedInstanceState: Bundle?) {
   }

   public open fun onCreate(savedInstanceState: Bundle?) {
   }

   public open fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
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

   @SensorsDataInstrumented
   fun setUserVisibleHint(var1: Boolean) {
   }

   companion object Companion private constructor() {
      private const val NONE_RANK: Int
      private const val PAGE_SIZE: Int

   }
}
