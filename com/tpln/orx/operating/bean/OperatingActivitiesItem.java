package com.tpln.orx.operating.bean

import android.os.Parcel
import android.os.Parcelable
import kotlinx.android.parcel.Parcelize

@Parcelize
data class OperatingActivitiesItem(url: String?,
      jumpUrl: String?,
      title: String?,
      description: String?,
      activityState: Int,
      activityId: String?,
      startTime: String?,
      endTime: String?,
      createTime: String?,
      identification: Long?,
      activityStateTitle: String,
      activityType: Int
   ) :
   Parcelable {
   @JvmStatic
   public android.os.Parcelable.Creator<OperatingActivitiesItem> CREATOR = new OperatingActivitiesItem.Creator();

   public final var activitiesCreateTimeStr: String?
      public final get() {
         return null;
      }

      internal set
   public final var activitiesStartTimeStr: String?
      public final get() {
         return null;
      }

      internal set
   public final val activityId: String?
   public final val activityState: Int
   public final val activityStateTitle: String
   public final val activityType: Int
   public final val createTime: String?
   public final val description: String?
   public final val endTime: String?
   public final val identification: Long?
   public final val jumpUrl: String?
   public final val startTime: String?
   public final val title: String?
   public final val url: String?


   public operator fun component1(): String? {
      return null;
   }

   public operator fun component10(): Long? {
      return null;
   }

   public operator fun component11(): String {
      return null;
   }

   public operator fun component12(): Int {
      return 0;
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

   public operator fun component5(): Int {
      return 0;
   }

   public operator fun component6(): String? {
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
      url: String?,
      jumpUrl: String?,
      title: String?,
      description: String?,
      activityState: Int,
      activityId: String?,
      startTime: String?,
      endTime: String?,
      createTime: String?,
      identification: Long?,
      activityStateTitle: String,
      activityType: Int
   ): OperatingActivitiesItem {
      return null;
   }

   public open fun describeContents(): Int {
      return 0;
   }

   public override operator fun equals(other: Any?): Boolean {
      return false;
   }

   public override fun hashCode(): Int {
      return 0;
   }

   public fun isExpired(): Boolean {
      return false;
   }

   public override fun toString(): String {
      return null;
   }

   public open fun writeToParcel(parcel: Parcel, flags: Int) {
   }

   // $VF: Class flags could not be determined
   internal class Creator : android.os.Parcelable.Creator<OperatingActivitiesItem> {
      fun createFromParcel(var1: Parcel): OperatingActivitiesItem {
         return null;
      }

      fun newArray(var1: Int): Array<OperatingActivitiesItem> {
         return null;
      }
   }
}
