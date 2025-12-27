package com.tpln.dub.view

import android.content.Context
import android.widget.Button
import android.widget.TextView
import com.tpln.dub.databinding.DubDialogTipsRootBinding
import com.tpln.view.dialog.BaseDialog
import com.tpln.view.dialog.DialogButtonType

class CommonDialog(context: Context, param: DialogDubInput, callback: (CommonDialog, DialogButtonType) -> Unit) : BaseDialog<DubDialogTipsRootBinding> {
   private final var btnCancel: Button?
   private final var btnSure: Button?
   public final val callback: (CommonDialog, DialogButtonType) -> Unit
   public final val param: DialogDubInput
   private final var tvContent: TextView?
   private final var tvTitle: TextView?


   public open fun dismiss() {
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun initView(binding: DubDialogTipsRootBinding) {
   }

   public open fun initWidthHeight() {
   }
}
