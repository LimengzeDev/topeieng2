package com.tpln.core.router

class User {
   @JvmStatic
   public User.Companion Companion = new User.Companion(null);
   @JvmStatic
   public java.lang.String day_think_activity = "/tpuser/day_think/list";
   @JvmStatic
   public java.lang.String setting_update_encrypted_activity = "/tpuser/updateEncrypted";
   @JvmStatic
   public java.lang.String setting_update_password_activity = "/tpuser/updatePassword";
   @JvmStatic
   public java.lang.String user_activity = "/tpuser/main";
   @JvmStatic
   public java.lang.String user_browing_history_activity = "/tpuser/browingHistory";
   @JvmStatic
   public java.lang.String user_exit_report = "/tpuser/user_exit_report";
   @JvmStatic
   public java.lang.String user_my_gold = "/tpuser/UserAssetsActivity";
   @JvmStatic
   public java.lang.String user_my_ticket = "/tpuser/UserTicketActivity";
   @JvmStatic
   public java.lang.String user_reload_report = "/tpuser/user_reload_report";
   @JvmStatic
   public java.lang.String user_root = "/tpuser/";
   @JvmStatic
   public java.lang.String user_skill = "/tpuser/user_skill";


   companion object Companion private constructor() {
      public const val day_think_activity: String
      public const val setting_update_encrypted_activity: String
      public const val setting_update_password_activity: String
      public const val user_activity: String
      public const val user_browing_history_activity: String
      public const val user_exit_report: String
      public const val user_my_gold: String
      public const val user_my_ticket: String
      public const val user_reload_report: String
      public const val user_root: String
      public const val user_skill: String

   }
}
