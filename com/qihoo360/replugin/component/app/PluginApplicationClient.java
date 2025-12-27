package com.qihoo360.replugin.component.app;

import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.Configuration;
import android.os.Build.VERSION;
import android.text.TextUtils;
import com.qihoo360.mobilesafe.core.BuildConfig;
import com.qihoo360.replugin.RePluginInternal;
import com.qihoo360.replugin.component.ComponentList;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.model.PluginInfo;
import com.qihoo360.replugin.utils.basic.ArrayMap;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class PluginApplicationClient {
    private static volatile boolean e;
    private static final byte[] f = new byte[0];
    private static Method g;
    private static ArrayMap<String, WeakReference<PluginApplicationClient>> h = new ArrayMap();
    private final ClassLoader a;
    private final ApplicationInfo b;
    private Constructor c;
    private Application d;

    /* renamed from: com.qihoo360.replugin.component.app.PluginApplicationClient$1 */
    static class AnonymousClass1 implements ComponentCallbacks2 {
        final /* synthetic */ PluginApplicationClient a;

        AnonymousClass1(PluginApplicationClient pluginApplicationClient) {
            this.a = pluginApplicationClient;
        }

        public void onConfigurationChanged(Configuration configuration) {
            this.a.b(configuration);
        }

        public void onLowMemory() {
            this.a.d();
        }

        public void onTrimMemory(int i) {
            this.a.e(i);
        }
    }

    public static PluginApplicationClient g(String str, ClassLoader classLoader, ComponentList componentList, PluginInfo pluginInfo) {
        String str2 = "ws001";
        StringBuilder stringBuilder;
        if (pluginInfo.getFrameworkVersion() <= 1) {
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("PAC.create(): FrameworkVer less than 1. cl=");
                stringBuilder.append(classLoader);
                PluginServiceManager.a(str2, stringBuilder.toString());
            }
            return null;
        }
        PluginApplicationClient h = h(str);
        if (h != null) {
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("PAC.create(): Already Loaded.");
                stringBuilder.append(classLoader);
                PluginServiceManager.a(str2, stringBuilder.toString());
            }
            return h;
        }
        if (LogDebug.a) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("PAC.create(): Create and load Application. cl=");
            stringBuilder2.append(classLoader);
            PluginServiceManager.a(str2, stringBuilder2.toString());
        }
        try {
            l();
            h = new PluginApplicationClient(classLoader, componentList, pluginInfo);
            if (!h.m()) {
                return null;
            }
            h.put(str, new WeakReference(h));
            if (VERSION.SDK_INT >= 14) {
                RePluginInternal.b().registerComponentCallbacks(new AnonymousClass1(h));
            }
            return h;
        } catch (Throwable th) {
            if (BuildConfig.a) {
                th.printStackTrace();
            }
            return null;
        }
    }

    private PluginApplicationClient(ClassLoader classLoader, ComponentList componentList, PluginInfo pluginInfo) {
        this.a = classLoader;
        ApplicationInfo application = componentList.getApplication();
        this.b = application;
        if (application != null) {
            try {
                if (!TextUtils.isEmpty(application.className)) {
                    i();
                }
            } catch (Throwable th) {
                if (BuildConfig.a) {
                    th.printStackTrace();
                }
                this.d = new Application();
                return;
            }
        }
        if (!m() && pluginInfo.getFrameworkVersion() >= 3) {
            this.d = new Application();
        }
    }

    private static void l() throws NoSuchMethodException {
        if (!e) {
            synchronized (f) {
                if (e) {
                    return;
                }
                Method declaredMethod = Application.class.getDeclaredMethod("attach", new Class[]{Context.class});
                g = declaredMethod;
                declaredMethod.setAccessible(true);
                e = true;
            }
        }
    }

    public void a(Context context) {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("PAC.callAttachBaseContext(): Call attachBaseContext(), cl=");
            stringBuilder.append(this.a);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        try {
            g.setAccessible(true);
            g.invoke(this.d, new Object[]{context});
        } catch (Throwable th) {
            if (BuildConfig.a) {
                th.printStackTrace();
            }
        }
    }

    private boolean i() {
        boolean z = false;
        try {
            j();
            k();
            if (this.d != null) {
                z = true;
            }
            return z;
        } catch (Throwable th) {
            if (BuildConfig.a) {
                th.printStackTrace();
            }
            return false;
        }
    }

    public void e(int i) {
        if (VERSION.SDK_INT >= 14) {
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("PAC.callOnLowMemory(): Call onTrimMemory(), cl=");
                stringBuilder.append(this.a);
                stringBuilder.append("; lv=");
                stringBuilder.append(i);
                PluginServiceManager.a("ws001", stringBuilder.toString());
            }
            this.d.onTrimMemory(i);
        }
    }

    private void j() throws ClassNotFoundException, NoSuchMethodException {
        this.c = this.a.loadClass(this.b.className).getConstructor(new Class[0]);
    }

    private void k() throws IllegalAccessException, InvocationTargetException, InstantiationException {
        Object newInstance = this.c.newInstance(new Object[0]);
        if (newInstance instanceof Application) {
            this.d = (Application) newInstance;
        }
    }

    public static void n(Configuration configuration) {
        for (WeakReference weakReference : h.values()) {
            PluginApplicationClient pluginApplicationClient = (PluginApplicationClient) weakReference.get();
            if (pluginApplicationClient != null) {
                pluginApplicationClient.b(configuration);
            }
        }
    }

    public static void o() {
        for (WeakReference weakReference : h.values()) {
            PluginApplicationClient pluginApplicationClient = (PluginApplicationClient) weakReference.get();
            if (pluginApplicationClient != null) {
                pluginApplicationClient.d();
            }
        }
    }

    public static void p(int i) {
        for (WeakReference weakReference : h.values()) {
            PluginApplicationClient pluginApplicationClient = (PluginApplicationClient) weakReference.get();
            if (pluginApplicationClient != null) {
                pluginApplicationClient.e(i);
            }
        }
    }

    public void b(Configuration configuration) {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("PAC.callOnLowMemory(): Call onConfigurationChanged(), cl=");
            stringBuilder.append(this.a);
            stringBuilder.append("; nc=");
            stringBuilder.append(configuration);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        this.d.onConfigurationChanged(configuration);
    }

    public void c() {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("PAC.callOnCreate(): Call onCreate(), cl=");
            stringBuilder.append(this.a);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        this.d.onCreate();
    }

    public void d() {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("PAC.callOnLowMemory(): Call onLowMemory(), cl=");
            stringBuilder.append(this.a);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        this.d.onLowMemory();
    }

    public static PluginApplicationClient h(String str) {
        WeakReference weakReference = (WeakReference) h.get(str);
        return weakReference == null ? null : (PluginApplicationClient) weakReference.get();
    }

    private boolean m() {
        return this.d != null;
    }

    public Application f() {
        return this.d;
    }
}