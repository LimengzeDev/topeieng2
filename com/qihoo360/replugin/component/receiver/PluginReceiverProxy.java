package com.qihoo360.replugin.component.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.arouter.thread.CancelableCountDownLatch;
import com.qihoo360.i.Factory;
import com.qihoo360.loader2.MP;
import com.qihoo360.loader2.PluginProcessMain;
import com.qihoo360.loader2.PluginStatusController;
import com.qihoo360.replugin.component.ComponentList;
import com.qihoo360.replugin.helper.LogDebug;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;

public class PluginReceiverProxy extends BroadcastReceiver {
    private HashMap<String, HashMap<String, List<String>>> a;
    private final ConcurrentHashMap<String, Integer> b = new ConcurrentHashMap();

    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        if (this.a != null) {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action)) {
                String str = "ms-receiver";
                if (LogDebug.a) {
                    PluginServiceManager.a(str, String.format("代理 Receiver 收到 action: %s ", new Object[]{action}));
                }
                HashMap hashMap = (HashMap) this.a.get(action);
                if (hashMap != null) {
                    try {
                        for (Entry entry : hashMap.entrySet()) {
                            String str2 = (String) entry.getKey();
                            if (entry.getValue() != null) {
                                for (String str3 : new ArrayList((Collection) entry.getValue())) {
                                    try {
                                        String a = a(str2, str3);
                                        if (a == -2) {
                                            PluginProcessMain.t().onReceive(str2, str3, intent);
                                        } else {
                                            MP.i(str2, a, new CancelableCountDownLatch(0)).onReceive(str2, str3, intent);
                                        }
                                    } catch (Throwable th) {
                                        if (LogDebug.a) {
                                            Log.d(str, th.toString());
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        if (LogDebug.a) {
                            Log.d(str, th2.toString());
                        }
                    }
                }
            }
        }
    }

    private String a(String str, String str2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append("-");
        stringBuilder.append(str2);
        String stringBuilder2 = stringBuilder.toString();
        if (!this.b.containsKey(stringBuilder2)) {
            ComponentList queryPluginComponentList = Factory.queryPluginComponentList(str);
            if (queryPluginComponentList != null) {
                HashMap receiverMap = queryPluginComponentList.getReceiverMap();
                if (receiverMap != null) {
                    ActivityInfo activityInfo = (ActivityInfo) receiverMap.get(str2);
                    if (activityInfo != null) {
                        this.b.put(stringBuilder2, PluginStatusController.b(activityInfo.processName));
                    }
                }
            }
        }
        return this.b.containsKey(stringBuilder2) ? ((Integer) this.b.get(stringBuilder2)).intValue() : -1;
    }

    public static Class b(ClassLoader classLoader, String str) throws ClassNotFoundException {
        return classLoader.loadClass(str);
    }

    public void c(HashMap<String, HashMap<String, List<String>>> hashMap) {
        this.a = hashMap;
    }
}