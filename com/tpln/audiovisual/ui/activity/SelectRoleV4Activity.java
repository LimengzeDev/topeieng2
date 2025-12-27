package com.tpln.audiovisual.ui.activity

import android.content.BroadcastReceiver
import android.content.res.Configuration
import android.os.Bundle
import android.view.KeyEvent
import androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.audiovisual.databinding.ActivityInitationSelectRoleBinding
import com.tpln.audiovisual.model.EpisodeDetailMode
import com.tpln.audiovisual.model.ReadingRoleVo
import com.tpln.audiovisual.viewmodel.AudioVisualGameViewModel
import com.tpln.core.router.provider.SmartGoHomeService
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import java.util.ArrayList

@Route(name = "视听跟读选择角色页", path = "/audiovisual/select_role")
class SelectRoleV4Activity : UiStateActivity<ActivityInitationSelectRoleBinding> {
   private final var isInitOk: Boolean
   private final var mAudioSource: String
   private final val mDefaultPageCount: Int
   private final var mEntryStepData: EpisodeDetailMode?
   private final var mPosition: Int
   private final var mPrePageOrientation: Int
   private final lateinit var mRoleList: ArrayList<ReadingRoleVo>
   private final val mSmartService: SmartGoHomeService?
      private final get() {
         return null;
      }

   private final val mViewModel: AudioVisualGameViewModel
      private final get() {
         return null;
      }

   private final var onPageChangeCallback: OnPageChangeCallback?
   private final val receiver: BroadcastReceiver


   private fun enterEpisodeForMedSkip(nextAudioVisualEpisodeId: Long?) {
   }

   private fun hideBottomUIMenu() {
   }

   @JvmStatic
   fun `initObserve$lambda-12`(var0: SelectRoleV4Activity, var1: Result) {
   }

   private fun selectRoleAndStart(roleInfo: ReadingRoleVo) {
   }

   private fun settlementForBackToMain() {
   }

   private fun toastError(errorMsg: String?) {
   }

   public open fun bindVm(): BaseViewModel {
      return null;
   }

   public open fun finish() {
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun initArgus() {
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
   }

   public open fun onConfigurationChanged(newConfig: Configuration) {
   }

   protected open fun onCreate(savedInstanceState: Bundle?) {
   }

   protected open fun onDestroy() {
   }

   public open fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
      return false;
   }

   protected open fun onResume() {
   }

   public open fun sensorsExposure() {
   }

   public open fun sensorsLeave(duration: Long) {
   }
}
