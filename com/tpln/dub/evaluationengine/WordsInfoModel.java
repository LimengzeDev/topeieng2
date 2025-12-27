package com.tpln.dub.evaluationengine

import android.os.Parcel
import android.os.Parcelable
import kotlinx.android.parcel.Parcelize

@Parcelize
class WordsInfoModel : Parcelable {
   @JvmStatic
   public android.os.Parcelable.Creator<WordsInfoModel> CREATOR = new WordsInfoModel.Creator();

   public final var accuracy: Int
      internal set
   public final var fluency: Int
      internal set
   public final var integrity: Int
      internal set
   public final var json: String?
      internal set
   public final var pcmName: String?
      internal set
   public final var refText: String?
      internal set
   public final var score: Int
      internal set
   public final var strDesc: String?
      internal set
   public final var strVoicePath: String?
      internal set
   public final var strWord: String?
      internal set
   public final var waveTime: Int
      internal set


   public open fun describeContents(): Int {
      return 0;
   }

   public open fun writeToParcel(parcel: Parcel, flags: Int) {
   }

   // $VF: Class flags could not be determined
   internal class Creator : android.os.Parcelable.Creator<WordsInfoModel> {
      fun createFromParcel(var1: Parcel): WordsInfoModel {
         return null;
      }

      fun newArray(var1: Int): Array<WordsInfoModel> {
         return null;
      }
   }
}
