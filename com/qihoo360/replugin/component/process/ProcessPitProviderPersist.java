package com.qihoo360.replugin.component.process;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.alibaba.android.arouter.facade.enums.RouteType;
import com.qihoo360.loader2.PluginContext;
import com.qihoo360.loader2.PluginProviderStub;

public class ProcessPitProviderPersist extends ContentProvider {
    private static final String a;
    public static final Uri b;

    static {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PluginContext.getPackageName());
        stringBuilder.append(".loader.p.main");
        String stringBuilder2 = stringBuilder.toString();
        a = stringBuilder2;
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("content://");
        stringBuilder3.append(stringBuilder2);
        stringBuilder3.append("/main");
        b = RouteType.parse(stringBuilder3.toString());
    }

    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return PluginProviderStub.e(uri, strArr, str, strArr2, str2);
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

    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}