package com.qihoo360.replugin.compat;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

public class LocalBroadcastManagerAndroidX extends LocalBroadcastManager {
    private final LocalBroadcastManager a;

    public LocalBroadcastManagerAndroidX(Context context) {
        this.a = LocalBroadcastManager.getInstance(context);
    }

    public void b(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        this.a.registerReceiver(broadcastReceiver, intentFilter);
    }

    public boolean c(Intent intent) {
        return this.a.sendBroadcast(intent);
    }

    public void d(Intent intent) {
        this.a.sendBroadcastSync(intent);
    }

    public void e(BroadcastReceiver broadcastReceiver) {
        this.a.unregisterReceiver(broadcastReceiver);
    }
}