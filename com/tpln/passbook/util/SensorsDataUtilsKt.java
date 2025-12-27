package com.tpln.passbook.util

public const val LDBUS_KEY_BUSINESS_TRACKING: String = "ldbus_key_business_tracking"
public const val avTrackName: String = "av"
public const val businessName: String = "businessName"
public const val trackCode: String = "trackCode"
public const val trackIsUnmergeResponse: String = "isUnmergeResponse"
public const val trackPrivateMap: String = "privateMap"
public const val trackPrivateReqBody: String = "privateReqBody"

public fun getBusinessTrackingData(
   trackCodeParam: String,
   privateReqBodyParam: Map<String, Any?>,
   privateMapParam: Map<String, Any?>,
   isUnmergeResponse: Boolean?
): String {
   return null;
}

@JvmSynthetic
fun `getBusinessTrackingData$default`(var0: java.lang.String, var1: java.util.Map, var2: java.util.Map, var3: java.lang.Boolean, var4: Int, var5: Any): java.lang.String {
   return null;
}

