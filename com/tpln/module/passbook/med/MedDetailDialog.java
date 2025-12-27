package com.tpln.module.passbook.med

import android.annotation.SuppressLint
import android.content.Context
import com.tpln.refactor.databinding.DialogMedDetailLayoutBinding
import com.tpln.view.dialog.BaseDialog

class MedDetailDialog(context: Context) : BaseDialog<DialogMedDetailLayoutBinding> {
   public open fun getLayoutId(): Int {
      return 0;
   }

   @SuppressLint(["SetTextI18n"])
   public open fun initView(binding: DialogMedDetailLayoutBinding) {
   }

   public open fun initWidthHeight() {
   }
}
