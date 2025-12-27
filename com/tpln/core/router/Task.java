package com.tpln.core.router

class Task {
   @JvmStatic
   public Task.Companion Companion = new Task.Companion(null);
   @JvmStatic
   public java.lang.String task_activity = "/tptask/main";
   @JvmStatic
   public java.lang.String taskcalendar_activity = "/tptask/taskcalendar_activity";


   companion object Companion private constructor() {
      public const val task_activity: String
      public const val taskcalendar_activity: String

   }
}
