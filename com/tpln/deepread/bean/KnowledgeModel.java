package com.tpln.deepread.bean

class KnowledgeModel {
   private final var knowledge: List<com.tpln.deepread.bean.KnowledgeModel.KnowledgeBean>?


   public fun getKnowledge(): List<com.tpln.deepread.bean.KnowledgeModel.KnowledgeBean>? {
      return null;
   }

   public fun setKnowledge(knowledge: List<com.tpln.deepread.bean.KnowledgeModel.KnowledgeBean>?) {
   }

   class KnowledgeBean {
      public final var detail: List<com.tpln.deepread.bean.KnowledgeModel.KnowledgeBean.DetailBean>?
         internal set
      public final var sentenceIndex: Int
         internal set


      class DetailBean {
         public final var content: List<com.tpln.deepread.bean.KnowledgeModel.KnowledgeBean.DetailBean.ContentBean>?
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
