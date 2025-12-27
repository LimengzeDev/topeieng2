package com.tpln.core.utils;

import android.content.Context;
import java.util.List;

@Deprecated
public class PermissionUtils {
   public static void checkAndRequestMorePermissions(Context var0, String[] var1, int var2) {
   }

   public static void checkAndRequestMorePermissions(Context var0, String[] var1, int var2, PermissionUtils.PermissionRequestSuccessCallBack var3) {
   }

   public static void checkAndRequestPermission(Context var0, String var1, int var2) {
   }

   public static void checkAndRequestPermission(Context var0, String var1, int var2, PermissionUtils.PermissionRequestSuccessCallBack var3) {
   }

   public static List<String> checkMorePermissions(Context var0, String[] var1) {
      return null;
   }

   public static void checkMorePermissions(Context var0, String[] var1, PermissionUtils.PermissionCheckCallBack var2) {
   }

   public static void checkPermission(Context var0, String var1, PermissionUtils.PermissionCheckCallBack var2) {
   }

   public static boolean checkPermission(Context var0, String var1) {
      return false;
   }

   public static boolean isPermissionRequestSuccess(int[] var0) {
      return false;
   }

   public static boolean judgePermission(Context var0, String var1) {
      return false;
   }

   public static void onRequestMorePermissionsResult(Context var0, String[] var1, PermissionUtils.PermissionCheckCallBack var2) {
   }

   public static void onRequestPermissionResult(Context var0, String var1, int[] var2, PermissionUtils.PermissionCheckCallBack var3) {
   }

   public static void requestMorePermissions(Context var0, List var1, int var2) {
   }

   public static void requestMorePermissions(Context var0, String[] var1, int var2) {
   }

   public static void requestPermission(Context var0, String var1, int var2) {
   }

   public static void toAppSetting(Context var0) {
   }

   public interface PermissionCheckCallBack {
      void onHasPermission();

      void onUserHasAlreadyTurnedDown(String... var1);

      void onUserHasAlreadyTurnedDownAndDontAsk(String... var1);
   }

   public interface PermissionRequestSuccessCallBack {
      void onHasPermission();
   }
}
