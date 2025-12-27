package com.tpln.crossprocess

import com.alibaba.android.arouter.facade.template.IProvider

interface ClearHistoryProvider : IProvider {
   public abstract fun clearHistory() {
   }
}
