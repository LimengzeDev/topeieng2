package com.tpln.module.personal.word

import com.tpln.bookassist.translate.TranslateEntity
import com.tpln.module.personal.PageBean
import com.tpln.module.personal.word.entry.Classify
import com.tpln.module.personal.word.entry.Word
import com.tpln.module.personal.word.entry.WordModule
import com.tpln.network.entity.BaseModel
import okhttp3.RequestBody
import retrofit2.http.POST

interface WordApiService {
   @POST("english-etp-word-web/game/cancelCollectWord")
   public abstract suspend fun cancelCollectWord(body: RequestBody): BaseModel<Boolean> {
   }

   @POST("/english-etp-word-web/game/getEtpWordList")
   public abstract suspend fun getEtpWordList(body: RequestBody): BaseModel<PageBean<String>> {
   }

   @POST("/english-etp-word-web/game/getEtpWordListBySort")
   public abstract suspend fun getEtpWordListBySort(body: RequestBody): BaseModel<PageBean<Classify>> {
   }

   @POST("/tope-student-web/collectWord/getHomeWordList")
   public abstract suspend fun getHomeWordList(): BaseModel<List<WordModule>> {
   }

   @POST("english-etp-word-web/game/translateWord")
   public abstract suspend fun wordEtpSearch(body: RequestBody): BaseModel<Word> {
   }

   @POST("english-book-web/studentWordClick/wordSeach")
   public abstract suspend fun wordSearch(body: RequestBody): BaseModel<TranslateEntity> {
   }
}
