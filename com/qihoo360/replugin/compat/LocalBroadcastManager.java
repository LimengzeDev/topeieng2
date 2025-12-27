package com.qihoo360.replugin.compat;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

public abstract class LocalBroadcastManager {
    public static void a(Context context) {
        if (!CompatConfig.a) {
            if (!CompatConfig.b) {
            }
        }
    }

    public abstract void b(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter);

    public abstract boolean c(Intent intent);

    public abstract void d(Intent intent);

    public abstract void e(BroadcastReceiver broadcastReceiver);
}