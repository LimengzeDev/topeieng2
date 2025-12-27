package com.qihoo360.loader2;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.text.TextUtils;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.model.PluginInfo;
import org.json.JSONException;
import org.json.JSONObject;

public class PluginStatusController {
    @SuppressLint({"StaticFieldLeak"})
    private static Application a;

    private static class PluginStatus {
        JSONObject a;

        PluginStatus(String str, int i, int i2) {
            try {
                JSONObject jSONObject = new JSONObject();
                this.a = jSONObject;
                jSONObject.put("pn", str);
                this.a.put(PluginInfo.PI_VER, i);
                this.a.put("ctime", System.currentTimeMillis());
                this.a.put("st", i2);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        PluginStatus(String str) throws JSONException {
            this.a = new UniqueKeyTreeMap(str);
        }

        public int a() {
            return this.a.optInt("st");
        }

        public int b() {
            return this.a.optInt(PluginInfo.PI_VER);
        }

        String c() {
            return this.a.toString();
        }
    }

    public static int c(String str, int i) {
        PluginStatus e = e(str);
        String str2 = "ws001";
        if (e == null) {
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("PStatusC.getStatus(): ps is null. pn=");
                stringBuilder.append(str);
                PluginServiceManager.a(str2, stringBuilder.toString());
            }
            return 0;
        }
        String str3 = "; pn=";
        if (i == -1 || e.b() == i) {
            int a = e.a();
            if (LogDebug.a) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("PStatusC.getStatus(): ver match. ver=");
                stringBuilder2.append(i);
                stringBuilder2.append(str3);
                stringBuilder2.append(str);
                stringBuilder2.append("; st=");
                stringBuilder2.append(a);
                PluginServiceManager.a(str2, stringBuilder2.toString());
            }
            return a;
        }
        if (LogDebug.a) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("PStatusC.getStatus(): ver not match. ver=");
            stringBuilder3.append(i);
            stringBuilder3.append("; expect=");
            stringBuilder3.append(e.b());
            stringBuilder3.append(str3);
            stringBuilder3.append(str);
            PluginServiceManager.a(str2, stringBuilder3.toString());
        }
        return 0;
    }

    public static void h(String str, int i, int i2) {
        String str2 = "; ver=";
        String str3 = "ws001";
        if (i2 == 0) {
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("PStatusC.setStatus(): Status is OK, Clear. pn=");
                stringBuilder.append(str);
                stringBuilder.append(str2);
                stringBuilder.append(i);
                PluginServiceManager.a(str3, stringBuilder.toString());
            }
            f(a, str);
            return;
        }
        a(a, str, new PluginStatus(str, i, i2).c());
        if (LogDebug.a) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("PStatusC.setStatus(): Set Status, pn=");
            stringBuilder2.append(str);
            stringBuilder2.append(str2);
            stringBuilder2.append(i);
            stringBuilder2.append("; st=");
            stringBuilder2.append(i2);
            PluginServiceManager.a(str3, stringBuilder2.toString());
        }
    }

    private static PluginStatus e(String str) {
        String d = d(a, str);
        if (TextUtils.isEmpty(d)) {
            return null;
        }
        try {
            return new UniqueKeyTreeMap(d);
        } catch (JSONException e) {
            if (LogDebug.a) {
                LogDebug.b("ws001", "PStatusC.getStatus(): json err.", e);
            }
            f(a, str);
            return null;
        }
    }

    private static void a(Context context, String str, String str2) {
        Editor edit = context.getSharedPreferences("plugins", 0).edit();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ps-");
        stringBuilder.append(str);
        edit.putString(stringBuilder.toString(), str2).commit();
    }

    private static String d(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("plugins", 0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ps-");
        stringBuilder.append(str);
        return sharedPreferences.getString(stringBuilder.toString(), null);
    }

    private static void f(Context context, String str) {
        Editor edit = context.getSharedPreferences("plugins", 0).edit();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ps-");
        stringBuilder.append(str);
        edit.remove(stringBuilder.toString()).commit();
    }

    public static int b(String str) {
        return c(str, -1);
    }

    public static void g(Application application) {
        a = application;
    }
}