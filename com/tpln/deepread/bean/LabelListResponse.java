package com.tpln.deepread.bean

class LabelListResponse {
   public final var data: MutableList<com.tpln.deepread.bean.LabelListResponse.DataBean>?
      internal set


   class DataBean {
      public final var bookId: String?
         internal set
      public final var creatTime: String?
         internal set
      private final var favoriteSentenceId: String?
      public final var isFavorite: String?
         internal set
      public final var sentence: String?
         internal set
      public final var sentenceIndex: Int
         internal set
      public final var sentenceTags: String?
         internal set
      public final var studentId: String?
         internal set
      public final var tagNum: String?
         internal set


      public fun getFavoriteSentenceId(): Any? {
         return null;
      }

      public fun setFavoriteSentenceId(favoriteSentenceId: String?) {
      }
   }
}
