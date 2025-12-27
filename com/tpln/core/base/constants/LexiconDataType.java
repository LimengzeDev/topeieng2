package com.tpln.core.base.constants

enum class LexiconDataType {
   @JvmStatic
   APPEAR_AMERICA_READ("appear_america_read"),
   @JvmStatic
   APPEAR_AUDIO_VISUAL("appear_audio_visual"),
   @JvmStatic
   APPEAR_BOOK("appear_book"),
   @JvmStatic
   APPEAR_CHINA_READ("appear_china_read"),
   @JvmStatic
   APPEAR_ETP2("appear_etp2"),
   @JvmStatic
   APPEAR_LISTEN_AND_WRITE("appear_listen_and_write"),
   @JvmStatic
   APPEAR_LISTEN_MODEL("appear_listen_model"),
   @JvmStatic
   APPEAR_SPRINT_LISTEN("appear_sprint_listen"),
   @JvmStatic
   APPEAR_SYNC_TEXTBOOK("appear_sync_textbook"),
   @JvmStatic
   APPEAR_SYNTOPICAL_READ("appear_syntopical_read"),
   @JvmStatic
   APPEAR_VIDEO("appear_video"),
   @JvmStatic
   CHECK_AUDIO_VISUAL2("check_audio_visual2"),
   @JvmStatic
   CHECK_ETP2("check_etp2"),
   @JvmStatic
   CHECK_FLASH_CARD("check_flash_card"),
   @JvmStatic
   CHECK_FLASH_CARD_IMP("check_flash_card_imp"),
   @JvmStatic
   CHECK_INIT_EVALUATION("check_init_evaluation"),
   @JvmStatic
   CHECK_SPRINT_TEST_WORD("check_sprint_test_word"),
   @JvmStatic
   CHECK_TEST_WORD("check_test_word");

   @JvmStatic
   private LexiconDataType[] $VALUES = $values();

   private final val serverName: String

   init {
      this.serverName = var3;
   }

   public fun getServerName(): String {
      return this.serverName;
   }
}
