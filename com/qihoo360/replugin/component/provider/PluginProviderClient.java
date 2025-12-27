package com.qihoo360.replugin.component.provider;

import android.annotation.TargetApi;
import android.content.ContentProviderClient;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.arouter.facade.enums.RouteType;
import com.qihoo360.i.Factory;
import com.qihoo360.i.IPluginManager;
import com.qihoo360.loader2.PluginStatusController;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.component.ComponentList;
import com.qihoo360.replugin.component.process.PluginProcessHost;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.helper.LogRelease;
import java.io.InputStream;
import java.io.OutputStream;

public class PluginProviderClient {
    public static Uri toCalledUri(Context context, String str, Uri uri, int i) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        } else if (uri == null) {
            throw new IllegalArgumentException();
        } else if (uri.getAuthority().startsWith(PluginPitProviderBase.AUTHORITY_PREFIX)) {
            return uri;
        } else {
            if (i == IPluginManager.PROCESS_AUTO) {
                i = b(str, uri.getAuthority());
                if (i == Integer.MAX_VALUE) {
                    return uri;
                }
            }
            String str2 = i == -2 ? PluginPitProviderPersist.b : PluginProcessHost.a(i) ? (String) PluginProcessHost.c.get(i) : PluginPitProviderUI.b;
            return RouteType.parse(String.format("content://%s/%s/%s", new Object[]{str2, str, uri.toString().replace("content://", "")}));
        }
    }

    private static String a(Context context, Uri uri) {
        String fetchPluginName = Factory.fetchPluginName(context.getClassLoader());
        String str = "ws001";
        StringBuilder stringBuilder;
        if (TextUtils.isEmpty(fetchPluginName)) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("ppc.fubc: pn is n. u=");
            stringBuilder.append(uri);
            LogRelease.b(str, stringBuilder.toString());
            return null;
        } else if (TextUtils.equals(fetchPluginName, RePlugin.PLUGIN_NAME_MAIN)) {
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("PluginProviderClient.fubc(): Call Main! u=");
                stringBuilder.append(uri);
                PluginServiceManager.a(str, stringBuilder.toString());
            }
            return null;
        } else {
            if (LogDebug.a) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("PluginProviderClient.fubc(): Call Plugin! u=");
                stringBuilder2.append(uri);
                PluginServiceManager.a(str, stringBuilder2.toString());
            }
            return fetchPluginName;
        }
    }

    private static int b(String str, String str2) {
        ComponentList queryPluginComponentList = Factory.queryPluginComponentList(str);
        String str3 = "; au=";
        String str4 = "PluginProviderClient";
        StringBuilder stringBuilder;
        if (queryPluginComponentList == null) {
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("getProcessByAuthority(): Fetch Component List Error! pn=");
                stringBuilder.append(str);
                stringBuilder.append(str3);
                stringBuilder.append(str2);
                Log.e(str4, stringBuilder.toString());
            }
            return Integer.MAX_VALUE;
        }
        ProviderInfo providerByAuthority = queryPluginComponentList.getProviderByAuthority(str2);
        if (providerByAuthority == null) {
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("getProcessByAuthority(): Not register! pn=");
                stringBuilder.append(str);
                stringBuilder.append(str3);
                stringBuilder.append(str2);
                Log.e(str4, stringBuilder.toString());
            }
            return Integer.MAX_VALUE;
        }
        int intValue = PluginStatusController.b(providerByAuthority.processName).intValue();
        if (LogDebug.a) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("getProcessByAuthority(): Okay! Process=");
            stringBuilder.append(intValue);
            stringBuilder.append("; pn=");
            stringBuilder.append(str);
            Log.d(str4, stringBuilder.toString());
        }
        return intValue;
    }

    public static ParcelFileDescriptor openFileDescriptor(Context context, Uri uri, String str) {
        try {
            return context.getContentResolver().openFileDescriptor(toCalledUri(context, uri), str);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @TargetApi(19)
    public static ParcelFileDescriptor openFileDescriptor(Context context, Uri uri, String str, CancellationSignal cancellationSignal) {
        try {
            return context.getContentResolver().openFileDescriptor(toCalledUri(context, uri), str, cancellationSignal);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static InputStream openInputStream(Context context, Uri uri) {
        try {
            return context.getContentResolver().openInputStream(toCalledUri(context, uri));
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static OutputStream openOutputStream(Context context, Uri uri) {
        try {
            return context.getContentResolver().openOutputStream(toCalledUri(context, uri));
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static OutputStream openOutputStream(Context context, Uri uri, String str) {
        try {
            return context.getContentResolver().openOutputStream(toCalledUri(context, uri), str);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static void registerContentObserver(Context context, Uri uri, boolean z, ContentObserver contentObserver) {
        try {
            context.getContentResolver().registerContentObserver(toCalledUri(context, uri), z, contentObserver);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static int bulkInsert(Context context, Uri uri, ContentValues[] contentValuesArr) {
        return context.getContentResolver().bulkInsert(toCalledUri(context, uri), contentValuesArr);
    }

    public static int delete(Context context, Uri uri, String str, String[] strArr) {
        return context.getContentResolver().delete(toCalledUri(context, uri), str, strArr);
    }

    public static String getType(Context context, Uri uri) {
        return context.getContentResolver().getType(toCalledUri(context, uri));
    }

    public static Uri insert(Context context, Uri uri, ContentValues contentValues) {
        return context.getContentResolver().insert(toCalledUri(context, uri), contentValues);
    }

    public static void notifyChange(Context context, Uri uri, ContentObserver contentObserver) {
        context.getContentResolver().notifyChange(toCalledUri(context, uri), contentObserver);
    }

    public static void notifyChange(Context context, Uri uri, ContentObserver contentObserver, boolean z) {
        context.getContentResolver().notifyChange(toCalledUri(context, uri), contentObserver, z);
    }

    public static Cursor query(Context context, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return context.getContentResolver().query(toCalledUri(context, uri), strArr, str, strArr2, str2);
    }

    @TargetApi(16)
    public static Cursor query(Context context, Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
        return context.getContentResolver().query(toCalledUri(context, uri), strArr, str, strArr2, str2, cancellationSignal);
    }

    public static Uri toCalledUri(Context context, Uri uri) {
        String a = a(context, uri);
        return a == null ? uri : toCalledUri(context, a, uri, IPluginManager.PROCESS_AUTO);
    }

    public static int update(Context context, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return context.getContentResolver().update(toCalledUri(context, uri), contentValues, str, strArr);
    }

    public static ContentProviderClient acquireContentProviderClient(Context context, String str) {
        return context.getContentResolver().acquireContentProviderClient(PluginPitProviderP0.AUTHORITY);
    }
}