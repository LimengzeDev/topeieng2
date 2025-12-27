package com.tpln.deepread.utilsremote

import java.io.BufferedReader
import java.io.File

class AnalyzeBook {
   @JvmStatic
   public AnalyzeBook.Companion Companion = new AnalyzeBook.Companion(null);
   @JvmStatic
   public java.lang.String IMG_TAG = "%img%#";
   @JvmStatic
   public java.lang.String PART_TAG = "#######";
   @JvmStatic
   public java.lang.String SUBTITLE_TAG = "##%subtitle%";
   @JvmStatic
   public java.lang.String TITLE_TAG = "#%title%#";
   @JvmStatic
   public java.lang.String fileTitle = "/home/iread/iread/";

   public final var mStrTitle: String?
      internal set
   public final var mi_SenCount: Int
      internal set
   public final var mi_WordCount: Int
      internal set
   private final val wordMap: MutableMap<String, Int?>


   private fun analyze(bufferedReader: BufferedReader): Int {
      return 0;
   }

   private fun analyze(bookPath: String): Int {
      return 0;
   }

   private fun getMp3Num(bookPath: String): Int {
      return 0;
   }

   @JvmStatic
   fun `getMp3Num$lambda-7`(var0: File, var1: java.lang.String): Boolean {
      return false;
   }

   private fun getWordNum(strSen: String): Int {
      return 0;
   }

   private fun runSen(strLine: String) {
   }

   companion object Companion private constructor() {
      public const val IMG_TAG: String
      public const val PART_TAG: String
      public const val SUBTITLE_TAG: String
      public const val TITLE_TAG: String
      public const val fileTitle: String


      public fun ayBook(bookPath: String): Boolean {
         return false;
      }
   }
}
