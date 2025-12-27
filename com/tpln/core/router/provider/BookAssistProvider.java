package com.tpln.core.router.provider

import android.content.Context
import com.alibaba.android.arouter.facade.template.IProvider

interface BookAssistProvider : IProvider {
   public abstract fun showTranslateDialog(context: Context, bookId: String, type: Int, content: String, onDismiss: () -> Unit, isHideTab: Boolean) {
   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
   }
}
