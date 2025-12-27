package com.tpln.dailystory.model

import java.io.Serializable

data class StoryInfoModel(educationOpinionId: String?,
      title: String?,
      educationDate: String?,
      summary: String?,
      educationContent: String?,
      downloadPath: String?,
      favoriteNum: Int,
      thumbUpNum: Int,
      audioHour: Int,
      audioMinute: Int,
      audioSecond: Int,
      coverPicturePath: String?,
      sharePicturePath: String?,
      sharePath: String?,
      isThumbUp: Int,
      isThumbDown: Int,
      isFavorite: Int,
      nextId: String?,
      prevId: String?
   ) :
   Serializable {
   public final val audioHour: Int
   public final val audioMinute: Int
   public final val audioSecond: Int
   public final val coverPicturePath: String?
   public final val downloadPath: String?
   public final val educationContent: String?
   public final val educationDate: String?
   public final val educationOpinionId: String?
   public final val favoriteNum: Int
   public final val isFavorite: Int
   public final val isThumbDown: Int
   public final val isThumbUp: Int
   public final val nextId: String?
   public final val prevId: String?
   public final val sharePath: String?
   public final val sharePicturePath: String?
   public final val summary: String?
   public final val thumbUpNum: Int
   public final val title: String?

   fun StoryInfoModel() {
   }


   public operator fun component1(): String? {
      return null;
   }

   public operator fun component10(): Int {
      return 0;
   }

   public operator fun component11(): Int {
      return 0;
   }

   public operator fun component12(): String? {
      return null;
   }

   public operator fun component13(): String? {
      return null;
   }

   public operator fun component14(): String? {
      return null;
   }

   public operator fun component15(): Int {
      return 0;
   }

   public operator fun component16(): Int {
      return 0;
   }

   public operator fun component17(): Int {
      return 0;
   }

   public operator fun component18(): String? {
      return null;
   }

   public operator fun component19(): String? {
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

   public operator fun component7(): Int {
      return 0;
   }

   public operator fun component8(): Int {
      return 0;
   }

   public operator fun component9(): Int {
      return 0;
   }

   public fun copy(
      educationOpinionId: String?,
      title: String?,
      educationDate: String?,
      summary: String?,
      educationContent: String?,
      downloadPath: String?,
      favoriteNum: Int,
      thumbUpNum: Int,
      audioHour: Int,
      audioMinute: Int,
      audioSecond: Int,
      coverPicturePath: String?,
      sharePicturePath: String?,
      sharePath: String?,
      isThumbUp: Int,
      isThumbDown: Int,
      isFavorite: Int,
      nextId: String?,
      prevId: String?
   ): StoryInfoModel {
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
