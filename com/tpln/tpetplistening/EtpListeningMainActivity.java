package com.tpln.tpetplistening

import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.tpetplistening.databinding.ActivityEtpListenMainBinding
import com.tpln.tpetplistening.viewModel.ETPListenReadViewModel

@Route(path = "/ETPListen/main")
class EtpListeningMainActivity : UiStateActivity<ActivityEtpListenMainBinding> {
   private final val viewModel: ETPListenReadViewModel


   private fun updatePlugin() {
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
}
