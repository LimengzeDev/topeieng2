package com.tpln.dub.utils

import com.tpln.core.router.provider.SmartGoHomeService
import com.tpln.dub.seg.mode.FReadParams

public const val LDBUS_KEY_BUSINESS_TRACKING: String = "ldbus_key_business_tracking"
public final val audioSource: String
public const val avTrackName: String = "av"
public const val businessName: String = "businessName"
public final val smartService: SmartGoHomeService
public const val trackCode: String = "trackCode"
public const val trackIsUnmergeResponse: String = "isUnmergeResponse"
public const val trackPrivateMap: String = "privateMap"
public const val trackPrivateReqBody: String = "privateReqBody"

public fun bindTrackDubMainPV(fReadParams: FReadParams?, bookPath: String) {
}

public fun bindTrackDubbingExit(
   fReadParams: FReadParams?,
   sentenceDoneNum: String,
   sentenceRestNum: String,
   durationTime: Long,
   studySeconds: String,
   padType: Int
) {
}

public fun bindTrackExt(key: String, data: String) {
}

public fun bindTrackMedSkipNew(trackCodeParam: String) {
}

public fun bindTrackN(type: String, map: Map<String, Any?>, fReadParams: FReadParams?) {
}

public fun bindTrackPlay(autoPlay: Boolean) {
}

public fun bindTrackRetryDub() {
}

public fun bindTrackShowRecordingDialog(fReadParams: FReadParams?) {
}

private fun getBusinessTrackingData(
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

