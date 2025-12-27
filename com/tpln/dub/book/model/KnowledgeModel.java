package com.tpln.dub.book.model

class KnowledgeModel {
   private final var knowledge: List<com.tpln.dub.book.model.KnowledgeModel.KnowledgeBean>?


   public fun getKnowledge(): List<com.tpln.dub.book.model.KnowledgeModel.KnowledgeBean>? {
      return null;
   }

   public fun setKnowledge(knowledge: List<com.tpln.dub.book.model.KnowledgeModel.KnowledgeBean>?) {
   }

   class KnowledgeBean {
      public final var detail: List<com.tpln.dub.book.model.KnowledgeModel.KnowledgeBean.DetailBean>?
         internal set
      public final var sentenceIndex: Int
         internal set


      class DetailBean {
         public final var content: List<com.tpln.dub.book.model.KnowledgeModel.KnowledgeBean.DetailBean.ContentBean>?
            internal set
         public final var keyWord: String?
            internal set
         public final var keyWordIndex: Int
            internal set
         public final var keyWordType: Int
            internal set
         public final var labelPoint: String?
            internal set
         public final var sentenceContent: String?
            internal set
         public final var title: String?
            internal set


         class ContentBean {
            public final var label: String?
               internal set
            public final var labelContent: String?
               internal set

         }
      }
   }
}
