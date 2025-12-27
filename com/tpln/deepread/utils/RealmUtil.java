package com.tpln.deepread.utils

import com.readapp.basecommon.database.PutReadStatusModel
import io.realm.Realm
import io.realm.RealmResults

class RealmUtil private constructor() {
   @JvmStatic
   public RealmUtil.Companion Companion = new RealmUtil.Companion(null);
   @JvmStatic
   private int ONE = 1;
   @JvmStatic
   private int ZERO = 0;
   @JvmStatic
   private RealmUtil instance;

   private final var realm: Realm?


   private fun setBookRealmData(model: PutReadStatusModel, thisSentencesTime: Long, readModel: Int, currentSentence: Int, isPass: Boolean, readPass: Boolean) {
   }

   private fun updateBookRealmData(
      model: PutReadStatusModel,
      update: PutReadStatusModel,
      thisSentencesTime: Long,
      readModel: Int,
      currentSentence: Int,
      isPass: Boolean,
      readSentencesTime: Long,
      readPass: Boolean
   ) {
   }

   private fun writeLog(s: String, thisSentencesTime: Long) {
   }

   public fun checkReadStatus(uid: String?): RealmResults<PutReadStatusModel>? {
      return null;
   }

   public fun clearAllData() {
   }

   public fun closeRealm() {
   }

   public fun delReadSpokenStatus(uid: String?) {
   }

   public fun delReadStatus(uid: String?) {
   }

   public fun insertReadStatus(model: PutReadStatusModel) {
   }

   public fun updateReadStatus(
      model: PutReadStatusModel,
      thisSentencesTime: Long,
      currentSentence: Int,
      readModel: Int,
      isPass: Boolean,
      readSentencesTime1: Long,
      readPass: Boolean
   ) {
   }

   public fun updateReadStatus(model: PutReadStatusModel, thisSentencesTime: Long, isComplate: Boolean) {
   }

   companion object Companion private constructor() {
      public final val ONE: Int
      public final val ZERO: Int
      private final var instance: RealmUtil?


      public fun getInstance(): RealmUtil? {
         return null;
      }
   }
}
