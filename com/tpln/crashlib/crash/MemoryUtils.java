package com.tpln.crashlib.crash;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

public final class MemoryUtils {
   private static AtomicLong sTotalMem = new AtomicLong(0L);

   public static MemoryUtils.DalvikHeapMem getAppDalvikHeapMem() {
      return null;
   }

   public static MemoryUtils.PssInfo getAppPssInfo(Context var0, int var1) {
      return null;
   }

   public static long getAppTotalDalvikHeapSize(Context var0) {
      return 0L;
   }

   public static int getCurrentPid() {
      return 0;
   }

   public static String getFormatSize(double var0) {
      return null;
   }

   public static void getMemoryInfo(Context var0, MemoryUtils.OnGetMemoryInfoCallback var1) {
   }

   private static void getRamTotalMem(Context var0, MemoryUtils.OnGetRamTotalMemCallback var1) {
   }

   private static long getRamTotalMemByFile() {
      return 0L;
   }

   private static long getRamTotalMemSync(Context var0) {
      return 0L;
   }

   public static void getSystemRam(Context var0, MemoryUtils.OnGetRamMemoryInfoCallback var1) {
   }

   public static class DalvikHeapMem {
      public long allocated;
      public long freeMem;
      public long maxMem;
   }

   public interface OnGetMemoryInfoCallback {
      void onGetMemoryInfo(String var1, int var2, MemoryUtils.RamMemoryInfo var3, MemoryUtils.PssInfo var4, MemoryUtils.DalvikHeapMem var5);
   }

   public interface OnGetRamMemoryInfoCallback {
      void onGetRamMemoryInfo(MemoryUtils.RamMemoryInfo var1);
   }

   private interface OnGetRamTotalMemCallback {
      void onGetRamTotalMem(long var1);
   }

   public static class PssInfo {
      public int dalvikPss;
      public int nativePss;
      public int otherPss;
      public int totalPss;
   }

   public static class RamMemoryInfo {
      public long availMem;
      public boolean isLowMemory;
      public long lowMemThreshold;
      public long totalMem;
   }
}
