package com.tpln.dub.seg.mode

import android.os.Parcel
import android.os.Parcelable
import java.io.Serializable
import kotlinx.android.parcel.Parcelize

@Parcelize
data class EpisodeSegmentModel(id: Long?,
      startPts: Long?,
      endPts: Long?,
      audioVisualEpisodeId: Int?,
      segmentName: String?,
      segmentIndex: Int,
      duration: Int,
      goalSentenceNum: Int,
      isEnabled: Boolean
   ) :
   Serializable,
   Parcelable {
   @JvmStatic
   public android.os.Parcelable.Creator<EpisodeSegmentModel> CREATOR = new EpisodeSegmentModel.Creator();

   public final var audioVisualEpisodeId: Int?
      internal set
   public final var duration: Int
      internal set
   public final var endPts: Long?
      internal set
   public final var goalSentenceNum: Int
      internal set
   public final var id: Long?
      internal set
   public final var isEnabled: Boolean
      internal set
   public final var segmentIndex: Int
      internal set
   public final var segmentName: String?
      internal set
   public final var startPts: Long?
      internal set

   fun EpisodeSegmentModel() {
   }


   public operator fun component1(): Long? {
      return null;
   }

   public operator fun component2(): Long? {
      return null;
   }

   public operator fun component3(): Long? {
      return null;
   }

   public operator fun component4(): Int? {
      return null;
   }

   public operator fun component5(): String? {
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

   public operator fun component9(): Boolean {
      return false;
   }

   public fun copy(
      id: Long?,
      startPts: Long?,
      endPts: Long?,
      audioVisualEpisodeId: Int?,
      segmentName: String?,
      segmentIndex: Int,
      duration: Int,
      goalSentenceNum: Int,
      isEnabled: Boolean
   ): EpisodeSegmentModel {
      return null;
   }

   public open fun describeContents(): Int {
      return 0;
   }

   public override operator fun equals(other: Any?): Boolean {
      return false;
   }

   public fun getEndPts(): Long {
      return 0L;
   }

   public fun getSegDuration(): Long {
      return 0L;
   }

   public fun getSegStartTime(): Long {
      return 0L;
   }

   public override fun hashCode(): Int {
      return 0;
   }

   public override fun toString(): String {
      return null;
   }

   public open fun writeToParcel(parcel: Parcel, flags: Int) {
   }

   // $VF: Class flags could not be determined
   internal class Creator : android.os.Parcelable.Creator<EpisodeSegmentModel> {
      fun createFromParcel(var1: Parcel): EpisodeSegmentModel {
         return null;
      }

      fun newArray(var1: Int): Array<EpisodeSegmentModel> {
         return null;
      }
   }
}
