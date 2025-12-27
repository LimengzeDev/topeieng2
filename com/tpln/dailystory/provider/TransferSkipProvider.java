package com.tpln.dailystory.provider

import androidx.fragment.app.FragmentActivity
import com.alibaba.android.arouter.facade.template.IProvider

interface TransferSkipProvider : IProvider {
   public abstract fun downLoadMP3(videoUrl: String?, listener: (Boolean) -> Unit) {
   }

   public abstract fun openThinkDay(fragmentActivity: FragmentActivity?) {
   }
}
