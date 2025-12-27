package com.tpln.enbook.base.dialog

import android.content.Context
import com.tpln.enbook.R
import com.tpln.enbook.databinding.EnbookDialogPassBinding
import com.tpln.view.exts.DialogKt
import kotlin.jvm.internal.Intrinsics

class EnPassDialog(mContext: Context) : com.tpln.view.dialog.BaseDialog<EnbookDialogPassBinding> {
   private final val mContext: Context

   init {
      Intrinsics.g(var1, "mContext");
      super(var1);
      this.mContext = var1;
   }

   public open fun getLayoutId(): Int {
      return R.layout.enbook_dialog_pass;
   }

   public open fun initView(binding: EnbookDialogPassBinding) {
      Intrinsics.g(var1, "binding");
   }

   public open fun initWidthHeight() {
      DialogKt.setWidthHeight(this, 1.0F, 1.0F);
   }
}
