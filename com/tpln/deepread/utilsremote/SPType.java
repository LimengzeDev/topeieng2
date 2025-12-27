package com.tpln.deepread.utilsremote

enum class SPType {
   @JvmStatic
   EM_CAMPAIGNMSG("EM_CAMPAIGNMSG", 0),
   @JvmStatic
   EM_CURRENTSTORY("EM_CURRENTSTORY", 0),
   @JvmStatic
   EM_DIARY_TEMP("EM_DIARY_TEMP", 0),
   @JvmStatic
   EM_DURATION("EM_STUDY_DURATION", 0),
   @JvmStatic
   EM_FIRSTLISTENER("EM_FIRSTLISTENER", 0),
   @JvmStatic
   EM_FIRSTSPOKENLISTENER("EM_FIRSTSPOKENLISTENER", 0),
   @JvmStatic
   EM_GONGLI("EM_GONGLI", 0),
   @JvmStatic
   EM_H5VERSION("EM_H5VERSION", 0),
   @JvmStatic
   EM_ISDUB("EM_ISDUB", 0),
   @JvmStatic
   EM_LASTBOOKID("EM_LASTBOOKID", 0),
   @JvmStatic
   EM_LOGIN("EM_LOGIN", 2),
   @JvmStatic
   EM_LOGIN_INFO("EM_LOGIN_INFO", 0),
   @JvmStatic
   EM_MAILMSG("EM_MAILMSG", 0),
   @JvmStatic
   EM_MYDIARY_TEMP("EM_MYDIARY_TEMP", 0),
   @JvmStatic
   EM_NOTIFY("EM_NOTIFY", 0),
   @JvmStatic
   EM_PARENTINFO("EM_PARENTINFO", 0),
   @JvmStatic
   EM_PUBLIC_VALUES("EM_PUBLIC_VALUES", 0),
   @JvmStatic
   EM_RANKMSG("EM_RANKMSG", 0),
   @JvmStatic
   EM_READCAMPAIGN("EM_READCAMPAIGN", 0),
   @JvmStatic
   EM_READPASS("EM_READPASS", 0),
   @JvmStatic
   EM_READSPOKENPASS("EM_READSPOKENPASS", 0),
   @JvmStatic
   EM_REPAIR("EM_REPAIR", 0),
   @JvmStatic
   EM_SPUTIL("SpUtil", 0),
   @JvmStatic
   EM_STEALGOLD("EM_STEALGOLD", 0),
   @JvmStatic
   EM_TEACMSG("EM_TEACMSG", 0),
   @JvmStatic
   EM_USERID("EM_UserID", 0),
   @JvmStatic
   EM_VIDEOCATEGORY("EM_VIDEOCATEGORY", 0),
   @JvmStatic
   EM_WORDCHECK("EM_WORDCHECK", 0),
   @JvmStatic
   READING_MODEL("READING_MODEL", 0);

   @JvmStatic
   private SPType[] $VALUES = $values();

   public final var key: String
      internal set
   public final var mode: Int
      internal set

   init {
      this.key = var3;
      this.mode = var4;
   }
}
