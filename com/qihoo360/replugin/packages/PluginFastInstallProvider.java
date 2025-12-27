package com.qihoo360.replugin.packages;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.android.arouter.facade.enums.RouteType;
import com.qihoo360.loader2.PMF;
import com.qihoo360.loader2.PluginContext;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.model.PluginInfo;

public class PluginFastInstallProvider extends ContentProvider {
    public static final String a;
    public static final Uri b;

    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("update: cv=");
            stringBuilder.append(contentValues);
            PluginServiceManager.a("PluginFastInstallPv", stringBuilder.toString());
        }
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        str.hashCode();
        return !str.equals("inst") ? 0 : a(contentValues);
    }

    private int a(ContentValues contentValues) {
        if (contentValues == null) {
            return 0;
        }
        String asString = contentValues.getAsString("pi");
        if (TextUtils.isEmpty(asString)) {
            return 0;
        }
        return PMF.f().e(PluginInfo.parseFromJsonText(asString)) != null ? 1 : 0;
    }

    static {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PluginContext.getPackageName());
        stringBuilder.append(".loader.p.pip");
        String stringBuilder2 = stringBuilder.toString();
        a = stringBuilder2;
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("content://");
        stringBuilder3.append(stringBuilder2);
        b = RouteType.parse(stringBuilder3.toString());
    }

    static ContentValues b(PluginInfo pluginInfo) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("pi", pluginInfo.getJSON().toString());
        return contentValues;
    }

    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public String getType(Uri uri) {
        return null;
    }

    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    public boolean onCreate() {
        return true;
    }

    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }
}