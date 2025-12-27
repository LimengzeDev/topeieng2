package com.tpln.dub.utils

import android.annotation.SuppressLint
import android.media.MediaExtractor

public final var GLocalDataDirPath: String
   internal set
public final var GLocalDataMix: String
   internal set
public final var GLocalDubSegZipDownLoadPath: String
   internal set
public final var GLocalReadDataDownLoadPath: String
   internal set
public final var GLocalReadDataPath: String
   internal set
public final var GLocalReadStoryMp3DataPath: String
   internal set
public final var GLocalSpokenReadDataDownLoadPath: String
   internal set
public final var GlocalDubSegPath: String
   internal set
public final var GlocalSpokenIpeiyin: String
   internal set

@JvmSynthetic
fun a(var0: java.lang.String, var1: java.lang.String, var2: java.lang.String, var3: OnFileZipListener) {
}

public fun decryptDubZIP(zipPath: String, targetPath: String, keyLength: Int, resId: String, resVersion: String, preload: Boolean): String? {
   return null;
}

public fun decryptZIP(keyLength: Int, bookId: String, bookVersion: String): String? {
   return null;
}

private fun getAudioTrack(extractor: MediaExtractor): Int {
   return 0;
}

public fun getDubUserPath(bookDownLoadPath: String, bookId: String?, bookVersion: String?, num: Int): String {
   return null;
}

public fun getDubZipPath(zipPath: String, bookId: String?, bookVersion: String?): String {
   return null;
}

public fun getVideoDuration(str_VideoPartath: String?): Float {
   return 0.0F;
}

public fun isBookExists(bookDownLoadPath: String, bookId: String?, bookVersion: String?): String? {
   return null;
}

public fun isDubZipExists(bookDownLoadPath: String, bookId: String, bookVersion: String): String? {
   return null;
}

public fun isSpokenBookExists(bookDownLoadPath: String, bookId: String?, bookVersion: String?): String? {
   return null;
}

public fun unZipBook(key: String, bookId: String, bookVersion: String, onFileZipListener: OnFileZipListener) {
}

fun `unZipBook$lambda-1`(var0: java.lang.String, var1: java.lang.String, var2: java.lang.String, var3: OnFileZipListener) {
}

public fun unZipDub(zipPath: String, dirPath: String, pwd: String, resId: String, resVersion: String, preload: Boolean) {
}

@SuppressLint(["SimpleDateFormat"])
public fun videoTime(millisecond: Long?): String? {
   return null;
}

