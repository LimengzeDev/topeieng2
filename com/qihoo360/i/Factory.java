package com.qihoo360.i;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import com.qihoo360.loader2.PluginCommImpl;
import com.qihoo360.mobilesafe.core.BuildConfig;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.component.ComponentList;
import java.util.List;

public final class Factory {
    public static final String PLUGIN_ENTRY_CLASS_NAME = "Entry";
    public static final Class<?>[] PLUGIN_ENTRY_EXPORT_METHOD2_PARAMS = new Class[]{Context.class, ClassLoader.class, IBinder.class};
    public static final String PLUGIN_ENTRY_EXPORT_METHOD_NAME = "create";
    public static final Class<?>[] PLUGIN_ENTRY_EXPORT_METHOD_PARAMS = new Class[]{Context.class, IPluginManager.class};
    public static final String PLUGIN_ENTRY_PACKAGE_PREFIX = "com.qihoo360.plugin";
    public static final String REPLUGIN_LIBRARY_ENTRY_PACKAGE_PREFIX = "com.qihoo360.replugin";
    public static PluginCommImpl sPluginManager;

    public static final boolean startActivity(Context context, Intent intent, String str, String str2, int i) {
        if (!(TextUtils.isEmpty(str) || TextUtils.isEmpty(str2))) {
            intent.setComponent(RePlugin.createComponentName(str, str2));
        }
        return startActivityWithNoInjectCN(context, intent, str, str2, i);
    }

    public static final Uri makePluginProviderUri(String str, Uri uri, int i) {
        if (!BuildConfig.a) {
            return uri;
        }
        throw new IllegalStateException();
    }

    public static final ActivityInfo queryActivityInfo(String str, String str2) {
        ComponentList l = sPluginManager.l(str);
        return l != null ? l.getActivity(str2) : null;
    }

    public static final ServiceInfo queryServiceInfo(String str, String str2) {
        ComponentList l = sPluginManager.l(str);
        return l != null ? l.getService(str2) : null;
    }

    public static final boolean startActivityWithNoInjectCN(Context context, Intent intent, String str, String str2, int i) {
        boolean r = sPluginManager.r(context, intent, str, str2, i);
        RePlugin.getConfig().d().onStartActivityCompleted(str, str2, r);
        return r;
    }

    public static final String fetchPluginName(ClassLoader classLoader) {
        return sPluginManager.a(classLoader);
    }

    public static ActivityInfo getActivityInfo(String str, String str2, Intent intent) {
        return sPluginManager.b(str, str2, intent);
    }

    public static final boolean isPluginLoaded(String str) {
        return sPluginManager.c(str);
    }

    public static final ComponentName loadPluginActivity(Intent intent, String str, String str2, int i) {
        return sPluginManager.d(intent, str, str2, i);
    }

    @Deprecated
    public static final Uri loadPluginProvider(String str, String str2, int i) {
        return sPluginManager.f(str, str2, i);
    }

    public static final ComponentName loadPluginService(String str, String str2, int i) {
        return sPluginManager.g(str, str2, i);
    }

    public static final IBinder query(String str, String str2) {
        return sPluginManager.h(str, str2);
    }

    public static final IBinder query(String str, String str2, int i) {
        return sPluginManager.i(str, str2, i);
    }

    @Deprecated
    public static final IModule query(String str, Class<? extends IModule> cls) {
        return sPluginManager.j(str, cls);
    }

    public static final ClassLoader queryPluginClassLoader(String str) {
        return sPluginManager.k(str);
    }

    public static final ComponentList queryPluginComponentList(String str) {
        return sPluginManager.l(str);
    }

    public static final Context queryPluginContext(String str) {
        return sPluginManager.m(str);
    }

    public static final PackageInfo queryPluginPackageInfo(String str) {
        return sPluginManager.n(str);
    }

    public static final PackageInfo queryPluginPackageInfo(String str, int i) {
        return sPluginManager.o(str, i);
    }

    public static final Resources queryPluginResouces(String str) {
        return sPluginManager.p(str);
    }

    public static List<ActivityInfo> queryPluginsReceiverList(Intent intent) {
        return sPluginManager.q(intent);
    }

    public static boolean startActivityForResult(Activity activity, Intent intent, int i, Bundle bundle) {
        return sPluginManager.s(activity, intent, i, bundle);
    }
}