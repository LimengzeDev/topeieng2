package com.tpln.dub.seg.mode

import java.io.Serializable

data class SegDubResModel(audioVisualEpisodeId: String?,
      id: String?,
      episodeName: String?,
      dubUrl: String?,
      dubPassword: String?,
      md5: String?,
      segmentIndex: Int?,
      coverUrl: String?,
      nextSegmentId: String?,
      segmentVersion: Int?,
      nextRoles: String?,
      mp4BgUrl: String?,
      readingFolder: String?,
      episodeSegmentModel: EpisodeSegmentModel?,
      preLoadZipPath: String?,
      preloadMd5: String?,
      isPreloadMode: Boolean?
   ) :
   Serializable {
   public final var audioVisualEpisodeId: String?
      internal set
   public final var coverUrl: String?
      internal set
   public final var dubPassword: String?
      internal set
   public final var dubUrl: String?
      internal set
   public final var episodeName: String?
      internal set
   public final var episodeSegmentModel: EpisodeSegmentModel?
      internal set
   public final var id: String?
      internal set
   public final var isPreloadMode: Boolean?
      internal set
   public final var md5: String?
      internal set
   public final var mp4BgUrl: String?
      internal set
   public final var nextRoles: String?
      internal set
   public final var nextSegmentId: String?
      internal set
   public final var preLoadZipPath: String?
      internal set
   public final var preloadMd5: String?
      internal set
   public final var readingFolder: String?
      internal set
   public final var segmentIndex: Int?
      internal set
   public final var segmentVersion: Int?
      internal set


   public operator fun component1(): String? {
      return null;
   }

   public operator fun component10(): Int? {
      return null;
   }

   public operator fun component11(): String? {
      return null;
   }

   public operator fun component12(): String? {
      return null;
   }

   public operator fun component13(): String? {
      return null;
   }

   public operator fun component14(): EpisodeSegmentModel? {
      return null;
   }

   public operator fun component15(): String? {
      return null;
   }

   public operator fun component16(): String? {
      return null;
   }

   public operator fun component17(): Boolean? {
      return null;
   }

   public operator fun component2(): String? {
      return null;
   }

   public operator fun component3(): String? {
      return null;
   }

   public operator fun component4(): String? {
      return null;
   }

   public operator fun component5(): String? {
      return null;
   }

   public operator fun component6(): String? {
      return null;
   }

   public operator fun component7(): Int? {
      return null;
   }

   public operator fun component8(): String? {
      return null;
   }

   public operator fun component9(): String? {
      return null;
   }

   public fun copy(
      audioVisualEpisodeId: String?,
      id: String?,
      episodeName: String?,
      dubUrl: String?,
      dubPassword: String?,
      md5: String?,
      segmentIndex: Int?,
      coverUrl: String?,
      nextSegmentId: String?,
      segmentVersion: Int?,
      nextRoles: String?,
      mp4BgUrl: String?,
      readingFolder: String?,
      episodeSegmentModel: EpisodeSegmentModel?,
      preLoadZipPath: String?,
      preloadMd5: String?,
      isPreloadMode: Boolean?
   ): SegDubResModel {
      return null;
   }

   public override operator fun equals(other: Any?): Boolean {
      return false;
   }

   public override fun hashCode(): Int {
      return 0;
   }

   public override fun toString(): String {
      return null;
   }
}
