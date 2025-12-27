package com.tpln.deepread.bean.base

class LookUpModel {
   public final var base: com.tpln.deepread.bean.base.LookUpModel.BaseBean?
      internal set
   public final var phrase: List<com.tpln.deepread.bean.base.LookUpModel.BaseLookUpBean>?
      internal set
   public final var power_sentence: List<com.tpln.deepread.bean.base.LookUpModel.BaseLookUpBean>?
      internal set
   public final var sentence: List<com.tpln.deepread.bean.base.LookUpModel.BaseLookUpBean>?
      internal set


   inner class BaseBean {
      LookUpModel this$0;

      public final var exchange: String?
         internal set
      public final var parts: String?
         internal set
      public final var ph_am: String?
         internal set
      public final var ph_am_mp3: String?
         internal set
      public final var ph_en: String?
         internal set
      public final var ph_en_mp3: String?
         internal set
      public final var word_name: String?
         internal set

   }

   inner class BaseLookUpBean {
      LookUpModel this$0;

      public final var sen_chinese: String?
         internal set
      public final var sen_english: String?
         internal set

   }
}
