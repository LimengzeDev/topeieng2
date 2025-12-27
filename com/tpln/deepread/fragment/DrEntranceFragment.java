package com.tpln.deepread.fragment

import android.content.Context
import android.content.res.AssetFileDescriptor
import android.os.Bundle
import android.os.Handler
import android.view.View
import android.view.View.OnClickListener
import com.alibaba.android.arouter.facade.annotation.Route
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil
import com.tpln.deepread.databinding.DrFragmentEntranceBinding
import com.tpln.deepread.model.DrEntraceViewModel
import com.tpln.mvvm.fragment.UiStateFragment
import com.tpln.mvvm.viewmodel.BaseViewModel

@Route(name = "精读入口", path = "/deepread/entrance")
class DrEntranceFragment : UiStateFragment<DrFragmentEntranceBinding> {
   private final var isBookFirstUse: Boolean
   private final var isDrPlayInTro: Boolean
   private final var isFirst: Boolean
   private final var isShowAttention: Boolean
   private final val mHandler: Handler
   private final val mOnClickListener: OnClickListener
   public final val mViewModel: DrEntraceViewModel
      public final get() {
         return null;
      }

   private final var mediaPlayerUtil: MediaPlayerUtil?


   private fun gotoDrMain() {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `mOnClickListener$lambda-4`(var0: DrEntranceFragment, var1: View) {
   }

   @JvmStatic
   fun `onViewCreated$lambda-1`(var0: DrEntranceFragment) {
   }

   private fun setI5Theme() {
   }

   private fun showAttention(isShow: Boolean, isForce: Boolean) {
   }

   private fun startMediaPlayer(assetFileDescriptor: AssetFileDescriptor?) {
   }

   private fun voiceAttention(isShow: Boolean) {
   }

   private fun voiceEntrance(isShow: Boolean) {
   }

   public open fun bindVm(): BaseViewModel {
      return null;
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
   }

   public open fun onAttach(context: Context) {
   }

   public open fun onDestroyView() {
   }

   public open fun onDetach() {
   }

   public open fun onPause() {
   }

   public open fun onViewCreated(view: View, savedInstanceState: Bundle?) {
   }

   public open fun setUserVisibleHint(isVisibleToUser: Boolean) {
   }
}
