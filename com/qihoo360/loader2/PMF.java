package com.qihoo360.loader2;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.text.TextUtils;
import com.qihoo360.i.Factory;
import com.qihoo360.i.Factory2;
import com.qihoo360.loader.utils.PatchClassLoaderUtils;
import com.qihoo360.replugin.helper.LogRelease;

public class PMF {
    private static Context a;
    static PmBase b;

    public static final void c(Activity activity, Intent intent) {
        String str = "ws001";
        activity.finish();
        try {
            PluginIntent pluginIntent = new PluginIntent(intent);
            String e = pluginIntent.e();
            StringBuilder stringBuilder;
            if (TextUtils.isEmpty(e)) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("f.a f: orig=nul i=");
                stringBuilder.append(intent);
                LogRelease.b(str, stringBuilder.toString());
                return;
            }
            String b = pluginIntent.b();
            if (TextUtils.isEmpty(b)) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("f.a f: c=nul i=");
                stringBuilder.append(intent);
                LogRelease.b(str, stringBuilder.toString());
                return;
            }
            String f = pluginIntent.f();
            if (TextUtils.isEmpty(f)) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("f.a f: n=nul i=");
                stringBuilder.append(intent);
                LogRelease.b(str, stringBuilder.toString());
                return;
            }
            String a = pluginIntent.a();
            if (TextUtils.isEmpty(a)) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("f.a f: t=nul i=");
                stringBuilder.append(intent);
                LogRelease.b(str, stringBuilder.toString());
                return;
            }
            int g = pluginIntent.g();
            if (PluginManager.e(g)) {
                int c = pluginIntent.c();
                if (c >= 0) {
                    if (c < 10) {
                        pluginIntent.l(c + 1);
                        b.p.d.f(activity, intent, e, b, f, a, g);
                        return;
                    }
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("f.a f: ooc c=");
                stringBuilder.append(c);
                LogRelease.b(str, stringBuilder.toString());
                return;
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append("f.a f: p=");
            stringBuilder.append(g);
            stringBuilder.append(" i=");
            stringBuilder.append(intent);
            LogRelease.b(str, stringBuilder.toString());
        } catch (Throwable th) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("f.a f: ");
            stringBuilder2.append(th.getMessage());
            LogRelease.c(str, stringBuilder2.toString(), th);
        }
    }

    public static final void g(Application application) {
        i(application);
        PluginManager.b(application);
        PmBase pmBase = new PmBase(application);
        b = pmBase;
        pmBase.p();
        Factory.sPluginManager = f();
        Factory2.sPLProxy = e();
        PatchClassLoaderUtils.a(application);
    }

    public static final void a() {
        b.e();
    }

    public static final void b() {
        b.f();
    }

    public static final Context d() {
        return a;
    }

    public static final PluginLibraryInternalProxy e() {
        return b.r;
    }

    public static final PluginCommImpl f() {
        return b.q;
    }

    public static final Class<?> h(String str, boolean z) {
        return b.y(str, z);
    }

    private static final void i(Context context) {
        a = context;
    }

    public static void j(Intent intent) throws RemoteException {
        b.p.fetchServiceServer().stopService(intent, null);
    }
}