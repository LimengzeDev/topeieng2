package com.qihoo360.loader2;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.res.Resources;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.i.IModule;
import com.qihoo360.i.IPlugin;
import com.qihoo360.loader.utils.ProcessLocker;
import com.qihoo360.mobilesafe.api.Tasks;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.component.ComponentList;
import com.qihoo360.replugin.component.app.PluginApplicationClient;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.helper.LogRelease;
import com.qihoo360.replugin.model.PluginInfo;
import com.qihoo360.replugin.packages.PluginManagerProxy;
import com.qihoo360.replugin.utils.AssetsUtils;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

class Plugin {
    static final HashMap<String, String> l = new HashMap();
    static final HashMap<String, String> m = new HashMap();
    static final HashMap<String, WeakReference<ClassLoader>> n = new HashMap();
    static final HashMap<String, WeakReference<Resources>> o = new HashMap();
    static final HashMap<String, WeakReference<PackageInfo>> p = new HashMap();
    static final HashMap<String, WeakReference<ComponentList>> q = new HashMap();
    static volatile ArrayList<String> r;
    PluginInfo a;
    private final Object b = new Object();
    private final ConditionVariable c = new ConditionVariable();
    boolean d;
    Context e;
    ClassLoader f;
    PluginCommImpl g;
    volatile boolean h;
    Loader i;
    final Handler j = new Handler(Looper.getMainLooper());
    volatile PluginApplicationClient k;

    private static class UpdateInfoTask implements Runnable {
        PluginInfo a;

        UpdateInfoTask(PluginInfo pluginInfo) {
            this.a = pluginInfo;
        }

