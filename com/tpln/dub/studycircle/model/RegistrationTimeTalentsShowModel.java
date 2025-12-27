package com.tpln.dub.studycircle.model

import java.io.Serializable

class RegistrationTimeTalentsShowModel : Serializable {
   public final val registrationStatus: Int?
   private final val studentId: String?
   public final val timeSection: Int?


   public fun getRegistrationStatus(): Int {
      return 0;
   }

   public fun getTimeSection(): Int {
      return 0;
   }

   public fun isCanSign(): Boolean {
      return false;
   }
}
