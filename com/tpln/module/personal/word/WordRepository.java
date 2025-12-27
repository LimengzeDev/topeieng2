package com.tpln.module.personal.word

import com.tpln.bookassist.translate.TranslateEntity
import com.tpln.module.personal.PageBean
import com.tpln.module.personal.word.entry.Classify
import com.tpln.module.personal.word.entry.Word
import com.tpln.module.personal.word.entry.WordModule
import com.tpln.mvvm.repo.BaseRepository
import com.tpln.network.entity.Result
import okhttp3.RequestBody

class WordRepository : BaseRepository<WordApiService> {
   public suspend fun cancelCollectWord(body: RequestBody): Result<Boolean> {
      return null;
   }

   public suspend fun getEtpWordList(body: RequestBody): Result<PageBean<String>> {
      return null;
   }

   public suspend fun getEtpWordListBySort(body: RequestBody): Result<PageBean<Classify>> {
      return null;
   }

   public suspend fun getHomeWordList(): Result<List<WordModule>> {
      return null;
   }

   public suspend fun wordEtpSearch(body: RequestBody): Result<Word> {
      return null;
   }

   public suspend fun wordSearch(body: RequestBody): Result<TranslateEntity> {
      return null;
   }
}
