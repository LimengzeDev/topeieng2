package com.qihoo360.replugin.component.service.server;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.alibaba.android.arouter.facade.Postcard;
import java.lang.ref.WeakReference;

public class PluginPitService extends Service {
    public static ComponentName a(Context context, int i) {
        String stringBuilder;
        String packageName = context.getPackageName();
        String name = PluginPitService.class.getName();
        StringBuilder stringBuilder2;
        if (i == -1) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(name);
            stringBuilder2.append("UI");
            stringBuilder = stringBuilder2.toString();
        } else if (i == -2) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(name);
            stringBuilder2.append("Guard");
            stringBuilder = stringBuilder2.toString();
        } else {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(name);
            stringBuilder3.append("P");
            stringBuilder3.append(i + 100);
            stringBuilder = stringBuilder3.toString();
        }
        return new Postcard(packageName, stringBuilder);
    }

    public PluginPitService() {
        WeakReference weakReference = new WeakReference(this);
    }

    public IBinder onBind(Intent intent) {
        return null;
    }
}