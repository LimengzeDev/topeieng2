package com.tpln.dub.video.model

import java.io.Serializable

class SpokenIpeiyinModel : Serializable {
   public final var id: Int
      internal set
   public final var isCallSrt: Int
      internal set
   public final var level: Int
      internal set
   public final var name: String?
      internal set
   public final var priority: Int
      internal set
   public final var sentenceList: MutableList<com.tpln.dub.video.model.SpokenIpeiyinModel.SentenceListBean?>?
      internal set
   public final var totalTime: Int
      internal set
   public final var type: Int
      internal set


   class SentenceListBean : Serializable {
      public final var content_cn: String?
         internal set
      public final var content_en: String?
         internal set
      public final var play_begin: Int
         public final get() {
            return 0;
         }

         internal set
      public final var play_end: Int
         public final get() {
            return 0;
         }

         internal set
      public final var time_begin: Int
         internal set
      public final var time_end: Int
         internal set

   }
}
