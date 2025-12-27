package com.tpln.verification.network

import com.squareup.moshi.FromJson
import com.squareup.moshi.ToJson
import java.math.BigDecimal

class BigDecimalAdapter {
   @FromJson
   public fun fromJson(bigDecimal: String): BigDecimal {
      return null;
   }

   @ToJson
   public fun toJson(bigDecimal: BigDecimal): String {
      return null;
   }
}
