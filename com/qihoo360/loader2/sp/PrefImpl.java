package com.qihoo360.loader2.sp;

import android.os.Bundle;
import android.os.RemoteException;
import com.qihoo360.loader2.sp.IPref.Stub;
import com.qihoo360.replugin.helper.LogDebug;
import java.util.HashMap;

public final class PrefImpl extends Stub {
    HashMap<String, Bundle> a = new HashMap();

    private int a(String str) {
        int i;
        synchronized (this.a) {
            i = (Bundle) this.a.get(str);
            if (i == null) {
                i = new Bundle();
                this.a.put(str, i);
            }
        }
        return i;
    }

    public String get(String str, String str2, String str3) throws RemoteException {
        int a = a(str);
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("get: category=");
            stringBuilder.append(str);
            stringBuilder.append(" bundle=");
            stringBuilder.append(a);
            stringBuilder.append(" key=");
            stringBuilder.append(str2);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        return a.containsKey(str2) ? a.getString(str2) : str3;
    }

    public void set(String str, String str2, String str3) throws RemoteException {
        int a = a(str);
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("set: category=");
            stringBuilder.append(str);
            stringBuilder.append(" bundle=");
            stringBuilder.append(a);
            stringBuilder.append(" key=");
            stringBuilder.append(str2);
            stringBuilder.append(" value=");
            stringBuilder.append(str3);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        a.putString(str2, str3);
    }

    public Bundle getAll(String str) throws RemoteException {
        int a = a(str);
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("getAll: category=");
            stringBuilder.append(str);
            stringBuilder.append(" bundle=");
            stringBuilder.append(a);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        return a;
    }
}