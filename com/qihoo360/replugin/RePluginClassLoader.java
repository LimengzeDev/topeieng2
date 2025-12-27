package com.qihoo360.replugin;

import android.os.Build.VERSION;
import com.qihoo360.loader.utils.StringUtils;
import com.qihoo360.loader2.PMF;
import com.qihoo360.replugin.base.IPC;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.helper.LogRelease;
import com.qihoo360.replugin.utils.ReflectUtils;
import dalvik.system.PathClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.Enumeration;

public class RePluginClassLoader extends PathClassLoader {
    private final ClassLoader a;
    private Method b;
    private Method c;
    private Method d;
    private Method e;

    private void b(ClassLoader classLoader) {
        if (LogDebug.a && IPC.isPersistentProcess()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("copyFromOriginal: Fields=");
            stringBuilder.append(StringUtils.b(ReflectUtils.a(classLoader.getClass())));
            PluginServiceManager.a("RePluginClassLoader", stringBuilder.toString());
        }
        if (VERSION.SDK_INT <= 10) {
            a("libPath", classLoader);
            a("libraryPathElements", classLoader);
            a("mDexs", classLoader);
            a("mFiles", classLoader);
            a("mPaths", classLoader);
            a("mZips", classLoader);
            return;
        }
        a("pathList", classLoader);
    }

    private void a(String str, ClassLoader classLoader) {
        String str2 = "ws001";
        StringBuilder stringBuilder;
        try {
            Field c = ReflectUtils.c(classLoader.getClass(), str);
            if (c == null) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("rpcl.cfv: null! f=");
                stringBuilder.append(str);
                LogRelease.b(str2, stringBuilder.toString());
                return;
            }
            ReflectUtils.j(c);
            Object h = ReflectUtils.h(c, classLoader);
            ReflectUtils.n(c, this, h);
            if (LogDebug.a) {
                Object h2 = ReflectUtils.h(c, this);
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("copyFieldValue: Copied. f=");
                stringBuilder2.append(str);
                stringBuilder2.append("; actually=");
                stringBuilder2.append(h2);
                stringBuilder2.append("; orig=");
                stringBuilder2.append(h);
                PluginServiceManager.a("RePluginClassLoader", stringBuilder2.toString());
            }
        } catch (IllegalAccessException unused) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("rpcl.cfv: fail! f=");
            stringBuilder.append(str);
            LogRelease.b(str2, stringBuilder.toString());
        }
    }

    private void d(ClassLoader classLoader) {
        Class cls = String.class;
        Class cls2 = classLoader.getClass();
        Method d = ReflectUtils.d(cls2, "findResource", cls);
        this.b = d;
        d.setAccessible(true);
        d = ReflectUtils.d(cls2, "findResources", cls);
        this.c = d;
        d.setAccessible(true);
        d = ReflectUtils.d(cls2, "findLibrary", cls);
        this.d = d;
        d.setAccessible(true);
        Method d2 = ReflectUtils.d(cls2, "getPackage", cls);
        this.e = d2;
        d2.setAccessible(true);
    }

    protected Package getPackage(String str) {
        Package packageR = null;
        if (!(str == null || str.isEmpty())) {
            StringBuilder stringBuilder;
            try {
                packageR = (Package) this.e.invoke(this.a, new Object[]{str});
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
            } catch (IllegalAccessException e2) {
                e2.printStackTrace();
            } catch (InvocationTargetException e3) {
                e3.printStackTrace();
            }
            String str2 = "ws001";
            if (packageR == null) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("NRH lcl.gp.1: n=");
                stringBuilder.append(str);
                LogRelease.e(str2, stringBuilder.toString());
                packageR = super.getPackage(str);
            }
            if (packageR == null) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("NRH lcl.gp.2: n=");
                stringBuilder.append(str);
                LogRelease.e(str2, stringBuilder.toString());
                return definePackage(str, "Unknown", "0.0", "Unknown", "Unknown", "0.0", "Unknown", null);
            }
        }
        return packageR;
    }

    public String findLibrary(String str) {
        try {
            return (String) this.d.invoke(this.a, new Object[]{str});
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            return super.findLibrary(str);
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            return super.findLibrary(str);
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
            return super.findLibrary(str);
        }
    }

    protected URL findResource(String str) {
        try {
            return (URL) this.b.invoke(this.a, new Object[]{str});
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            return super.findResource(str);
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            return super.findResource(str);
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
            return super.findResource(str);
        }
    }

    protected Enumeration<URL> findResources(String str) {
        try {
            return (Enumeration) this.c.invoke(this.a, new Object[]{str});
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            return super.findResources(str);
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            return super.findResources(str);
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
            return super.findResources(str);
        }
    }

    protected Class<?> loadClass(String str, boolean z) throws ClassNotFoundException {
        Class h = PMF.h(str, z);
        if (h != null) {
            return h;
        }
        try {
            h = this.a.loadClass(str);
            if (LogDebug.a && RePlugin.getConfig().i()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("loadClass: load other class, cn=");
                stringBuilder.append(str);
                PluginServiceManager.a("RePluginClassLoader", stringBuilder.toString());
            }
            return h;
        } catch (Throwable unused) {
            return super.loadClass(str, z);
        }
    }

    public RePluginClassLoader(ClassLoader classLoader, ClassLoader classLoader2) {
        String str = "";
        super(str, str, classLoader);
        this.a = classLoader2;
        b(classLoader2);
        d(classLoader2);
    }

    protected Class<?> findClass(String str) throws ClassNotFoundException {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NRH lcl.fc: c=");
        stringBuilder.append(str);
        LogRelease.e("ws001", stringBuilder.toString());
        return super.findClass(str);
    }

    public ClassLoader c() {
        return this.a;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(RePluginClassLoader.class.getName());
        stringBuilder.append("[mBase=");
        stringBuilder.append(this.a.toString());
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}