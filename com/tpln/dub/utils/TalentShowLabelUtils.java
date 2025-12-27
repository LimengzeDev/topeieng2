package com.tpln.dub.utils

import android.widget.TextView

object TalentShowLabelUtils private constructor() {
   @JvmStatic
   public TalentShowLabelUtils INSTANCE = new TalentShowLabelUtils();


   public fun isTalentShowLabel(activityType: Int?): Boolean {
      return false;
   }

   public fun setLabelAtTextViewFront(activityType: Int?, textLabel: TextView, textTitle: TextView, title: String?) {
   }
}
