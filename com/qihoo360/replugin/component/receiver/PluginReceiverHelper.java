package com.qihoo360.replugin.component.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.qihoo360.i.Factory;
import com.qihoo360.mobilesafe.api.Tasks;
import com.qihoo360.replugin.helper.LogDebug;
import java.util.HashMap;

public class PluginReceiverHelper {
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0072  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(String str, final String str2, HashMap<String, BroadcastReceiver> hashMap, final Intent intent) {
        Throwable th;
        String str3 = "ms-receiver";
        if (!TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(str2)) {
                final Context queryPluginContext = Factory.queryPluginContext(str);
                if (queryPluginContext != null) {
                    BroadcastReceiver broadcastReceiver;
                    String format = String.format("%s-%s", new Object[]{str, str2});
                    BroadcastReceiver broadcastReceiver2 = null;
                    if (hashMap != null) {
                        if (hashMap.containsKey(format)) {
                            broadcastReceiver = (BroadcastReceiver) hashMap.get(format);
                            if (broadcastReceiver != null) {
                                Tasks.d(new Runnable() {
                                    public void run() {
                                        if (LogDebug.a) {
                                            PluginServiceManager.a("ms-receiver", String.format("调用 %s.onReceive()", new Object[]{str2}));
                                        }
                                        broadcastReceiver.onReceive(queryPluginContext, intent);
                                    }
                                });
                            }
                            return;
                        }
                    }
                    try {
                        Class b = PluginReceiverProxy.b(queryPluginContext.getClassLoader(), str2);
                        if (b != null) {
                            BroadcastReceiver broadcastReceiver3 = (BroadcastReceiver) b.newInstance();
                            if (hashMap != null) {
                                try {
                                    hashMap.put(format, broadcastReceiver3);
                                } catch (Throwable th2) {
                                    th = th2;
                                    broadcastReceiver2 = broadcastReceiver3;
                                    if (LogDebug.a) {
                                    }
                                    broadcastReceiver = broadcastReceiver2;
                                    if (broadcastReceiver != null) {
                                    }
                                    return;
                                }
                            }
                            if (LogDebug.a) {
                                PluginServiceManager.a(str3, String.format("反射创建 Receiver 实例 %s", new Object[]{str2}));
                            }
                            broadcastReceiver2 = broadcastReceiver3;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (LogDebug.a) {
                            PluginServiceManager.a(str3, th.toString());
                        }
                        broadcastReceiver = broadcastReceiver2;
                        if (broadcastReceiver != null) {
                        }
                        return;
                    }
                    broadcastReceiver = broadcastReceiver2;
                    if (broadcastReceiver != null) {
                    }
                    return;
                }
                return;
            }
        }
        if (LogDebug.a) {
            PluginServiceManager.a(str3, "plugin or receiver or intent is null, return.");
        }
    }
}