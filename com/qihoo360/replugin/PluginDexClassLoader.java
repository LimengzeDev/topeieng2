package com.qihoo360.replugin;

import android.os.Build.VERSION;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.alibaba.android.arouter.facade.Postcard;
import com.qihoo360.loader2.PluginManager;
import com.qihoo360.replugin.component.provider.PluginProviderHelper;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.model.PluginInfo;
import com.qihoo360.replugin.utils.CloseableUtils;
import com.qihoo360.replugin.utils.FileUtils;
import com.qihoo360.replugin.utils.ReflectUtils;
import dalvik.system.DexClassLoader;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public class PluginDexClassLoader extends DexClassLoader {
    private static Method c;
    private final ClassLoader a;
    private String b;

    private void e(PluginInfo pluginInfo, String str, ClassLoader classLoader) {
        String str2 = "pathList";
        String str3 = "dexElements";
        if (VERSION.SDK_INT < 21) {
            try {
                List c = c(pluginInfo, str);
                if (c != null && c.size() > 0) {
                    String str4;
                    LinkedList linkedList = new LinkedList();
                    Class cls = Class.forName("dalvik.system.BaseDexClassLoader");
                    Object f = ReflectUtils.f(cls, this, str2);
                    linkedList.add((Object[]) ReflectUtils.f(f.getClass(), f, str3));
                    String absolutePath = pluginInfo.getExtraOdexDir().getAbsolutePath();
                    Iterator it = c.iterator();
                    while (true) {
                        str4 = "PluginDexClassLoader";
                        if (!it.hasNext()) {
                            break;
                        }
                        File file = (File) it.next();
                        if (LogDebug.a && RePlugin.getConfig().i()) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("dex file:");
                            stringBuilder.append(file.getName());
                            PluginServiceManager.a(str4, stringBuilder.toString());
                        }
                        Object f2 = ReflectUtils.f(cls, new DexClassLoader(file.getAbsolutePath(), absolutePath, absolutePath, classLoader), str2);
                        linkedList.add((Object[]) ReflectUtils.f(f2.getClass(), f2, str3));
                    }
                    ReflectUtils.l(f.getClass(), f, str3, a(linkedList));
                    FileUtils.l(pluginInfo.getExtraDexDir());
                    if (LogDebug.a && RePlugin.getConfig().i()) {
                        int length = Array.getLength(ReflectUtils.f(f.getClass(), f, str3));
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("dexElements length:");
                        stringBuilder2.append(length);
                        PluginServiceManager.a(str4, stringBuilder2.toString());
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private static List<File> g(PluginInfo pluginInfo, ZipFile zipFile) {
        LinkedList linkedList = new LinkedList();
        Enumeration entries = zipFile.entries();
        String str = null;
        while (entries.hasMoreElements()) {
            ZipEntry zipEntry = (ZipEntry) entries.nextElement();
            String name = zipEntry.getName();
            if (!name.contains("../")) {
                try {
                    if (name.contains(".dex") && !name.equals("classes.dex")) {
                        if (str == null) {
                            str = pluginInfo.getExtraDexDir().getAbsolutePath();
                        }
                        File postcard = new Postcard(str, name);
                        b(zipFile, zipEntry, postcard);
                        linkedList.add(postcard);
                        if (LogDebug.a && RePlugin.getConfig().i()) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("dex path:");
                            stringBuilder.append(postcard.getAbsolutePath());
                            PluginServiceManager.a("PluginDexClassLoader", stringBuilder.toString());
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return linkedList;
    }

    protected Class<?> loadClass(String str, boolean z) throws ClassNotFoundException {
        String str2 = "PluginDexClassLoader";
        StringBuilder stringBuilder;
        ClassNotFoundException e;
        try {
            Class loadClass = super.loadClass(str, z);
            if (loadClass != null) {
                if (LogDebug.a && RePlugin.getConfig().i()) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("loadClass: load plugin class, cn=");
                    stringBuilder.append(str);
                    PluginServiceManager.a(str2, stringBuilder.toString());
                }
                return loadClass;
            }
            e = null;
            if (RePlugin.getConfig().j()) {
                try {
                    return f(str, z);
                } catch (ClassNotFoundException e2) {
                    e = e2;
                }
            }
            if (e == null) {
                return null;
            }
            throw e;
        } catch (ClassNotFoundException e3) {
            e = e3;
            String str3 = ", pluginName=";
            if (PluginDexClassLoaderPatch.c(str)) {
                try {
                    str = f(str, z);
                    return str;
                } catch (ClassNotFoundException e4) {
                    e = e4;
                    if (LogDebug.a) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("loadClass ClassNotFoundException, from HostClassLoader&&PluginClassLoader, cn=");
                        stringBuilder.append(str);
                        stringBuilder.append(str3);
                        stringBuilder.append(this.b);
                        PluginProviderHelper.c(str2, stringBuilder.toString());
                    }
                }
            } else if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("loadClass ClassNotFoundException, from PluginClassLoader, cn=");
                stringBuilder.append(str);
                stringBuilder.append(str3);
                stringBuilder.append(this.b);
                PluginProviderHelper.c(str2, stringBuilder.toString());
            }
        }
    }

    public PluginDexClassLoader(PluginInfo pluginInfo, String str, String str2, String str3, ClassLoader classLoader) {
        super(str, str2, str3, classLoader);
        this.b = pluginInfo.getName();
        e(pluginInfo, str, classLoader);
        ClassLoader a = RePluginInternal.a();
        if (PluginManager.c() && (a instanceof RePluginClassLoader)) {
            this.a = ((RePluginClassLoader) a).c();
        } else {
            this.a = a;
        }
        d(this.a);
    }

    private Object a(List<Object[]> list) {
        Iterator it = list.iterator();
        Object obj = null;
        int i = 0;
        while (it.hasNext()) {
            Object obj2 = (Object[]) it.next();
            if (obj == null) {
                obj = obj2;
            }
            i += obj2.length;
        }
        Object[] objArr = (Object[]) Array.newInstance(obj.getClass().getComponentType(), i);
        int i2 = 0;
        for (Object[] objArr2 : list) {
            System.arraycopy(objArr2, 0, objArr, i2, objArr2.length);
            i2 += objArr2.length;
        }
        return objArr;
    }

    private static void b(ZipFile zipFile, ZipEntry zipEntry, File file) throws IOException {
        Throwable th;
        Closeable inputStream;
        try {
            inputStream = zipFile.getInputStream(zipEntry);
            try {
                FileUtils.g(inputStream, file);
                if (LogDebug.a && RePlugin.getConfig().i()) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("extractFile(): Success! fn=");
                    stringBuilder.append(file.getName());
                    PluginServiceManager.a("PluginDexClassLoader", stringBuilder.toString());
                }
                CloseableUtils.b(inputStream);
            } catch (Throwable th2) {
                th = th2;
                CloseableUtils.b(inputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
            CloseableUtils.b(inputStream);
            throw th;
        }
    }

    private List<File> c(PluginInfo pluginInfo, String str) {
        List<File> g;
        Exception e;
        Throwable th;
        ZipFile zipFile = null;
        if (pluginInfo != null) {
            ZipFile uniqueKeyTreeMap;
            try {
                uniqueKeyTreeMap = new UniqueKeyTreeMap(str);
                try {
                    g = g(pluginInfo, uniqueKeyTreeMap);
                    zipFile = uniqueKeyTreeMap;
                } catch (Exception e2) {
                    e = e2;
                    try {
                        e.printStackTrace();
                        CloseableUtils.c(uniqueKeyTreeMap);
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        zipFile = uniqueKeyTreeMap;
                        CloseableUtils.c(zipFile);
                        throw th;
                    }
                }
            } catch (Exception e3) {
                e = e3;
                uniqueKeyTreeMap = null;
                e.printStackTrace();
                CloseableUtils.c(uniqueKeyTreeMap);
                return null;
            } catch (Throwable th3) {
                th = th3;
                CloseableUtils.c(zipFile);
                throw th;
            }
        }
        g = null;
        CloseableUtils.c(zipFile);
        return g;
    }

    private Class<?> f(String str, boolean z) throws ClassNotFoundException {
        try {
            Class cls = (Class) c.invoke(this.a, new Object[]{str, Boolean.valueOf(z)});
            if (LogDebug.a && RePlugin.getConfig().i()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("loadClass: load host class, cn=");
                stringBuilder.append(str);
                stringBuilder.append(", cz=");
                stringBuilder.append(cls);
                LogDebug.h("PluginDexClassLoader", stringBuilder.toString());
            }
            return cls;
        } catch (IllegalAccessException e) {
            throw new ClassNotFoundException("Calling the loadClass method failed (IllegalAccessException)", e);
        } catch (InvocationTargetException e2) {
            throw new ClassNotFoundException("Calling the loadClass method failed (InvocationTargetException)", e2);
        }
    }

    private static void d(ClassLoader classLoader) {
        Class cls = classLoader.getClass();
        if (c == null) {
            String str = "loadClass";
            Method d = ReflectUtils.d(cls, str, String.class, Boolean.TYPE);
            c = d;
            if (d == null) {
                throw new UniqueKeyTreeMap(str);
            }
        }
    }
}