        public void run() {
            try {
                PluginProcessMain.t().updatePluginInfo(this.a);
            } catch (Throwable th) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("ph u p i: ");
                stringBuilder.append(th.getMessage());
                LogRelease.c("ws001", stringBuilder.toString(), th);
            }
        }
    }

    /* JADX WARNING: Missing block: B:17:0x0069, code:
            return false;
     */
    /* JADX WARNING: Missing block: B:23:0x008c, code:
            return r0;
     */
    /* JADX WARNING: Missing block: B:29:0x00af, code:
            return r0;
     */
    /* JADX WARNING: Missing block: B:35:0x00d2, code:
            return r0;
     */
    /* JADX WARNING: Missing block: B:40:0x00f3, code:
            return r0;
     */
    /* JADX WARNING: Missing block: B:44:0x00ff, code:
            if (com.qihoo360.replugin.RePlugin.getConfig().i() == false) goto L_0x01d2;
     */
    /* JADX WARNING: Missing block: B:45:0x0101, code:
            r1 = new java.lang.StringBuilder();
            r1.append("");
            r1.append("--- plugin: ");
            r1.append(r7.a.getName());
            r1.append(" ---\n");
            r0 = r1.toString();
            r1 = new java.lang.StringBuilder();
            r1.append(r0);
            r1.append("load=");
            r1.append(r8);
            r1.append("\n");
            r0 = r1.toString();
            r1 = java.lang.Thread.currentThread().getStackTrace();
            r2 = r1.length;
            r3 = 0;
     */
    /* JADX WARNING: Missing block: B:46:0x0145, code:
            if (r3 >= r2) goto L_0x01c2;
     */
    /* JADX WARNING: Missing block: B:47:0x0147, code:
            r4 = r1[r3];
     */
    /* JADX WARNING: Missing block: B:48:0x014d, code:
            if (r4.isNativeMethod() == false) goto L_0x0150;
     */
    /* JADX WARNING: Missing block: B:50:0x0150, code:
            r5 = r4.getClassName();
            r6 = r4.getMethodName();
            r12 = r4.getFileName();
            r4 = r4.getLineNumber();
     */
    /* JADX WARNING: Missing block: B:51:0x0162, code:
            if (com.qihoo360.replugin.helper.LogDebug.a == false) goto L_0x0193;
     */
    /* JADX WARNING: Missing block: B:52:0x0164, code:
            r14 = new java.lang.StringBuilder();
            r14.append(r5);
            r14.append(com.alibaba.android.arouter.utils.Consts.DOT);
            r14.append(r6);
            r14.append("(");
            r14.append(r12);
            r14.append(":");
            r14.append(r4);
            r14.append(")");
            com.qihoo360.replugin.helper.LogDebug.e("ws001", r14.toString());
     */
    /* JADX WARNING: Missing block: B:53:0x0193, code:
            r13 = new java.lang.StringBuilder();
            r13.append(r0);
            r13.append(r5);
            r13.append(com.alibaba.android.arouter.utils.Consts.DOT);
            r13.append(r6);
            r13.append("(");
            r13.append(r12);
            r13.append(":");
            r13.append(r4);
            r13.append(")\n");
            r0 = r13.toString();
     */
    /* JADX WARNING: Missing block: B:54:0x01bf, code:
            r3 = r3 + 1;
     */
    /* JADX WARNING: Missing block: B:56:0x01c4, code:
            if (r != null) goto L_0x01cd;
     */
    /* JADX WARNING: Missing block: B:57:0x01c6, code:
            r = new java.util.ArrayList();
     */
    /* JADX WARNING: Missing block: B:58:0x01cd, code:
            r.add(r0);
     */
    /* JADX WARNING: Missing block: B:59:0x01d2, code:
            if (r22 == false) goto L_0x01db;
     */
    /* JADX WARNING: Missing block: B:61:0x01d8, code:
            if (m(r21) == false) goto L_0x01db;
     */
    /* JADX WARNING: Missing block: B:62:0x01da, code:
            return true;
     */
    /* JADX WARNING: Missing block: B:63:0x01db, code:
            r12 = r7.e;
            r13 = r7.f;
            r14 = r7.g;
            r0 = "try1";
            r15 = java.lang.String.format("plugin_v3_%s.lock", new java.lang.Object[]{r7.a.getApkFile().getName()});
            r6 = new com.qihoo360.loader.utils.ProcessLocker(r12, r15);
            r16 = com.qihoo360.replugin.helper.LogDebug.a;
     */
    /* JADX WARNING: Missing block: B:64:0x01ff, code:
            if (r16 == false) goto L_0x0226;
     */
    /* JADX WARNING: Missing block: B:65:0x0201, code:
            r2 = new java.lang.StringBuilder();
            r2.append("loadLocked(): Ready to lock! logtag = ");
            r2.append(r0);
            r2.append("; pn = ");
            r2.append(r7.a.getName());
            com.qihoo360.replugin.helper.LogDebug.e("ws001", r2.toString());
     */
    /* JADX WARNING: Missing block: B:67:0x022e, code:
            if (r6.b(5000, 10) != false) goto L_0x0247;
     */
    /* JADX WARNING: Missing block: B:68:0x0230, code:
            r2 = new java.lang.StringBuilder();
            r2.append(r0);
            r2.append(": failed to lock: can't wait plugin ready");
            com.qihoo360.replugin.helper.LogRelease.e("ws001", r2.toString());
     */
    /* JADX WARNING: Missing block: B:69:0x0247, code:
            r17 = java.lang.System.currentTimeMillis();
            r19 = r6;
            r1 = h(r0, r12, r13, r14, r21);
     */
    /* JADX WARNING: Missing block: B:70:0x025d, code:
            if (r16 == false) goto L_0x02a6;
     */
    /* JADX WARNING: Missing block: B:71:0x025f, code:
            r3 = new java.lang.StringBuilder();
            r3.append("load ");
            r3.append(r7.a.getPath());
            r3.append(" ");
            r3.append(hashCode());
            r3.append(" c=");
            r3.append(r8);
            r3.append(" rc=");
            r3.append(r1);
            r3.append(" delta=");
            r3.append(java.lang.System.currentTimeMillis() - r17);
            com.qihoo360.replugin.helper.LogDebug.e("ws001", r3.toString());
     */
    /* JADX WARNING: Missing block: B:72:0x02a6, code:
            r19.c();
     */
    /* JADX WARNING: Missing block: B:73:0x02a9, code:
            if (r16 == false) goto L_0x02d0;
     */
    /* JADX WARNING: Missing block: B:74:0x02ab, code:
            r3 = new java.lang.StringBuilder();
            r3.append("loadLocked(): Unlock! logtag = ");
            r3.append(r0);
            r3.append("; pn = ");
            r3.append(r7.a.getName());
            com.qihoo360.replugin.helper.LogDebug.e("ws001", r3.toString());
     */
    /* JADX WARNING: Missing block: B:75:0x02d0, code:
            if (r1 != false) goto L_0x02e9;
     */
    /* JADX WARNING: Missing block: B:76:0x02d2, code:
            r3 = new java.lang.StringBuilder();
            r3.append(r0);
            r3.append(": loading fail1");
            com.qihoo360.replugin.helper.LogRelease.b("ws001", r3.toString());
     */
    /* JADX WARNING: Missing block: B:78:0x02ea, code:
            if (r1 == false) goto L_0x034c;
     */
    /* JADX WARNING: Missing block: B:79:0x02ec, code:
            if (r16 == false) goto L_0x0325;
     */
    /* JADX WARNING: Missing block: B:81:0x02f6, code:
            if (com.qihoo360.replugin.RePlugin.getConfig().i() == false) goto L_0x0325;
     */
    /* JADX WARNING: Missing block: B:82:0x02f8, code:
            if (r8 == 2) goto L_0x02fc;
     */
    /* JADX WARNING: Missing block: B:83:0x02fa, code:
            if (r8 != 3) goto L_0x0325;
     */
    /* JADX WARNING: Missing block: B:84:0x02fc, code:
            com.qihoo360.replugin.helper.LogDebug.g(r7.a, r8);
            r1 = new java.lang.StringBuilder();
            r1.append("act=, loadLocked, flag=, End-1, pn=, ");
            r1.append(r7.a.getName());
            r1.append(", type=, ");
            r1.append(r8);
            com.qihoo360.replugin.helper.LogDebug.f("RePlugin", r1.toString());
     */
    /* JADX WARNING: Missing block: B:86:?, code:
            com.qihoo360.loader2.PluginManager.a(r7.a.getName());
     */
    /* JADX WARNING: Missing block: B:87:0x032f, code:
            r0 = move-exception;
     */
    /* JADX WARNING: Missing block: B:88:0x0330, code:
            r2 = new java.lang.StringBuilder();
            r2.append("p.u.1: ");
            r2.append(r0.getMessage());
            com.qihoo360.replugin.helper.LogRelease.c("ws001", r2.toString(), r0);
     */
    /* JADX WARNING: Missing block: B:90:0x034c, code:
            r5 = "try2";
            r4 = new com.qihoo360.loader.utils.ProcessLocker(r12, r15);
     */
    /* JADX WARNING: Missing block: B:91:0x035a, code:
            if (r4.b(5000, 10) != false) goto L_0x0373;
     */
    /* JADX WARNING: Missing block: B:92:0x035c, code:
            r1 = new java.lang.StringBuilder();
            r1.append(r5);
            r1.append(": failed to lock: can't wait plugin ready");
            com.qihoo360.replugin.helper.LogRelease.e("ws001", r1.toString());
     */
    /* JADX WARNING: Missing block: B:93:0x0373, code:
            r0 = r7.a.getDexFile();
     */
    /* JADX WARNING: Missing block: B:94:0x037d, code:
            if (r0.exists() == false) goto L_0x03a2;
     */
    /* JADX WARNING: Missing block: B:95:0x037f, code:
            if (r16 == false) goto L_0x039f;
     */
    /* JADX WARNING: Missing block: B:96:0x0381, code:
            r2 = new java.lang.StringBuilder();
            r2.append(r5);
            r2.append(": delete exist odex=");
            r2.append(r0.getAbsolutePath());
            com.qihoo360.mobilesafe.svcmanager.PluginServiceManager.a("ws001", r2.toString());
     */
    /* JADX WARNING: Missing block: B:97:0x039f, code:
            r0.delete();
     */
    /* JADX WARNING: Missing block: B:99:0x03a6, code:
            if (android.os.Build.VERSION.SDK_INT >= 21) goto L_0x03bb;
     */
    /* JADX WARNING: Missing block: B:101:?, code:
            com.qihoo360.replugin.utils.FileUtils.l(r7.a.getExtraOdexDir());
     */
    /* JADX WARNING: Missing block: B:102:0x03b2, code:
            r0 = move-exception;
     */
    /* JADX WARNING: Missing block: B:103:0x03b3, code:
            r0.printStackTrace();
     */
    /* JADX WARNING: Missing block: B:104:0x03b7, code:
            r0 = move-exception;
     */
    /* JADX WARNING: Missing block: B:105:0x03b8, code:
            r0.printStackTrace();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean o(int i, boolean z) {
        StringBuilder stringBuilder;
        boolean o;
        StringBuilder stringBuilder2;
        int i2 = i;
        int c = PluginStatusController.c(this.a.getName(), this.a.getVersion());
        if (c < 0) {
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("loadLocked(): Disable in=");
                stringBuilder.append(this.a.getName());
                stringBuilder.append(":");
                stringBuilder.append(this.a.getVersion());
                stringBuilder.append("; st=");
                stringBuilder.append(c);
                PluginServiceManager.a("ws001", stringBuilder.toString());
            }
            return false;
        }
        synchronized (this.b) {
            if (this.h) {
                Loader loader = this.i;
                if (loader == null) {
                    if (LogDebug.a) {
                        LogDebug.e("ws000", "loadLocked(): Initialized but mLoader is Null");
                    }
                } else if (i2 == 0) {
                    o = loader.o();
                    if (LogDebug.a) {
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("loadLocked(): Initialized, pkginfo loaded = ");
                        stringBuilder2.append(o);
                        LogDebug.e("ws000", stringBuilder2.toString());
                    }
                } else if (i2 == 1) {
                    o = loader.p();
                    if (LogDebug.a) {
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("loadLocked(): Initialized, resource loaded = ");
                        stringBuilder2.append(o);
                        LogDebug.e("ws000", stringBuilder2.toString());
                    }
                } else if (i2 == 2) {
                    o = loader.n();
                    if (LogDebug.a) {
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("loadLocked(): Initialized, dex loaded = ");
                        stringBuilder2.append(o);
                        LogDebug.e("ws000", stringBuilder2.toString());
                    }
                } else {
                    o = loader.m();
                    if (LogDebug.a) {
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("loadLocked(): Initialized, is loaded = ");
                        stringBuilder2.append(o);
                        LogDebug.e("ws000", stringBuilder2.toString());
                    }
                }
            } else {
                this.h = true;
            }
        }
        return true;
        long currentTimeMillis = System.currentTimeMillis();
        ProcessLocker processLocker = r4;
        String str = r5;
        o = y(r5, r12, r13, r14, i);
        boolean z2 = LogDebug.a;
        if (z2) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("load2 ");
            stringBuilder2.append(this.a.getPath());
            stringBuilder2.append(" ");
            stringBuilder2.append(hashCode());
            stringBuilder2.append(" c=");
            stringBuilder2.append(i2);
            stringBuilder2.append(" rc=");
            stringBuilder2.append(o);
            stringBuilder2.append(" delta=");
            stringBuilder2.append(System.currentTimeMillis() - currentTimeMillis);
            LogDebug.e("ws001", stringBuilder2.toString());
        }
        processLocker.c();
        StringBuilder stringBuilder3;
        if (o) {
            if (z2 && RePlugin.getConfig().i() && (i2 == 2 || i2 == 3)) {
                LogDebug.g(this.a, i2);
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append("act=, loadLocked, flag=, End-2, pn=, ");
                stringBuilder3.append(this.a.getName());
                stringBuilder3.append(", type=, ");
                stringBuilder3.append(i2);
                LogDebug.f("RePlugin", stringBuilder3.toString());
            }
            try {
                PluginManager.a(this.a.getName());
            } catch (Throwable th) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("p.u.2: ");
                stringBuilder.append(th.getMessage());
                LogRelease.c("ws001", stringBuilder.toString(), th);
            }
            return true;
        }
        stringBuilder3 = new StringBuilder();
        stringBuilder3.append(str);
        stringBuilder3.append(": loading fail2");
        LogRelease.b("ws001", stringBuilder3.toString());
        return false;
        return true;
    }

    private final boolean h(String str, Context context, ClassLoader classLoader, PluginCommImpl pluginCommImpl, int i) {
        str = " time=";
        String str2 = "nopn";
        if (this.i == null) {
            PluginInfo pluginInfo = null;
            File dexParentDir;
            if (this.a.getType() == 2) {
                File uniqueKeyTreeMap = new UniqueKeyTreeMap(this.a.getApkDir());
                dexParentDir = this.a.getDexParentDir();
                String name = this.a.getApkFile().getName();
                if (AssetsUtils.c(context, this.a, uniqueKeyTreeMap.getAbsolutePath(), name, dexParentDir.getAbsolutePath())) {
                    dexParentDir = new File(uniqueKeyTreeMap, name);
                    pluginInfo = (PluginInfo) this.a.clone();
                    pluginInfo.setPath(dexParentDir.getPath());
                    pluginInfo.setType(11);
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("p e b i p f ");
                    stringBuilder.append(this.a);
                    LogRelease.b("ws001", stringBuilder.toString());
                    return false;
                }
            } else if (this.a.getType() == 1 || this.a.getType() == 11) {
                try {
                    dexParentDir = this.a.getOldNativeLibsDir();
                    File nativeLibsDir = this.a.getNativeLibsDir();
                    if (dexParentDir.exists() && dexParentDir.listFiles() != null && dexParentDir.listFiles().length > 0 && (!nativeLibsDir.exists() || nativeLibsDir.listFiles() == null || nativeLibsDir.listFiles().length == 0)) {
                        PluginNativeLibsHelper.f(this.a.getPath(), nativeLibsDir);
                    }
                } catch (Exception unused) {
                    return false;
                }
            }
            if (pluginInfo != null) {
                this.a = pluginInfo;
            }
            Loader loader = new Loader(context, this.a.getName(), this.a.getPath(), this);
            this.i = loader;
            if (loader.q(classLoader, i)) {
                long currentTimeMillis;
                try {
                    currentTimeMillis = System.currentTimeMillis();
                    PluginManagerProxy.m(this.a.getName(), this.a.getPath(), this.a.getType(), true);
                    this.a.setIsUsed(true);
                    if (LogDebug.a) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("update ");
                        stringBuilder2.append(this.a.getName());
                        stringBuilder2.append(str);
                        stringBuilder2.append(System.currentTimeMillis() - currentTimeMillis);
                        Log.d(str2, stringBuilder2.toString());
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                currentTimeMillis = System.currentTimeMillis();
                if (i == 3 && !n(pluginCommImpl)) {
                    return false;
                }
                if (LogDebug.a) {
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("load entry for  ");
                    stringBuilder3.append(this.a.getName());
                    stringBuilder3.append(str);
                    stringBuilder3.append(System.currentTimeMillis() - currentTimeMillis);
                    Log.d(str2, stringBuilder3.toString());
                }
            } else {
                try {
                    PluginManagerProxy.l(this.a.getName(), this.a.getType(), this.a.getPath());
                } catch (RemoteException unused2) {
                }
                return false;
            }
        }
        if (i == 0) {
            return this.i.o();
        }
        if (i == 1) {
            return this.i.p();
        }
        return i == 2 ? this.i.n() : this.i.m();
    }

    static final void f(String str) {
        if (!TextUtils.isEmpty(str)) {
            WeakReference weakReference;
            StringBuilder stringBuilder;
            WeakReference weakReference2;
            HashMap hashMap = n;
            synchronized (hashMap) {
                weakReference = (WeakReference) hashMap.get(str);
                if (weakReference != null) {
                    ClassLoader classLoader = (ClassLoader) weakReference.get();
                    hashMap.remove(str);
                    if (LogDebug.a) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("clear Cached Dex ");
                        stringBuilder.append(str);
                        stringBuilder.append(" -> ");
                        stringBuilder.append(classLoader);
                        PluginServiceManager.a("ws001", stringBuilder.toString());
                    }
                }
            }
            HashMap hashMap2 = o;
            synchronized (hashMap2) {
                weakReference2 = (WeakReference) hashMap2.get(str);
                if (weakReference2 != null) {
                    Resources resources = (Resources) weakReference2.get();
                    hashMap2.remove(str);
                    if (LogDebug.a) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("clear Cached Resources ");
                        stringBuilder.append(str);
                        stringBuilder.append(" -> ");
                        stringBuilder.append(resources);
                        PluginServiceManager.a("ws001", stringBuilder.toString());
                    }
                }
            }
            hashMap = p;
            synchronized (hashMap) {
                weakReference = (WeakReference) hashMap.get(str);
                if (weakReference != null) {
                    PackageInfo packageInfo = (PackageInfo) weakReference.get();
                    hashMap.remove(str);
                    if (LogDebug.a) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("clear Cached packageInfo ");
                        stringBuilder.append(str);
                        stringBuilder.append(" -> ");
                        stringBuilder.append(packageInfo);
                        PluginServiceManager.a("ws001", stringBuilder.toString());
                    }
                }
            }
            hashMap2 = q;
            synchronized (hashMap2) {
                weakReference2 = (WeakReference) hashMap2.get(str);
                if (weakReference2 != null) {
                    ComponentList componentList = (ComponentList) weakReference2.get();
                    hashMap2.remove(str);
                    if (LogDebug.a) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("clear Cached componentList ");
                        stringBuilder.append(str);
                        stringBuilder.append(" -> ");
                        stringBuilder.append(componentList);
                        PluginServiceManager.a("ws001", stringBuilder.toString());
                    }
                }
            }
        }
    }

    private boolean m(int i) {
        String t;
        PackageInfo u;
        ComponentList s;
        Loader loader;
        String str = "ws000";
        if (i == 0) {
            t = t(this.a.getName());
            u = u(t);
            s = s(t);
            if (!(u == null || s == null)) {
                loader = new Loader(this.e, this.a.getName(), null, this);
                this.i = loader;
                loader.e = u;
                loader.i = s;
                if (LogDebug.a) {
                    LogDebug.e(str, "loadLocked(): Cached, pkgInfo loaded");
                }
                return true;
            }
        }
        if (i == 1) {
            t = t(this.a.getName());
            Resources v = v(t);
            PackageInfo u2 = u(t);
            s = s(t);
            if (!(v == null || u2 == null || s == null)) {
                loader = new Loader(this.e, this.a.getName(), null, this);
                this.i = loader;
                loader.f = v;
                loader.e = u2;
                loader.i = s;
                if (LogDebug.a) {
                    LogDebug.e(str, "loadLocked(): Cached, resource loaded");
                }
                return true;
            }
        }
        if (i == 2) {
            String t2 = t(this.a.getName());
            Resources v2 = v(t2);
            u = u(t2);
            ComponentList s2 = s(t2);
            ClassLoader r = r(t2);
            if (!(v2 == null || u == null || s2 == null || r == null)) {
                Loader loader2 = new Loader(this.e, this.a.getName(), null, this);
                this.i = loader2;
                loader2.f = v2;
                loader2.e = u;
                loader2.i = s2;
                loader2.h = r;
                if (LogDebug.a) {
                    LogDebug.e(str, "loadLocked(): Cached, dex loaded");
                }
                return true;
            }
        }
        return false;
    }

    private synchronized void e() {
        if (this.d) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("p.cal dm ");
            stringBuilder.append(this.a.getName());
            LogRelease.b("ws001", stringBuilder.toString());
        } else if (this.k != null) {
            this.c.open();
            return;
        } else {
            String name = this.a.getName();
            Loader loader = this.i;
            this.k = PluginApplicationClient.g(name, loader.h, loader.i, loader.d.a);
            if (this.k != null) {
                this.k.a(this.i.g);
                this.k.c();
            }
        }
        this.c.open();
    }

    private boolean n(PluginCommImpl pluginCommImpl) {
        String str = "ws001";
        StringBuilder stringBuilder;
        if (this.d) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("p.lel dm ");
            stringBuilder.append(this.a.getName());
            LogRelease.e(str, stringBuilder.toString());
            this.i.l = new IPlugin(this) {
                public IModule query(Class<? extends IModule> cls) {
                    return null;
                }
            };
        } else {
            if (LogDebug.a) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Plugin.loadEntryLocked(): Load entry, info=");
                stringBuilder2.append(this.a);
                PluginServiceManager.a(str, stringBuilder2.toString());
            }
            if (this.i.s()) {
                if (!this.i.l(pluginCommImpl)) {
                    return false;
                }
            } else if (this.i.r(false)) {
                if (!this.i.k(pluginCommImpl)) {
                    return false;
                }
            } else if (!this.i.t()) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("p.lel f ");
                stringBuilder.append(this.a.getName());
                LogRelease.b(str, stringBuilder.toString());
                return false;
            } else if (!this.i.l(pluginCommImpl)) {
                return false;
            }
        }
        return true;
    }

    static final ClassLoader r(String str) {
        ClassLoader classLoader = null;
        if (!TextUtils.isEmpty(str)) {
            HashMap hashMap = n;
            synchronized (hashMap) {
                WeakReference weakReference = (WeakReference) hashMap.get(str);
                if (weakReference != null) {
                    classLoader = (ClassLoader) weakReference.get();
                    if (classLoader == null) {
                        hashMap.remove(str);
                    }
                    if (LogDebug.a) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("cached Dex ");
                        stringBuilder.append(str);
                        stringBuilder.append(" -> ");
                        stringBuilder.append(classLoader);
                        PluginServiceManager.a("ws001", stringBuilder.toString());
                    }
                }
            }
        }
        return classLoader;
    }

    static final ComponentList s(String str) {
        ComponentList componentList = null;
        if (!TextUtils.isEmpty(str)) {
            HashMap hashMap = q;
            synchronized (hashMap) {
                WeakReference weakReference = (WeakReference) hashMap.get(str);
                if (weakReference != null) {
                    componentList = (ComponentList) weakReference.get();
                    if (componentList == null) {
                        hashMap.remove(str);
                    }
                    if (LogDebug.a) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("cached componentList ");
                        stringBuilder.append(str);
                        stringBuilder.append(" -> ");
                        stringBuilder.append(componentList);
                        PluginServiceManager.a("ws001", stringBuilder.toString());
                    }
                }
            }
        }
        return componentList;
    }

    static final PackageInfo u(String str) {
        PackageInfo packageInfo = null;
        if (!TextUtils.isEmpty(str)) {
            HashMap hashMap = p;
            synchronized (hashMap) {
                WeakReference weakReference = (WeakReference) hashMap.get(str);
                if (weakReference != null) {
                    packageInfo = (PackageInfo) weakReference.get();
                    if (packageInfo == null) {
                        hashMap.remove(str);
                    }
                    if (LogDebug.a) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("cached packageInfo ");
                        stringBuilder.append(str);
                        stringBuilder.append(" -> ");
                        stringBuilder.append(packageInfo);
                        PluginServiceManager.a("ws001", stringBuilder.toString());
                    }
                }
            }
        }
        return packageInfo;
    }

    static final Resources v(String str) {
        Resources resources = null;
        if (!TextUtils.isEmpty(str)) {
            HashMap hashMap = o;
            synchronized (hashMap) {
                WeakReference weakReference = (WeakReference) hashMap.get(str);
                if (weakReference != null) {
                    resources = (Resources) weakReference.get();
                    if (resources == null) {
                        hashMap.remove(str);
                    }
                    if (LogDebug.a) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("cached Resources ");
                        stringBuilder.append(str);
                        stringBuilder.append(" -> ");
                        stringBuilder.append(resources);
                        PluginServiceManager.a("ws001", stringBuilder.toString());
                    }
                }
            }
        }
        return resources;
    }

    final boolean l(int i, boolean z) {
        PluginInfo pluginInfo = this.a;
        z = o(i, z);
        if (i == 3 && z) {
            d();
        }
        if (z) {
            PluginInfo pluginInfo2 = this.a;
            if (pluginInfo2 != pluginInfo) {
                Tasks.c(new UpdateInfoTask((PluginInfo) pluginInfo2.clone()));
            }
        }
        return z;
    }

    private Plugin(PluginInfo pluginInfo) {
        this.a = pluginInfo;
    }

    private void d() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            e();
            return;
        }
        this.j.postAtFrontOfQueue(/* anonymous class already generated */);
        if (!this.c.block(3000)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("p.cal timeout ");
            stringBuilder.append(this.a.getName());
            LogRelease.b("ws001", stringBuilder.toString());
        }
    }

    static final String t(String str) {
        String str2;
        HashMap hashMap = m;
        synchronized (hashMap) {
            str2 = (String) hashMap.get(str);
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("cached filename: ");
                stringBuilder.append(str);
                stringBuilder.append(" -> ");
                stringBuilder.append(str2);
                PluginServiceManager.a("ws001", stringBuilder.toString());
            }
        }
        return str2;
    }

    static final String w(String str) {
        String str2;
        HashMap hashMap = l;
        synchronized (hashMap) {
            str2 = (String) hashMap.get(str);
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("cached pluginName: ");
                stringBuilder.append(str);
                stringBuilder.append(" -> ");
                stringBuilder.append(str2);
                PluginServiceManager.a("ws001", stringBuilder.toString());
            }
        }
        return str2;
    }

    final void x(PluginInfo pluginInfo) {
        boolean z;
        if (this.a.canReplaceForPn(pluginInfo)) {
            this.a = pluginInfo;
            z = true;
        } else {
            z = false;
        }
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("replace plugin info: info=");
            stringBuilder.append(pluginInfo);
            stringBuilder.append(" rc=");
            stringBuilder.append(z);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
    }

    final void b(Context context, ClassLoader classLoader, PluginCommImpl pluginCommImpl) {
        this.e = context;
        this.f = classLoader;
        this.g = pluginCommImpl;
    }

    public String toString() {
        if (!LogDebug.a) {
            return super.toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" {info=");
        stringBuilder.append(this.a);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    static final Plugin g(Context context, Plugin plugin, ClassLoader classLoader, PluginCommImpl pluginCommImpl) {
        if (plugin == null) {
            return null;
        }
        plugin = c(plugin.a);
        plugin.b(context, classLoader, pluginCommImpl);
        return plugin;
    }

    private boolean y(String str, Context context, ClassLoader classLoader, PluginCommImpl pluginCommImpl, int i) {
        this.i = null;
        return h(str, context, classLoader, pluginCommImpl, i);
    }

    final ClassLoader i() {
        Loader loader = this.i;
        return loader == null ? null : loader.h;
    }

    final boolean k() {
        Loader loader = this.i;
        return loader == null ? false : loader.m();
    }

    final IBinder p(String str) {
        try {
            return this.i.n.a.query(str);
        } catch (Throwable th) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("q.b.e.m");
            stringBuilder.append(th.getMessage());
            LogRelease.c("ws001", stringBuilder.toString(), th);
            return null;
        }
    }

    static final Plugin c(PluginInfo pluginInfo) {
        return new Plugin(pluginInfo);
    }

    final boolean j() {
        return this.h;
    }

    final IModule q(Class<? extends IModule> cls) {
        return this.i.l.query(cls);
    }
}