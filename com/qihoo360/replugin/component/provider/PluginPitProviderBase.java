package com.qihoo360.replugin.component.provider;

import android.annotation.TargetApi;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.loader2.PluginContext;

public abstract class PluginPitProviderBase extends ContentProvider {
    public static final String AUTHORITY_PREFIX;
    PluginProviderHelper a;

    public int bulkInsert(Uri uri, ContentValues[] contentValuesArr) {
        PluginUri d = this.a.d(uri);
        if (d == null) {
            return -1;
        }
        ContentProvider a = this.a.a(d);
        return a == null ? -1 : a.bulkInsert(d.a, contentValuesArr);
    }

    public int delete(Uri uri, String str, String[] strArr) {
        PluginUri d = this.a.d(uri);
        if (d == null) {
            return -1;
        }
        ContentProvider a = this.a.a(d);
        return a == null ? -1 : a.delete(d.a, str, strArr);
    }

    public String getType(Uri uri) {
        PluginUri d = this.a.d(uri);
        if (d == null) {
            return null;
        }
        ContentProvider a = this.a.a(d);
        return a == null ? null : a.getType(d.a);
    }

    public Uri insert(Uri uri, ContentValues contentValues) {
        PluginUri d = this.a.d(uri);
        if (d == null) {
            return null;
        }
        ContentProvider a = this.a.a(d);
        return a == null ? null : a.insert(d.a, contentValues);
    }

    public void onLowMemory() {
        for (ContentProvider onLowMemory : this.a.b.values()) {
            onLowMemory.onLowMemory();
        }
        super.onLowMemory();
    }

    @TargetApi(14)
    public void onTrimMemory(int i) {
        for (ContentProvider onTrimMemory : this.a.b.values()) {
            onTrimMemory.onTrimMemory(i);
        }
        super.onTrimMemory(i);
    }

    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        PluginUri d = this.a.d(uri);
        if (d == null) {
            return null;
        }
        ContentProvider a = this.a.a(d);
        return a == null ? null : a.query(d.a, strArr, str, strArr2, str2);
    }

    @TargetApi(16)
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
        PluginUri d = this.a.d(uri);
        if (d == null) {
            return null;
        }
        ContentProvider a = this.a.a(d);
        return a == null ? null : a.query(d.a, strArr, str, strArr2, str2, cancellationSignal);
    }

    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        PluginUri d = this.a.d(uri);
        if (d == null) {
            return -1;
        }
        ContentProvider a = this.a.a(d);
        return a == null ? -1 : a.update(d.a, contentValues, str, strArr);
    }

    protected PluginPitProviderBase(String str) {
        this.a = new UniqueKeyTreeMap(str);
    }

    static {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PluginContext.getPackageName());
        stringBuilder.append(".Plugin.NP.");
        AUTHORITY_PREFIX = stringBuilder.toString();
    }

    public boolean onCreate() {
        return true;
    }
}