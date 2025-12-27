package com.tpln.dub.ext

import com.tpln.core.storage.TPSKV
import com.tpln.dub.seg.preload.ConvertPartInfo

private const val ETP_GAME_JSON: String = "etp_game_json"
private const val open_book_type: String = "open_book_type"
private const val open_peiyin_type: String = "open_peiyin_type"

public fun TPSKV.getBookH5Url(): String? {
   return null;
}

public fun TPSKV.getChineseAudioVisualHomeOrientation(): Int {
   return 0;
}

public fun TPSKV.getCurrPartInfo(): ConvertPartInfo? {
   return null;
}

public fun TPSKV.getEnglishAudioVisualHomeOrientation(): Int {
   return 0;
}

public fun getEtpGameJson(studentId: String?): String {
   return null;
}

public fun TPSKV.getFirstReportPlay(): Boolean? {
   return null;
}

public fun getJumpBookType(): String {
   return null;
}

public fun getJumpPeiyinType(): String {
   return null;
}

public fun TPSKV.setBookH5Url(urlData: String) {
}

public fun TPSKV.setChineseAudioVisualHomeOrientation(screenOrientation: Int) {
}

public fun TPSKV.setCurrPartInfo(convertPartInfoStr: String?) {
}

public fun TPSKV.setEnglishAudioVisualHomeOrientation(screenOrientation: Int) {
}

public fun TPSKV.setFirstReportPlay(firstReportPlay: Boolean) {
}

