package com.tpln.core.router.provider

import com.alibaba.android.arouter.facade.template.IProvider

interface LexiconProvider : IProvider {
   public abstract fun saveLexiconData(serverName: String, isWord: Int, content: String, bookId: String, sentenceIndex: String) {
   }

   public abstract fun uploadLexiconData() {
   }
}
