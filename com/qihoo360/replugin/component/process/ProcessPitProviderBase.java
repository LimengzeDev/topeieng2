package com.qihoo360.replugin.component.process;

import android.annotation.SuppressLint;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import com.alibaba.android.arouter.facade.enums.RouteType;
import com.qihoo360.loader2.PluginContext;
import com.qihoo360.loader2.PluginProviderStub;
import com.qihoo360.mobilesafe.core.BuildConfig;
import java.io.FileDescriptor;
import java.io.PrintWriter;

public class ProcessPitProviderBase extends ContentProvider {
    public static final String AUTHORITY_PREFIX;

    public static final Uri buildUri(int i) {
        StringBuilder stringBuilder;
        String str = "";
        if (i < 0) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append("N");
            str = stringBuilder.toString();
            i *= -1;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(i);
        String stringBuilder2 = stringBuilder.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("content://");
        stringBuilder3.append(AUTHORITY_PREFIX);
        stringBuilder3.append(stringBuilder2);
        stringBuilder3.append("/main");
        RouteType parse = RouteType.parse(stringBuilder3.toString());
        if (BuildConfig.a) {
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append("buildUri: uri=");
            stringBuilder3.append(parse);
            Log.d("ProviderBase", stringBuilder3.toString());
        }
        return parse;
    }

    static {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PluginContext.getPackageName());
        stringBuilder.append(".loader.p.main");
        AUTHORITY_PREFIX = stringBuilder.toString();
    }

    public Uri insert(Uri uri, ContentValues contentValues) {
        return PluginProviderStub.f(uri, contentValues);
    }

    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @SuppressLint({"Override"})
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public String getType(Uri uri) {
        return null;
    }

    public boolean onCreate() {
        return true;
    }

    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}