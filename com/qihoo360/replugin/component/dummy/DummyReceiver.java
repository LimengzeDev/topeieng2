package com.qihoo360.replugin.component.dummy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.qihoo360.replugin.helper.LogRelease;

public class DummyReceiver extends BroadcastReceiver {
    public void onReceive(Context context, Intent intent) {
        LogRelease.d("ws001", "d.r o.c f");
    }
}