package com.tpln.dailystory.model

import java.io.Serializable

data class StoryInfo(educationOpinionId: String,
      title: String,
      educationDate: String,
      summary: String,
      downloadPath: String,
      favoriteNum: Int,
      thumbUpNum: Int,
      audioHour: Int,
      audioMinute: Int,
      audioSecond: Int,
      coverPicturePath: String,
      educationFavoriteId: String,
      read: Boolean
   ) :
   Serializable {
   public final var audioHour: Int
      internal set
   public final var audioMinute: Int
      internal set
   public final var audioSecond: Int
      internal set
   public final var coverPicturePath: String
      internal set
   public final var downloadPath: String
      internal set
   public final var educationDate: String
      internal set
   public final var educationFavoriteId: String
      internal set
   public final var educationOpinionId: String
      internal set
   public final var favoriteNum: Int
      internal set
   public final var read: Boolean
      internal set
   public final var summary: String
      internal set
   public final var thumbUpNum: Int
      internal set
   public final var title: String
      internal set


   public operator fun component1(): String {
      return null;
   }

   public operator fun component10(): Int {
      return 0;
   }

   public operator fun component11(): String {
      return null;
   }

   public operator fun component12(): String {
      return null;
   }

   public operator fun component13(): Boolean {
      return false;
   }

   public operator fun component2(): String {
      return null;
   }

   public operator fun component3(): String {
      return null;
   }

   public operator fun component4(): String {
      return null;
   }

   public operator fun component5(): String {
      return null;
   }

   public operator fun component6(): Int {
      return 0;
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
      educationOpinionId: String,
      title: String,
      educationDate: String,
      summary: String,
      downloadPath: String,
      favoriteNum: Int,
      thumbUpNum: Int,
      audioHour: Int,
      audioMinute: Int,
      audioSecond: Int,
      coverPicturePath: String,
      educationFavoriteId: String,
      read: Boolean
   ): StoryInfo {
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
