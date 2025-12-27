package com.tpln.module.devLog.sdcard

import android.content.Context
import com.tpln.refactor.databinding.SdcardLogDialogBinding
import com.tpln.view.dialog.BaseDialog

class SDCardLogDialog(mContext: Context, showContent: String) : BaseDialog<SdcardLogDialogBinding> {
   private final val mContext: Context
   private final val showContent: String


   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun initView(binding: SdcardLogDialogBinding) {
   }

   public open fun initWidthHeight() {
   }
}
