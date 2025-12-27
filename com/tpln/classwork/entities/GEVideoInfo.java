package com.tpln.classwork.entities

import java.io.Serializable

data class GEVideoInfo(viewType: Int,
      createTime: String?,
      duration: Long,
      enName: String?,
      coverUrl: String?,
      updateTime: String?,
      sequence: Long,
      cnName: String?,
      serialName: String?,
      serialNum: Long,
      isValid: Long,
      videoSerialId: Long,
      filmId: Long,
      isLock: Long,
      seq: Long
   ) :
   Serializable {
   public final var cnName: String?
      internal set
   public final var coverUrl: String?
      internal set
   public final var createTime: String?
      internal set
   public final var duration: Long
      internal set
   public final var enName: String?
      internal set
   public final var filmId: Long
      internal set
   public final var isLock: Long
      internal set
   public final var isValid: Long
      internal set
   public final var seq: Long
      internal set
   public final var sequence: Long
      internal set
   public final var serialName: String?
      internal set
   public final var serialNum: Long
      internal set
   public final var updateTime: String?
      internal set
   public final var videoSerialId: Long
      internal set
   public final var viewType: Int
      internal set

   fun GEVideoInfo() {
   }


   public operator fun component1(): Int {
      return 0;
   }

   public operator fun component10(): Long {
      return 0L;
   }

   public operator fun component11(): Long {
      return 0L;
   }

   public operator fun component12(): Long {
      return 0L;
   }

   public operator fun component13(): Long {
      return 0L;
   }

   public operator fun component14(): Long {
      return 0L;
   }

   public operator fun component15(): Long {
      return 0L;
   }

   public operator fun component2(): String? {
      return null;
   }

   public operator fun component3(): Long {
      return 0L;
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

   public operator fun component7(): Long {
      return 0L;
   }

   public operator fun component8(): String? {
      return null;
   }

   public operator fun component9(): String? {
      return null;
   }

   public fun copy(
      viewType: Int,
      createTime: String?,
      duration: Long,
      enName: String?,
      coverUrl: String?,
      updateTime: String?,
      sequence: Long,
      cnName: String?,
      serialName: String?,
      serialNum: Long,
      isValid: Long,
      videoSerialId: Long,
      filmId: Long,
      isLock: Long,
      seq: Long
   ): GEVideoInfo {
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
