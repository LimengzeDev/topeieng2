package com.tpln.deepread.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.DialogFragment
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.deepread.adapter.DrAllEmblemAdapter
import com.tpln.deepread.databinding.DrFragmentAllEmblemBinding
import com.tpln.deepread.model.DrOptionRankModel

class DrAllEmblemFragment : DialogFragment {
   private final lateinit var binding: DrFragmentAllEmblemBinding
   private final val emblemList: Unit
      private final get() {
         return null;
      }

   private final val mAdapter: DrAllEmblemAdapter
   private final var mClickEvent: ((Int) -> Unit)?
   private final var mPageNo: Int
   public final val viewModel: DrOptionRankModel
      public final get() {
         return null;
      }



   private fun initObserver() {
   }

   private fun initView() {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `initView$lambda-3`(var0: DrAllEmblemFragment, var1: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `initView$lambda-4`(var0: DrAllEmblemFragment, var1: View) {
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

   public fun setListener(clickListener: ((Int) -> Unit)?) {
   }

   @SensorsDataInstrumented
   fun setUserVisibleHint(var1: Boolean) {
   }
}
