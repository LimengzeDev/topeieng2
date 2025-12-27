package com.tpln.module.personal

object EtpARouterPath private constructor() {
   @JvmStatic
   public EtpARouterPath INSTANCE = new EtpARouterPath();

   public const val FAVORITE_ETP_FIVE_DETAIL_LIST_PATH: String = "/mainmoudlehome/favorite_etp_five_word_list"
   public const val FAVORITE_WORD_DETAIL_LIST_PATH: String = "/mainmoudlehome/favorite_word_detail_list"
   public const val PERSONAL_WISDOM_DETAIL_LIST_PATH: String = "/mainmoudlehome/personalWisdomdetail_list"
   public const val PERSONAL_WISDOM_DETAIL_PATH: String = "/mainmoudlehome/personalWisdomdetail"

}
