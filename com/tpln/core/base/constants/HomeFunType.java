package com.tpln.core.base.constants

enum class HomeFunType {
   @JvmStatic
   AUDIOVISUAL_CHILD_TO_RECOMMEND("study", "study_child_to_recommend"),
   @JvmStatic
   BOOK("study", "study_book"),
   @JvmStatic
   ETI("study", "study_eti"),
   @JvmStatic
   ETP("study", "study_etp"),
   @JvmStatic
   FLASHCARD("study", "study_flashcard"),
   @JvmStatic
   HIGHGRAMMAR("study", "study_highgrammar"),
   @JvmStatic
   INITIATION("study", "study_initiation"),
   @JvmStatic
   ISPRINT("study", "study_isprint"),
   @JvmStatic
   LISTEN("study", "study_listen"),
   @JvmStatic
   MED("study", "study_med"),
   @JvmStatic
   MESSAGE("message", "message_message"),
   @JvmStatic
   PERSON("person", "person_person"),
   @JvmStatic
   RECOMMEND("study", "study_recommend"),
   @JvmStatic
   VIDEO("study", "study_video"),
   @JvmStatic
   WORD("study", "study_word");
   @JvmStatic
   private HomeFunType[] $VALUES = $values();

}
