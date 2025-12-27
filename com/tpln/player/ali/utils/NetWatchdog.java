package com.tpln.player.ali.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;

public class NetWatchdog {
   private static final String TAG = "NetWatchdog";
   private boolean isReconnect;
   private Context mContext;
   private NetWatchdog.NetChangeListener mNetChangeListener;
   private NetWatchdog.NetConnectedListener mNetConnectedListener;
   private IntentFilter mNetIntentFilter;
   private BroadcastReceiver mReceiver;

   public NetWatchdog(Context var1) {
   }

   public static boolean hasNet(Context var0) {
      return false;
   }

   public static boolean is4GConnected(Context var0) {
      return false;
   }

   public void setNetChangeListener(NetWatchdog.NetChangeListener var1) {
   }

   public void setNetConnectedListener(NetWatchdog.NetConnectedListener var1) {
   }

   public void startWatch() {
   }

   public void stopWatch() {
   }

   public interface NetChangeListener {
      void on4GToWifi();

      void onNetDisconnected();

      void onWifiTo4G();
   }

   public interface NetConnectedListener {
      void onNetUnConnected();

      void onReNetConnected(boolean var1);
   }
}
