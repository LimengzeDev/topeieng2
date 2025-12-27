package com.tpln.deepread.manager

import android.util.LongSparseArray
import android.util.SparseArray
import com.google.gson.Gson
import com.tpln.deepread.bean.ChoiceItem
import com.tpln.deepread.bean.DeepReadData
import com.tpln.deepread.bean.MenuListData
import com.tpln.deepread.bean.ProgressListData
import com.tpln.deepread.bean.ReadLet
import com.tpln.deepread.bean.ReadStartTimeModel
import java.util.ArrayList
import kotlin.jvm.internal.Intrinsics

class DrPaperReader {
   @JvmStatic
   public DrPaperReader.Companion Companion = new DrPaperReader.Companion(null);
   @JvmStatic
   private java.lang.String TAG;

   public final val analyzeDatas: SparseArray<DeepReadData>?
      public final get() {
         return null;
      }

   private final var anaylyzDatas: SparseArray<DeepReadData>?
   public final var beforeReadSecond: String
      internal set
   private final val gson: Gson
   public final var letTime: Int
      private set
   private final var listQuiz: MutableList<ChoiceItem>?
   private final var mMenuListData: ArrayList<MenuListData>?
   public final val menuListData: ArrayList<MenuListData>?
      public final get() {
         return null;
      }

   public final val progressDatas: LongSparseArray<ProgressListData>?
      public final get() {
         return null;
      }

   public final var quizTime: Int
      private set
   private final var readAfterDats: SparseArray<DeepReadData>?
   private final var readBeforeDatas: SparseArray<DeepReadData>?
   private final var readLet: ReadLet?
   public final val readQuiz: MutableList<ChoiceItem>?
      public final get() {
         return null;
      }

   private final var readStartList: ArrayList<ReadStartTimeModel>?
   private final var readStartTime: Long
   private final var sparseArray: LongSparseArray<ProgressListData>?
   private final var videoViewCurrentDuration: Long

   @JvmStatic
   fun {
      var var0: java.lang.String = DrPaperReader.class.getSimpleName();
      Intrinsics.f(var0, "DrPaperReader::class.java.simpleName");
      TAG = var0;
   }


   private fun convertAnalyze(): SparseArray<DeepReadData> {
      return null;
   }

   private fun convertMenuListData(): ArrayList<MenuListData> {
      return null;
   }

   private fun convertProcess(): LongSparseArray<ProgressListData> {
      return null;
   }

   private fun convertQuiz(): MutableList<ChoiceItem> {
      return null;
   }

   private fun convertReadAfter(): SparseArray<DeepReadData> {
      return null;
   }

   private fun convertReadBefore(): SparseArray<DeepReadData> {
      return null;
   }

   private fun convertReadLet(): ReadLet? {
      return null;
   }

   private fun readDeepReadData(text: String): SparseArray<DeepReadData> {
      return null;
   }

   private fun readText(fileName: String): String {
      return null;
   }

   public fun clean() {
   }

   public fun getReadAfterDats(): SparseArray<DeepReadData>? {
      return null;
   }

   public fun getReadBeforeDatas(): SparseArray<DeepReadData>? {
      return null;
   }

   public fun getReadLet(): ReadLet? {
      return null;
   }

   public fun getShowMainBottomRead(duration: Long): ReadStartTimeModel? {
      return null;
   }

   public fun initDatas() {
   }

   companion object Companion private constructor() {
      private final val TAG: String
      public final val instance: DrPaperReader
         public final get() {
            return null;
         }


   }

   private object Holder private constructor() {
      @JvmStatic
      public DrPaperReader.Holder INSTANCE = new DrPaperReader.Holder();
      @JvmStatic
      private DrPaperReader INSTANCE$1 = new DrPaperReader();

      public final var INSTANCE: DrPaperReader
         internal set

   }
}
