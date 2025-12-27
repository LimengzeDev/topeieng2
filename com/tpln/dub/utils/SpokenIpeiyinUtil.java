package com.tpln.dub.utils;

import android.annotation.TargetApi;
import android.app.Activity;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;

public class SpokenIpeiyinUtil {
   private static String showLog = "";
   private static ArrayList<String> srtData = new ArrayList<>();

   private static String AR2To1(String var0, String var1) {
      return null;
   }

   private static void AudioMP32PCM(String var0, String var1) {
   }

   public static void addShowLog(String var0) {
   }

   private static MediaFormat audioFormatFix(MediaFormat var0) {
      return null;
   }

   public static void clearShowLog() {
   }

   public static void closeFile(InputStream var0) {
   }

   public static void closeFile(OutputStream var0) {
   }

   private static void concatPCM(String var0, String var1, String var2, String var3) {
   }

   private static void cutPCM(String var0, String var1, String var2) {
   }

   private static void cutPCMBG(String var0, String var1, String var2, String var3) {
   }

   public static void deleteFiles(String var0) {
   }

   private static void extractVideo(String var0, String var1) {
   }

   public static void fileCopy(File var0, File var1) {
   }

   private static long getSampleTime(MediaExtractor var0, ByteBuffer var1) {
      return 0L;
   }

   public static String getShowLog() {
      return null;
   }

   private static ArrayList<String> getSrtList(String var0) {
      return null;
   }

   private static long getVideoSampleTime(MediaFormat var0) {
      return 0L;
   }

   private static boolean isFileNoExists(String var0) {
      return false;
   }

   public static boolean mergeFiles(String[] var0, String var1) {
      return false;
   }

   public static void mergeMP3ByGroup(String var0, String var1, int var2) {
   }

   private static void mergeVideoMethod(String var0, String var1) {
   }

   private static String mixAudio(String var0, String var1, String var2) {
      return null;
   }

   public static void mixData(String var0, int var1, SpokenIpeiyinUtil.onTaskStatusListener var2) {
   }

   public static void muxAVData(Activity var0, String var1, SpokenIpeiyinUtil.onTaskStatusListener var2) {
   }

   private static boolean muxAacMp4(String var0, String var1, String var2) {
      return false;
   }

   @TargetApi(18)
   private static void muxVideoAndAudio(String var0, String var1, String var2) {
   }

   private static void pcmToAcc(String var0, String var1) {
   }

   public static void prepareData(Activity var0, String var1, SpokenIpeiyinUtil.onTaskStatusListener var2) {
   }

   private static String volumeUp(String var0, String var1) {
      return null;
   }

   public interface onTaskStatusListener {
      void fail();

      void success(String var1);
   }
}
