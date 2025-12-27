package com.tpln.player.ali.utils;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.RequiresApi;
import java.io.File;

public class FileUtils {
   public static void clearDirectory(File var0) {
   }

   public static boolean deleteDirectory(File var0) {
      return false;
   }

   public static boolean deleteFD(File var0) {
      return false;
   }

   public static boolean deleteFD(String var0) {
      return false;
   }

   public static File getApplicationSdcardPath(Context var0) {
      return null;
   }

   public static File getDbDir(Context var0) {
      return null;
   }

   public static String getDir(Context var0) {
      return null;
   }

   public static long getSdcardAvailableSize() {
      return 0L;
   }

   public static long getSdcardTotalSize() {
      return 0L;
   }

   public static String saveBitmap(Bitmap var0, String var1) {
      return null;
   }

   @RequiresApi(
      api = 29
   )
   public static void saveImgToMediaStore(Context var0, String var1, String var2) {
   }

   @RequiresApi(
      api = 29
   )
   public static void saveVideoToMediaStore(Context var0, String var1) {
   }
}
