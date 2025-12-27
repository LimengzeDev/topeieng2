package com.tpln.core.router.provider

import com.alibaba.android.arouter.facade.template.IProvider

interface IReaderProvider : IProvider {
   public abstract fun exitIReader() {
   }

   public abstract fun jumpToReadBook(bookId: String, ebookSource: Int) {
   }

   public abstract fun saveReaderSdkDataToFile(dir: String): Boolean {
   }

   public abstract fun setCurrentUid(uid: String) {
   }
}
