package com.tpln.dub.seg.util

import com.tpln.dub.seg.mode.DubSegStatisticsBean
import com.tpln.dub.seg.mode.EpisodeSegmentModel
import com.tpln.dub.seg.mode.FReadParams
import com.tpln.dub.seg.mode.RoleSegSentenceList
import com.tpln.dub.seg.mode.SegItemViewBean
import com.tpln.dub.seg.mode.SegSentenceBean
import com.tpln.dub.seg.mode.TargetSegSentenceList
import java.util.ArrayList

public const val READING_TYPE_FULL: Int = 5
public const val READING_TYPE_PHRASE: Int = 2
public const val READING_TYPE_ROLE: Int = 4
public const val READING_TYPE_SENTENCE: Int = 3
public const val READING_TYPE_WORDS: Int = 1
public final val targeTimeList: MutableList<String> = new ArrayList()

public fun getAllTargetSrtList(segResPath: String?): MutableList<SegSentenceBean>? {
   return null;
}

public fun getItemListData(readType: Int?, roleName: String?, segResPath: String?, episodeSegmentModel: EpisodeSegmentModel?): MutableList<SegItemViewBean> {
   return null;
}

@JvmSynthetic
fun `getItemListData$default`(var0: Int, var1: java.lang.String, var2: java.lang.String, var3: EpisodeSegmentModel, var4: Int, var5: Any): java.util.List {
   return null;
}

private fun getRoleSentenceList(jsonPath: String?): MutableList<RoleSegSentenceList>? {
   return null;
}

private fun <T> getSentenceList(jsonPath: String?, type: Class<T>): T? {
   return null;
}

public fun getStaListData(srtAllList: MutableList<SegItemViewBean>, fReadParams: FReadParams?): MutableList<DubSegStatisticsBean> {
   return null;
}

public fun getTargetSentenceCount(readType: Int?, roleName: String?, segResPath: String?): Int {
   return 0;
}

private fun getTargetSrtList(readType: Int?, roleName: String?, segResPath: String?): MutableList<SegSentenceBean>? {
   return null;
}

private fun getWordsPhraseSentenceList(jsonPath: String?): TargetSegSentenceList? {
   return null;
}

public fun isWordPhraseMode(readType: Int?): Boolean {
   return false;
}

