package com.tpln.core.utils.function

import android.text.TextUtils
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.PadType

public fun isCNLiveUser(): Boolean {
   return TextUtils.equals(TPSKV.INSTANCE.getProductType(), IChineseAgeStage.CN_LIVE.getAgeStage());
}

public fun isChildAgeStage(): Boolean {
   var var1: TPSKV = TPSKV.INSTANCE;
   var var0: Boolean;
   if (!TextUtils.equals(TPSKV.INSTANCE.getProductType(), IEnglishAgeStage.CHILD.getAgeStage())
      && !TextUtils.equals(var1.getProductType(), IChineseAgeStage.CHILD.getAgeStage())) {
      var0 = false;
   } else {
      var0 = true;
   }

   return var0;
}

public fun isCnPromotion(): Boolean {
   return TextUtils.equals(TPSKV.INSTANCE.getProductType(), IChineseAgeStage.CN_PROMOTION.getAgeStage());
}

public fun isHKChina(): Boolean {
   return StringsKt.K(TPSKV.INSTANCE.getUserRole(), "CN_zh_CN", false, 2, null);
}

public fun isHKInternational(): Boolean {
   return StringsKt.K(TPSKV.INSTANCE.getUserRole(), "GJ_en_US", false, 2, null);
}

public fun isHideFilm(): Boolean {
   var var0: Boolean;
   if (isChildAgeStage() || AppManagerKt.getDeviceType() === PadType.I5 && isPrimarySchoolAgeStage()) {
      var0 = true;
   } else {
      var0 = false;
   }

   return var0;
}

public fun isHighSchoolAgeStage(): Boolean {
   var var1: TPSKV = TPSKV.INSTANCE;
   var var0: Boolean;
   if (!TextUtils.equals(TPSKV.INSTANCE.getProductType(), IEnglishAgeStage.HIGH_SCHOOL.getAgeStage())
      && !TextUtils.equals(var1.getProductType(), IChineseAgeStage.HIGH_SCHOOL.getAgeStage())) {
      var0 = false;
   } else {
      var0 = true;
   }

   return var0;
}

public fun isMiddleSchoolAgeStage(): Boolean {
   var var1: TPSKV = TPSKV.INSTANCE;
   var var0: Boolean;
   if (!TextUtils.equals(TPSKV.INSTANCE.getProductType(), IEnglishAgeStage.MIDDLE_SCHOOL.getAgeStage())
      && !TextUtils.equals(var1.getProductType(), IChineseAgeStage.MIDDLE_SCHOOL.getAgeStage())) {
      var0 = false;
   } else {
      var0 = true;
   }

   return var0;
}

public fun isPayBookOpen(): Boolean {
   return TextUtils.equals(TPSKV.INSTANCE.getProductType(), IChineseAgeStage.PAY_BOOK.getAgeStage());
}

public fun isPopularAgeStage(): Boolean {
   var var1: TPSKV = TPSKV.INSTANCE;
   var var0: Boolean;
   if (!TextUtils.equals(TPSKV.INSTANCE.getProductType(), IEnglishAgeStage.POPULAR.getAgeStage())
      && !TextUtils.equals(var1.getProductType(), IChineseAgeStage.POPULAR.getAgeStage())
      && !isPayBookOpen()) {
      var0 = false;
   } else {
      var0 = true;
   }

   return var0;
}

public fun isPrimarySchoolAgeStage(): Boolean {
   var var1: TPSKV = TPSKV.INSTANCE;
   var var0: Boolean;
   if (!TextUtils.equals(TPSKV.INSTANCE.getProductType(), IEnglishAgeStage.PRIMARY_SCHOOL.getAgeStage())
      && !TextUtils.equals(var1.getProductType(), IChineseAgeStage.PRIMARY_SCHOOL.getAgeStage())) {
      var0 = false;
   } else {
      var0 = true;
   }

   return var0;
}

public fun isTextwinMiddle(): Boolean {
   return TextUtils.equals(TPSKV.INSTANCE.getProductType(), IChineseAgeStage.TEXTWINS_MIDDLE.getAgeStage());
}

public fun isTextwinPrimary(): Boolean {
   return TextUtils.equals(TPSKV.INSTANCE.getProductType(), IChineseAgeStage.TEXTWINS_PRIMARY.getAgeStage());
}

