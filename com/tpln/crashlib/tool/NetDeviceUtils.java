package com.tpln.crashlib.tool;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.net.DhcpInfo;
import android.net.wifi.WifiInfo;
import java.io.Closeable;

public final class NetDeviceUtils {
   private static final String LINE_SEP = System.getProperty("line.separator");

   private NetDeviceUtils() {
   }

   private static void closeIO(Closeable... var0) {
   }

   public static NetDeviceUtils.CommandResult execCmd(String[] var0, boolean var1, boolean var2) {
      return null;
   }

   private static double formatDouble(double var0, int var2) {
      return 0.0;
   }

   @SuppressLint({"HardwareIds"})
   public static String getAndroidID(Context var0) {
      return null;
   }

   public static long getAvailMemory(Context var0) {
      return 0L;
   }

   public static String getBrand() {
      return null;
   }

   public static String getCpuType() {
      return null;
   }

   public static DhcpInfo getDhcpInfo(Context var0) {
      return null;
   }

   public static String getHostIP(String var0) {
      return null;
   }

   public static String getHostName(String var0) {
      return null;
   }

   public static String getId() {
      return null;
   }

   public static String getMacAddress(Context var0) {
      return null;
   }

   private static String getMacAddressByFile() {
      return null;
   }

   private static String getMacAddressByNetworkInterface() {
      return null;
   }

   @SuppressLint({"HardwareIds", "MissingPermission"})
   private static String getMacAddressByWifiInfo(Context var0) {
      return null;
   }

   public static String getManufacturer() {
      return null;
   }

   public static String getModel() {
      return null;
   }

   public static int getRealHeightPixels(Context var0) {
      return 0;
   }

   private static String getRomAvailableSize(Context var0) {
      return null;
   }

   public static String getRomSpace(Context var0) {
      return null;
   }

   private static String getRomTotalSize(Context var0) {
      return null;
   }

   private static String getSDAvailableSize(Context var0) {
      return null;
   }

   public static String getSDCardSpace(Context var0) {
      return null;
   }

   public static int getSDKVersionCode() {
      return 0;
   }

   public static String getSDKVersionName() {
      return null;
   }

   private static String getSDTotalSize(Context var0) {
      return null;
   }

   public static double getScreenInch(Activity var0) {
      return 0.0;
   }

   public static long getTotalMemory(Context var0) {
      return 0L;
   }

   public static int getWidthPixels(Context var0) {
      return 0;
   }

   public static WifiInfo getWifiInfo(Context var0) {
      return null;
   }

   public static int getWifiIp(Context var0) {
      return 0;
   }

   public static String getWifiName(Context var0) {
      return null;
   }

   public static String getWifiState(Context var0) {
      return null;
   }

   public static String intToIp(int var0) {
      return null;
   }

   public static boolean isDeviceRooted() {
      return false;
   }

   public static boolean isWifiConnect(Context var0) {
      return false;
   }

   public static class CommandResult {
      public String errorMsg;
      public int result;
      public String successMsg;

      public CommandResult(int var1, String var2, String var3) {
      }
   }
}
