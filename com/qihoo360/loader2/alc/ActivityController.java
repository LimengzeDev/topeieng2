package com.qihoo360.loader2.alc;

import android.app.Activity;
import com.qihoo360.replugin.helper.LogDebug;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;

public final class ActivityController {
    private static Map<?, ?> a;
    private static ArrayList<WeakReference<Activity>> b;

    public interface IActivityUpdate {
        void handleActivityUpdate();
    }

    public static final int a() {
        int size;
        ArrayList arrayList = b;
        if (arrayList != null) {
            size = arrayList.size();
        } else {
            Map map = a;
            size = map != null ? map.size() : -1;
        }
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("process sumActivities = ");
            stringBuilder.append(size);
            PluginServiceManager.a("ws000", stringBuilder.toString());
        }
        return size;
    }
}