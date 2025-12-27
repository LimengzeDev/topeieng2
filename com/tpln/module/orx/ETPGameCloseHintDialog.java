package com.tpln.module.orx

import android.app.Activity
import com.tpln.refactor.databinding.DialogEtpGameHintBinding
import com.tpln.view.dialog.BaseDialog

class ETPGameCloseHintDialog(mActivity: Activity, isFive: Boolean) : BaseDialog<DialogEtpGameHintBinding> {
   private final val activity: Activity
   private final val isFive: Boolean


   private fun toDismiss() {
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun initView(binding: DialogEtpGameHintBinding) {
   }

   public open fun initWidthHeight() {
   }

   public fun showDialog() {
   }
}
