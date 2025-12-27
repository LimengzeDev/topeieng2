package com.tpln.dub.seg.mode

import java.io.Serializable

data class FReadParams(segId: String?,
      source: String?,
      seasonId: String?,
      readType: Int?,
      videoClipFailed: Boolean?,
      roleName: String?,
      firstScore: Int?,
      secondScore: Int?,
      threeScore: Int?,
      lastFinishPart: Int,
      dubbingClipIndex: Int?
   ) :
   Serializable {
   public final var audioVisualEpisodeId: Long?
      internal set
   public final var buriedPointReadingLevel: Int?
      internal set
   public final var challengeType: Int?
      internal set
   public final var dubbingClipIndex: Int?
      internal set
   public final val firstScore: Int?
   public final var followScore: Int?
      internal set
   public final var fromRecommend: Boolean
      internal set
   public final var hardnessLevel: Int?
      internal set
   public final var hearingEndTime: String?
      internal set
   public final var hearingStartTime: String?
      internal set
   public final var hearingTotalTime: Int
      internal set
   public final var isAutoSkipReading: Int?
      internal set
   public final var isDeductionAllowed: Boolean
      internal set
   public final var isDubbing: Int?
      internal set
   public final var isExplore: Int?
      internal set
   public final var isFollow: Int?
      internal set
   public final var isFollowAdvancedRetellRead: Int?
      internal set
   public final var isFollowPromptTone: Int?
      internal set
   public final var isFollowRetellRead: Int?
      internal set
   public final var isShowListeningButton: Int?
      internal set
   public final var isShowVideoButton: Int?
      internal set
   public final var lastFinishPart: Int
      internal set
   public final var nextRoleEnable: Boolean
      internal set
   public final var opponentId: Long?
      internal set
   public final val readType: Int?
   public final var resourceType: Int?
      internal set
   public final val roleName: String?
   public final val seasonId: String?
   public final var seasonName: String?
      internal set
   public final val secondScore: Int?
   public final var segId: String?
      internal set
   public final var segmentNum: Int?
      internal set
   public final var seriesName: String?
      internal set
   public final var showJumpReading: Int?
      internal set
   public final var singleSkip: Int?
      internal set
   public final var skipAll: Int?
      internal set
   public final val source: String?
   public final var sourceType: Int?
      internal set
   public final val threeScore: Int?
   public final var totalTime: Long?
      internal set
   public final var uuid: String?
      internal set
   public final val videoClipFailed: Boolean?
   public final var viewEndTime: String?
      internal set
   public final var viewStartTime: String?
      internal set
   public final var viewTotalTime: Int
      internal set


   public operator fun component1(): String? {
      return null;
   }

   public operator fun component10(): Int {
      return 0;
   }

   public operator fun component11(): Int? {
      return null;
   }

   public operator fun component2(): String? {
      return null;
   }

   public operator fun component3(): String? {
      return null;
   }

   public operator fun component4(): Int? {
      return null;
   }

   public operator fun component5(): Boolean? {
      return null;
   }

   public operator fun component6(): String? {
      return null;
   }

   public operator fun component7(): Int? {
      return null;
   }

   public operator fun component8(): Int? {
      return null;
   }

   public operator fun component9(): Int? {
      return null;
   }

   public fun copy(
      segId: String?,
      source: String?,
      seasonId: String?,
      readType: Int?,
      videoClipFailed: Boolean?,
      roleName: String?,
      firstScore: Int?,
      secondScore: Int?,
      threeScore: Int?,
      lastFinishPart: Int,
      dubbingClipIndex: Int?
   ): FReadParams {
      return null;
   }

   public override operator fun equals(other: Any?): Boolean {
      return false;
   }

   public override fun hashCode(): Int {
      return 0;
   }

   public fun isPreDub(): Boolean {
      return false;
   }

   public override fun toString(): String {
      return null;
   }
}
