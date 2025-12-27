package com.tpln.dub.seg.preload

import java.io.Serializable

data class ResourceInfo(audioVisualEpisodeId: Long?,
      nodeName: String?,
      isCurrPart: Boolean,
      fileName: String?,
      childFileName: String?,
      resourceId: String,
      resourceUrl: String?,
      password: String?,
      mustContain: String?,
      type: String?,
      version: Int?,
      level: Int,
      localFullPath: String?,
      localTempFullPath: String?,
      localZipPath: String,
      localTempZipPath: String,
      isAvailable: Int,
      needCallback: Int,
      isSilent: Boolean,
      savePath: String
   ) :
   Serializable {
   public final var audioVisualEpisodeId: Long?
      internal set
   public final var childFileName: String?
      internal set
   public final var fileName: String?
      internal set
   public final var isAvailable: Int
      internal set
   public final var isCurrPart: Boolean
      internal set
   public final var isSilent: Boolean
      internal set
   public final var level: Int
      internal set
   public final var localFullPath: String?
      internal set
   public final var localTempFullPath: String?
      internal set
   public final var localTempZipPath: String
      internal set
   public final var localZipPath: String
      internal set
   public final var mustContain: String?
      internal set
   public final var needCallback: Int
      internal set
   public final var nodeName: String?
      internal set
   public final var password: String?
      internal set
   public final var resourceId: String
      internal set
   public final var resourceUrl: String?
      internal set
   public final var savePath: String
      internal set
   public final var type: String?
      internal set
   public final var version: Int?
      internal set


   public operator fun component1(): Long? {
      return null;
   }

   public operator fun component10(): String? {
      return null;
   }

   public operator fun component11(): Int? {
      return null;
   }

   public operator fun component12(): Int {
      return 0;
   }

   public operator fun component13(): String? {
      return null;
   }

   public operator fun component14(): String? {
      return null;
   }

   public operator fun component15(): String {
      return null;
   }

   public operator fun component16(): String {
      return null;
   }

   public operator fun component17(): Int {
      return 0;
   }

   public operator fun component18(): Int {
      return 0;
   }

   public operator fun component19(): Boolean {
      return false;
   }

   public operator fun component2(): String? {
      return null;
   }

   public operator fun component20(): String {
      return null;
   }

   public operator fun component3(): Boolean {
      return false;
   }

   public operator fun component4(): String? {
      return null;
   }

   public operator fun component5(): String? {
      return null;
   }

   public operator fun component6(): String {
      return null;
   }

   public operator fun component7(): String? {
      return null;
   }

   public operator fun component8(): String? {
      return null;
   }

   public operator fun component9(): String? {
      return null;
   }

   public fun copy(
      audioVisualEpisodeId: Long?,
      nodeName: String?,
      isCurrPart: Boolean,
      fileName: String?,
      childFileName: String?,
      resourceId: String,
      resourceUrl: String?,
      password: String?,
      mustContain: String?,
      type: String?,
      version: Int?,
      level: Int,
      localFullPath: String?,
      localTempFullPath: String?,
      localZipPath: String,
      localTempZipPath: String,
      isAvailable: Int,
      needCallback: Int,
      isSilent: Boolean,
      savePath: String
   ): ResourceInfo {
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
