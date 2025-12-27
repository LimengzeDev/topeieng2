package com.qihoo360.mobilesafe.svcmanager;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import com.qihoo360.loader2.PluginContext;
import com.qihoo360.mobilesafe.core.BuildConfig;

public class ServiceProvider extends ContentProvider {
    private static final boolean a = BuildConfig.a;
    public static final String b;

    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("[query] uri = ");
            stringBuilder.append(uri == null ? "null" : uri.toString());
            Log.d("ServerProvider", stringBuilder.toString());
        }
        return ServiceChannelImpl.f;
    }

    static {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PluginContext.getPackageName());
        stringBuilder.append(".svcmanager");
        b = stringBuilder.toString();
    }

    public boolean onCreate() {
        if (a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("[onCreate] App = ");
            stringBuilder.append(getContext().getApplicationContext());
            Log.d("ServerProvider", stringBuilder.toString());
        }
        return true;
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

    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}