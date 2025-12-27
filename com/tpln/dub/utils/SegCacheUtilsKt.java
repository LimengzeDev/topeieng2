package com.tpln.dub.utils

import com.tpln.dub.seg.mode.DubSegStatisticsBean
import java.io.File

public fun clearSegCache(segUserPath: String?, localFullPath: String?) {
}

@JvmSynthetic
fun `clearSegCache$default`(var0: java.lang.String, var1: java.lang.String, var2: Int, var3: Any) {
}

public fun clearSegUserCache(voiceFilePath: String?) {
}

private fun deleteUserFilesCacheDirectory(cacheFile: File) {
}

public fun getSegRecord(voiceFilePath: String, segId: String): MutableList<DubSegStatisticsBean>? {
   return null;
}

public fun isDubCacheFile(file: File): Boolean {
   return false;
}

public fun saveSegRecord(recordList: MutableList<DubSegStatisticsBean>, voiceFilePath: String) {
}

