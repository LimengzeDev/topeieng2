package com.tpln.dub.utils

import com.tpln.core.utils.libffmpeg.OnTaskStatusListener
import com.tpln.dub.seg.mode.EpisodeSegmentModel
import com.tpln.dub.seg.mode.FReadParams
import com.tpln.dub.seg.mode.SegDubResModel

public fun getAVPreloadEpisodePath(fReadParams: FReadParams, segDubResModel: SegDubResModel?): String? {
   return null;
}

public fun getAVPreloadRootPath(): String {
   return null;
}

public fun getAudioVisualCacheRoot(): String {
   return null;
}

public fun getCompatVideoPath(fReadParams: FReadParams?, segDubResModel: SegDubResModel?, dubRootPath: String?): String {
   return null;
}

public fun getCompatZipPath(fReadParams: FReadParams?, segDubResModel: SegDubResModel?, bookDownLoadPath: String, bookId: String, bookVersion: String): String {
   return null;
}

public fun isUsePreload(fReadParams: FReadParams?, segDubResModel: SegDubResModel?): Boolean {
   return false;
}

public fun muxAVDataCompat(
   path: String,
   listener: OnTaskStatusListener,
   finalPcmName: String,
   fReadParams: FReadParams?,
   segDubResModel: SegDubResModel?,
   episodeSegmentModel: EpisodeSegmentModel?,
   dubRootPath: String?
) {
}

@JvmSynthetic
fun `muxAVDataCompat$default`(
   var0: java.lang.String,
   var1: OnTaskStatusListener,
   var2: java.lang.String,
   var3: FReadParams,
   var4: SegDubResModel,
   var5: EpisodeSegmentModel,
   var6: java.lang.String,
   var7: Int,
   var8: Any
) {
}

public fun preloadVideoPath(fReadParams: FReadParams?, segDubResModel: SegDubResModel?): String? {
   return null;
}

public fun preloadZipPath(fReadParams: FReadParams?, segDubResModel: SegDubResModel?): String? {
   return null;
}

public fun ptsToFormatTime(pts: Long): String {
   return null;
}

public fun resourceTypeFolder(resourceType: Int): String {
   return null;
}

public fun usePreloadAndResAvailable(audioVisualEpisodeId: String): Boolean {
   return false;
}

