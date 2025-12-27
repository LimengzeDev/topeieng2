package com.qihoo360.loader2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.mobilesafe.core.BuildConfig;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.model.PluginInfo;
import com.qihoo360.replugin.utils.Charsets;
import com.qihoo360.replugin.utils.CloseableUtils;
import com.qihoo360.replugin.utils.IOUtils;
import java.io.Closeable;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

public class PluginDesc {
    private static final String c = "PluginDesc";
    private static final boolean d = BuildConfig.a;
    private static final byte[] e = new byte[0];
    private static volatile BroadcastReceiver f;
    private static final byte[] g = new byte[0];
    private static volatile boolean h;
    private static volatile HashMap<String, PluginDesc> i;
    private String a;
    private boolean b;

    private static HashMap<String, PluginDesc> f() {
        k();
        if (i != null && !h) {
            return i;
        }
        synchronized (e) {
            if (i == null || h) {
                if (d) {
                    Log.d(c, "load(): Change, Ready to load");
                }
                i = new HashMap();
                i(PMF.d());
                h = false;
                return i;
            }
            HashMap hashMap = i;
            return hashMap;
        }
    }

    private static boolean i(Context context) {
        JSONArray j = j(context);
        int i = 0;
        if (j == null) {
            return false;
        }
        while (i < j.length()) {
            JSONObject optJSONObject = j.optJSONObject(i);
            if (optJSONObject != null) {
                String optString = optJSONObject.optString(PluginInfo.PI_NAME);
                if (!TextUtils.isEmpty(optString)) {
                    PluginDesc uniqueKeyTreeMap = new UniqueKeyTreeMap(optString);
                    optJSONObject.optString("display");
                    optJSONObject.optString("desc");
                    uniqueKeyTreeMap.b = optJSONObject.optBoolean("large");
                    i.put(optString, uniqueKeyTreeMap);
                }
            }
            i++;
        }
        return true;
    }

    private static void k() {
        if (f == null) {
            synchronized (g) {
                if (f != null) {
                    return;
                }
                f = new BroadcastReceiver() {
                    public void onReceive(Context context, Intent intent) {
                        if (PluginDesc.d) {
                            Log.d(PluginDesc.c, "Receiver.onReceive(): Mark change!");
                        }
                        PluginDesc.h = true;
                        PluginDesc.f();
                    }
                };
                PluginUtils.a(PMF.d()).b(f, new UniqueKeyTreeMap("com.qihoo360.mobilesafe.plugin_desc_update"));
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x002d A:{Catch:{ all -> 0x003a }} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static JSONArray j(Context context) {
        Closeable openLatestFile;
        Exception e;
        Throwable th;
        try {
            openLatestFile = RePlugin.getConfig().b().openLatestFile(context, "plugins-list.json");
            if (openLatestFile != null) {
                try {
                    JSONArray uniqueKeyTreeMap = new UniqueKeyTreeMap(IOUtils.i(openLatestFile, Charsets.a));
                    CloseableUtils.b(openLatestFile);
                    return uniqueKeyTreeMap;
                } catch (Exception e2) {
                    e = e2;
                    try {
                        if (d) {
                            Log.e(c, e.getMessage(), e);
                        }
                        CloseableUtils.b(openLatestFile);
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        CloseableUtils.b(openLatestFile);
                        throw th;
                    }
                }
            }
        } catch (Exception e3) {
            e = e3;
            openLatestFile = null;
            if (d) {
            }
            CloseableUtils.b(openLatestFile);
            return null;
        } catch (Throwable th3) {
            th = th3;
            openLatestFile = null;
            CloseableUtils.b(openLatestFile);
            throw th;
        }
        CloseableUtils.b(openLatestFile);
        return null;
    }

    public PluginDesc(String str) {
        this.a = str;
    }

    public static PluginDesc e(String str) {
        return (PluginDesc) f().get(str);
    }

    public String g() {
        return this.a;
    }

    public boolean h() {
        return this.b;
    }
}