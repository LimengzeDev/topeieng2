package com.qihoo360.loader2;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.net.Uri.Builder;
import android.os.IBinder;
import android.text.TextUtils;
import com.qihoo360.i.IPluginManager;
import com.qihoo360.loader2.sp.PrefImpl;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.component.process.ProcessPitProviderBase;
import com.qihoo360.replugin.component.process.ProcessPitProviderPersist;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.utils.CloseableUtils;
import java.util.Arrays;

public class PluginProviderStub {
    private static final String[] a = new String[]{RePlugin.PLUGIN_NAME_MAIN};
    static PrefImpl b;

    public static final Uri f(Uri uri, ContentValues contentValues) {
        boolean z = LogDebug.a;
        String str = "ws001";
        if (z) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("stubPlugin values=");
            stringBuilder.append(contentValues);
            PluginServiceManager.a(str, stringBuilder.toString());
        }
        if (!TextUtils.equals(contentValues.getAsString("main_method"), "start_process")) {
            return null;
        }
        Uri build = new Builder().scheme("content").authority(IPluginManager.KEY_PROCESS).encodedPath("status").encodedQuery("loaded=1").build();
        if (z) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("plugin provider: return uri=");
            stringBuilder2.append(build);
            PluginServiceManager.a(str, stringBuilder2.toString());
        }
        long longValue = contentValues.getAsLong("cookie").longValue();
        long j = PMF.b.l;
        StringBuilder stringBuilder3;
        if (j == 0) {
            if (z) {
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append("set cookie: ");
                stringBuilder3.append(longValue);
                PluginServiceManager.a(str, stringBuilder3.toString());
            }
            PMF.b.l = longValue;
        } else if (j != longValue) {
            if (z) {
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append("reset cookie: ");
                stringBuilder3.append(longValue);
                PluginServiceManager.a(str, stringBuilder3.toString());
            }
            PMF.b.l = longValue;
            PluginProcessMain.k();
        }
        return build;
    }

    private static final IBinder c(Context context, String str) {
        Throwable th;
        Cursor cursor = null;
        try {
            Cursor query = context.getContentResolver().query(ProcessPitProviderPersist.b, a, str, null, null);
            str = "ws001";
            if (query == null) {
                try {
                    if (LogDebug.a) {
                        PluginServiceManager.a(str, "proxy fetch binder: cursor is null");
                    }
                    CloseableUtils.a(query);
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    cursor = query;
                    CloseableUtils.a(cursor);
                    throw th;
                }
            }
            while (query.moveToNext()) {
            }
            IBinder a = BinderCursor.a(query);
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("proxy fetch binder: binder=");
                stringBuilder.append(a);
                PluginServiceManager.a(str, stringBuilder.toString());
            }
            CloseableUtils.a(query);
            return a;
        } catch (Throwable th3) {
            th = th3;
            CloseableUtils.a(cursor);
            throw th;
        }
    }

    static final boolean d(Context context, int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("main_method", "start_process");
        contentValues.put("cookie", Long.valueOf(PMF.b.l));
        Uri insert = context.getContentResolver().insert(ProcessPitProviderBase.buildUri(i), contentValues);
        boolean z = LogDebug.a;
        String str = "ws001";
        if (z) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("proxyStartPluginProcess insert.rc=");
            stringBuilder.append(insert != null ? insert.toString() : "null");
            PluginServiceManager.a(str, stringBuilder.toString());
        }
        if (insert != null) {
            return true;
        }
        if (z) {
            PluginServiceManager.a(str, "proxyStartPluginProcess failed");
        }
        return false;
    }

    public static final Cursor e(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("stubMain projection=");
            stringBuilder.append(Arrays.toString(strArr));
            stringBuilder.append(" selection=");
            stringBuilder.append(str);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        if ("main_binder".equals(str)) {
            return BinderCursor.b(PMF.b.k());
        }
        if (!"main_pref".equals(str)) {
            return null;
        }
        a();
        return BinderCursor.b(b);
    }

    static final void a() {
        if (b == null) {
            b = new PrefImpl();
        }
    }

    static final void b(Context context) {
    }
}