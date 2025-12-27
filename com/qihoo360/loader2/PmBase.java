package com.qihoo360.loader2;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.alibaba.android.arouter.facade.Postcard;
import com.qihoo360.i.IModule;
import com.qihoo360.i.IPluginManager;
import com.qihoo360.mobilesafe.api.Tasks;
import com.qihoo360.replugin.IHostBinderFetcher;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.RePluginInternal;
import com.qihoo360.replugin.base.IPC;
import com.qihoo360.replugin.component.activity.DynamicClassProxyActivity;
import com.qihoo360.replugin.component.dummy.DummyActivity;
import com.qihoo360.replugin.component.dummy.DummyProvider;
import com.qihoo360.replugin.component.dummy.DummyService;
import com.qihoo360.replugin.component.process.PluginProcessHost;
import com.qihoo360.replugin.component.service.server.PluginPitService;
import com.qihoo360.replugin.helper.HostConfigHelper;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.helper.LogRelease;
import com.qihoo360.replugin.model.PluginInfo;
import com.qihoo360.replugin.packages.PluginManagerProxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

class PmBase {
    private static final byte[] t = new byte[0];
    private final Context a;
    private final HashSet<String> b;
    private final HashSet<String> c;
    private final HashSet<String> d;
    private final HashMap<String, HashMap<String, IModule>> e = new HashMap();
    private ClassLoader f;
    private final Map<String, Plugin> g = new ConcurrentHashMap();
    private final HashMap<String, IHostBinderFetcher> h = new HashMap();
    private final HashMap<String, DynamicClass> i = new HashMap();
    private String j;
    private Plugin k;
    long l;
    private boolean m;
    PxAll n;
    private PmHostSvc o;
    PluginProcessPer p;
    PluginCommImpl q;
    PluginLibraryInternalProxy r;
    private BroadcastReceiver s = new PluginLibraryInternalProxy(this);

    /* renamed from: com.qihoo360.loader2.PmBase$4 */
    class AnonymousClass4 implements Runnable {
        final /* synthetic */ Context a;

        AnonymousClass4(PmBase pmBase, Context context) {
            this.a = context;
        }

        public void run() {
            IPC.sendLocalBroadcast2All(this.a, new UniqueKeyTreeMap("com.qihoo360.replugin.load_large_plugin.dismiss_dlg"));
        }
    }

    private static class DynamicClass {
        String a;
        String b;
        Class c;
        String d;

        private DynamicClass() {
        }

        /* synthetic */ DynamicClass(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    final Class<?> y(String str, boolean z) {
        StringBuilder stringBuilder;
        StringBuilder stringBuilder2;
        if (str.startsWith(PluginPitService.class.getName())) {
            if (LogDebug.a) {
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("loadClass: Loading PitService Class... clz=");
                stringBuilder2.append(str);
                LogDebug.e("PmBase", stringBuilder2.toString());
            }
            return PluginPitService.class;
        }
        String str2 = "ws001";
        Class e;
        if (this.b.contains(str)) {
            e = this.p.e(str);
            if (e != null) {
                return e;
            }
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("p m hlc u d a o ");
            stringBuilder2.append(str);
            LogRelease.e(str2, stringBuilder2.toString());
            return DummyActivity.class;
        } else if (this.d.contains(str)) {
            e = G(str);
            if (e != null) {
                return e;
            }
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("p m hlc u d s o ");
            stringBuilder2.append(str);
            LogRelease.e(str2, stringBuilder2.toString());
            return DummyService.class;
        } else if (this.c.contains(str)) {
            e = E(str);
            if (e != null) {
                return e;
            }
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("p m hlc u d p o ");
            stringBuilder2.append(str);
            LogRelease.e(str2, stringBuilder2.toString());
            return DummyProvider.class;
        } else {
            DynamicClass dynamicClass = (DynamicClass) this.i.get(str);
            if (dynamicClass == null) {
                return z(str);
            }
            StringBuilder stringBuilder3;
            final Context b = RePluginInternal.b();
            PluginDesc e2 = PluginDesc.e(dynamicClass.a);
            boolean z2 = LogDebug.a;
            String str3 = "loadClass";
            if (z2) {
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append("desc=");
                stringBuilder3.append(e2);
                PluginServiceManager.a(str3, stringBuilder3.toString());
                if (e2 != null) {
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("desc.isLarge()=");
                    stringBuilder3.append(e2.h());
                    PluginServiceManager.a(str3, stringBuilder3.toString());
                }
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append("RePlugin.isPluginDexExtracted(");
                stringBuilder3.append(dynamicClass.a);
                stringBuilder3.append(") = ");
                stringBuilder3.append(RePlugin.isPluginDexExtracted(dynamicClass.a));
                PluginServiceManager.a(str3, stringBuilder3.toString());
            }
            if (e2 != null) {
                String g = e2.g();
                if (PluginStatusController.b(g) == 0) {
                    if (z2) {
                        StringBuilder stringBuilder4 = new StringBuilder();
                        stringBuilder4.append("plugin=");
                        stringBuilder4.append(g);
                        stringBuilder4.append(" not found, return DynamicClassProxyActivity.class");
                        PluginServiceManager.a(str3, stringBuilder4.toString());
                    }
                    return DynamicClassProxyActivity.class;
                }
            }
            boolean z3 = (e2 == null || !e2.h() || RePlugin.isPluginDexExtracted(dynamicClass.a)) ? false : true;
            if (z2) {
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append("needStartLoadingActivity = ");
                stringBuilder3.append(z3);
                PluginServiceManager.a(str3, stringBuilder3.toString());
            }
            if (z3) {
                Intent intent = new Intent();
                intent.setFlags(268435456);
                intent.setComponent(new Postcard(PluginContext.getPackageName(), "com.qihoo360.loader2.updater.PluginLoadingActivity2"));
                b.startActivity(intent);
            }
            Plugin x = x(dynamicClass.a);
            if (z2) {
                StringBuilder stringBuilder5 = new StringBuilder();
                stringBuilder5.append("p=");
                stringBuilder5.append(x);
                PluginServiceManager.a(str3, stringBuilder5.toString());
            }
            if (x != null) {
                try {
                    Class loadClass = x.i().loadClass(dynamicClass.d);
                    if (z3) {
                        Tasks.e(new Runnable(this) {
                            public void run() {
                                if (LogDebug.a) {
                                    PluginServiceManager.a("loadClass", "发广播，让 PluginLoadingActivity2 消失");
                                }
                                IPC.sendLocalBroadcast2All(b, new UniqueKeyTreeMap("com.qihoo360.replugin.load_large_plugin.dismiss_dlg"));
                            }
                        }, 300);
                    }
                    return loadClass;
                } catch (Throwable th) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("p m hlc dc ");
                    stringBuilder.append(str);
                    LogRelease.f(str2, stringBuilder.toString(), th);
                }
            } else {
                if (z2) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("加载 ");
                    stringBuilder.append(dynamicClass.a);
                    stringBuilder.append(" 失败");
                    PluginServiceManager.a(str3, stringBuilder.toString());
                }
                Tasks.e(/* anonymous class already generated */, 300);
                StringBuilder stringBuilder6 = new StringBuilder();
                stringBuilder6.append("p m hlc dc failed: ");
                stringBuilder6.append(str);
                stringBuilder6.append(" t=");
                stringBuilder6.append(dynamicClass.d);
                stringBuilder6.append(" tp=");
                stringBuilder6.append(dynamicClass.b);
                stringBuilder6.append(" df=");
                stringBuilder6.append(dynamicClass.c);
                LogRelease.e(str2, stringBuilder6.toString());
                if (IPluginManager.KEY_ACTIVITY.equals(dynamicClass.b)) {
                    return DummyActivity.class;
                }
                if ("service".equals(dynamicClass.b)) {
                    return DummyService.class;
                }
                return "provider".equals(dynamicClass.b) ? DummyProvider.class : dynamicClass.c;
            }
        }
    }

    PmBase(Context context) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        HashSet hashSet2 = new HashSet();
        this.c = hashSet2;
        HashSet hashSet3 = new HashSet();
        this.d = hashSet3;
        this.a = context;
        if (PluginManager.c == -1 || PluginManager.c()) {
            String str;
            if (PluginManager.c == -1) {
                str = "N1";
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("");
                stringBuilder.append(PluginManager.c);
                str = stringBuilder.toString();
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(PluginContext.getPackageName());
            stringBuilder2.append(".loader.p.Provider");
            stringBuilder2.append(str);
            hashSet2.add(stringBuilder2.toString());
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(PluginContext.getPackageName());
            stringBuilder3.append(".loader.s.Service");
            stringBuilder3.append(str);
            hashSet3.add(stringBuilder3.toString());
        }
        this.p = new PluginProcessPer(context, this, PluginManager.c, hashSet);
        this.q = new PluginCommImpl(context, this);
        this.r = new PluginLibraryInternalProxy(this);
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:? A:{SYNTHETIC, RETURN} */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0079 A:{Catch:{ RemoteException -> 0x007d }} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void r() {
        boolean z = LogDebug.a;
        String str = "ws001";
        if (z) {
            PluginServiceManager.a(str, "search plugins from file system");
        }
        PmHostSvc pluginCommImpl = new PluginCommImpl(this.a, this);
        this.o = pluginCommImpl;
        PluginProcessMain.y(pluginCommImpl);
        StubProcessManager.m(17000);
        PxAll pxAll = new PxAll();
        this.n = pxAll;
        Builder.a(this.a, pxAll);
        try {
            List h = PluginManagerProxy.h();
            if (h != null) {
                if (!h.isEmpty()) {
                    List h2 = h(this.n.b(), h);
                    if (!h2.isEmpty()) {
                        L(PluginManagerProxy.i(h2));
                    }
                    if (h == null) {
                        L(h);
                        return;
                    }
                    return;
                }
            }
            h = PluginManagerProxy.i(this.n.b());
            if (z && h != null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("installBuiltins, plugin size=");
                stringBuilder.append(h.size());
                Log.d("nopn", stringBuilder.toString());
            }
            if (h == null) {
            }
        } catch (RemoteException e) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("lst.p: ");
            stringBuilder2.append(e.getMessage());
            LogRelease.c(str, stringBuilder2.toString(), e);
        }
    }

    final IPluginClient O(String str, int i, PluginBinderInfo pluginBinderInfo) {
        StringBuilder stringBuilder;
        String str2 = " index=";
        boolean z = LogDebug.a;
        String str3 = "ws001";
        if (z) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("start plugin process: plugin=");
            stringBuilder.append(str);
            stringBuilder.append(" info=");
            stringBuilder.append(pluginBinderInfo);
            PluginServiceManager.a(str3, stringBuilder.toString());
        }
        int i2 = pluginBinderInfo.a;
        int i3 = IPluginManager.PROCESS_AUTO;
        if (i2 == 1 && i == IPluginManager.PROCESS_AUTO) {
            i = -1;
        }
        if (i2 == 4 && r10 == IPluginManager.PROCESS_AUTO) {
            i = -1;
        }
        StubProcessManager.m(17000);
        IPluginClient B = PluginProcessMain.B(str, i, pluginBinderInfo);
        if (B != null) {
            if (z) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("start plugin process: probe client ok, already running, plugin=");
                stringBuilder2.append(str);
                stringBuilder2.append(" client=");
                stringBuilder2.append(B);
                PluginServiceManager.a(str3, stringBuilder2.toString());
            }
            return B;
        }
        StringBuilder stringBuilder3;
        try {
            i3 = PluginProcessMain.f(str, i);
            if (z) {
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append("start plugin process: alloc process ok, plugin=");
                stringBuilder3.append(str);
                stringBuilder3.append(str2);
                stringBuilder3.append(i3);
                PluginServiceManager.a(str3, stringBuilder3.toString());
            }
        } catch (Throwable th) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("a.p.p: ");
            stringBuilder.append(th.getMessage());
            LogRelease.c(str3, stringBuilder.toString(), th);
        }
        if (i3 != -1 && !PluginProcessHost.a(i3) && !PluginManager.d(i3)) {
            return null;
        }
        boolean d = PluginProviderStub.d(this.a, i3);
        boolean z2 = LogDebug.a;
        if (z2) {
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("start plugin process: start process ok, plugin=");
            stringBuilder4.append(str);
            stringBuilder4.append(str2);
            stringBuilder4.append(i3);
            PluginServiceManager.a(str3, stringBuilder4.toString());
        }
        if (!d) {
            return null;
        }
        IPluginClient B2 = PluginProcessMain.B(str, i, pluginBinderInfo);
        if (B2 == null) {
            LogRelease.b(str3, "spp pc n");
            return null;
        }
        if (z2) {
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append("start plugin process: probe client ok, plugin=");
            stringBuilder3.append(str);
            stringBuilder3.append(str2);
            stringBuilder3.append(pluginBinderInfo.c);
            PluginServiceManager.a(str3, stringBuilder3.toString());
        }
        return B2;
    }

    /* JADX WARNING: Missing block: B:11:0x0046, code:
            return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    final void s(PluginInfo pluginInfo) {
        StringBuilder stringBuilder;
        boolean z = LogDebug.a;
        if (z) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("insert new plugin: info=");
            stringBuilder.append(pluginInfo);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        synchronized (t) {
            if (!RePlugin.getConfig().b().isPluginBlocked(pluginInfo)) {
                Plugin plugin = (Plugin) this.g.get(pluginInfo.getName());
                if (plugin == null || plugin.a.getType() != 2 || pluginInfo.getType() != 1) {
                    if (plugin != null && plugin.j()) {
                        if (z) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("insert new plugin: failed cause plugin has loaded, plugin=");
                            stringBuilder.append(pluginInfo);
                            PluginServiceManager.a("ws001", stringBuilder.toString());
                        }
                        this.m = true;
                        return;
                    }
                }
                if (z) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("insert new plugin: ok: plugin=");
                    stringBuilder.append(pluginInfo);
                    PluginServiceManager.a("ws001", stringBuilder.toString());
                }
                Plugin c = Plugin.c(pluginInfo);
                c.b(this.a, this.f, this.q);
                K(pluginInfo, c);
            } else if (z) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("insert new plugin: plugin is blocked, in=");
                stringBuilder.append(pluginInfo);
                PluginServiceManager.a("ws001", stringBuilder.toString());
            }
        }
    }

    private final Class<?> E(String str) {
        Plugin plugin = this.k;
        Object obj = null;
        String str2 = "ws001";
        if (plugin == null) {
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("plugin provider loader: not found default plugin,  in=");
                stringBuilder.append(str);
                PluginServiceManager.a(str2, stringBuilder.toString());
            }
            return null;
        }
        ProviderInfo[] providerInfoArr = plugin.i.e.providers;
        if (providerInfoArr != null) {
            if (providerInfoArr.length > 0) {
                String str3 = providerInfoArr[0].name;
                ClassLoader i = plugin.i();
                if (LogDebug.a) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("plugin provider loader: in=");
                    stringBuilder2.append(str);
                    stringBuilder2.append(" target=");
                    stringBuilder2.append(str3);
                    PluginServiceManager.a(str2, stringBuilder2.toString());
                }
                try {
                    obj = i.loadClass(str3);
                } catch (Throwable th) {
                    if (LogDebug.a) {
                        LogDebug.b(str2, th.getMessage(), th);
                    }
                }
                if (LogDebug.a) {
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("plugin provider loader: c=");
                    stringBuilder3.append(obj);
                    stringBuilder3.append(", loader=");
                    stringBuilder3.append(i);
                    PluginServiceManager.a(str2, stringBuilder3.toString());
                }
                return obj;
            }
        }
        if (LogDebug.a) {
            PluginServiceManager.a(str2, "plugin provider loader: manifest not item found");
        }
        return null;
    }

    private final Class<?> G(String str) {
        Plugin plugin = this.k;
        Object obj = null;
        String str2 = "ws001";
        if (plugin == null) {
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("plugin service loader: not found default plugin,  in=");
                stringBuilder.append(str);
                PluginServiceManager.a(str2, stringBuilder.toString());
            }
            return null;
        }
        ServiceInfo[] serviceInfoArr = plugin.i.e.services;
        if (serviceInfoArr != null) {
            if (serviceInfoArr.length > 0) {
                String str3 = serviceInfoArr[0].name;
                ClassLoader i = plugin.i();
                if (LogDebug.a) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("plugin service loader: in=");
                    stringBuilder2.append(str);
                    stringBuilder2.append(" target=");
                    stringBuilder2.append(str3);
                    PluginServiceManager.a(str2, stringBuilder2.toString());
                }
                try {
                    obj = i.loadClass(str3);
                } catch (Throwable th) {
                    if (LogDebug.a) {
                        LogDebug.b(str2, th.getMessage(), th);
                    }
                }
                if (LogDebug.a) {
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("plugin service loader: c=");
                    stringBuilder3.append(obj);
                    stringBuilder3.append(", loader=");
                    stringBuilder3.append(i);
                    PluginServiceManager.a(str2, stringBuilder3.toString());
                }
                return obj;
            }
        }
        if (LogDebug.a) {
            PluginServiceManager.a(str2, "plugin service loader: manifest not item found");
        }
        return null;
    }

    private void K(PluginInfo pluginInfo, Plugin plugin) {
        StringBuilder stringBuilder;
        String str = "ws001";
        if (!this.g.containsKey(pluginInfo.getAlias())) {
            if (!this.g.containsKey(pluginInfo.getPackageName())) {
                if (LogDebug.a) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("更新插件,plugin=");
                    stringBuilder.append(pluginInfo);
                    LogRelease.d(str, stringBuilder.toString());
                }
                this.g.put(pluginInfo.getPackageName(), plugin);
                if (!TextUtils.isEmpty(pluginInfo.getAlias())) {
                    this.g.put(pluginInfo.getAlias(), plugin);
                    return;
                }
                return;
            }
        }
        boolean z = LogDebug.a;
        if (z) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("当前内置插件列表中已经有");
            stringBuilder2.append(pluginInfo.getName());
            stringBuilder2.append("，需要看看谁的版本号大。");
            PluginServiceManager.a(str, stringBuilder2.toString());
        }
        Plugin plugin2 = (Plugin) this.g.get(pluginInfo.getPackageName());
        if (plugin2 == null) {
            plugin2 = (Plugin) this.g.get(pluginInfo.getAlias());
        }
        if (plugin2.a.getVersion() < pluginInfo.getVersion()) {
            if (z) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("新传入的纯APK插件, name=");
                stringBuilder.append(pluginInfo.getName());
                stringBuilder.append(", 版本号比较大,ver=");
                stringBuilder.append(pluginInfo.getVersion());
                stringBuilder.append(",以TA为准。");
                PluginServiceManager.a(str, stringBuilder.toString());
            }
            this.g.put(pluginInfo.getPackageName(), plugin);
            if (!TextUtils.isEmpty(pluginInfo.getAlias())) {
                this.g.put(pluginInfo.getAlias(), plugin);
            }
        } else if (z) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("新传入的纯APK插件");
            stringBuilder3.append(pluginInfo.getName());
            stringBuilder3.append("版本号还没有内置的大，什么都不做。");
            PluginServiceManager.a(str, stringBuilder3.toString());
        }
    }

    private final Class<?> z(String str) {
        Plugin plugin = this.k;
        Object obj = null;
        String str2 = "ws001";
        if (plugin == null) {
            if (PluginManager.c() && LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("plugin class loader: not found default plugin,  in=");
                stringBuilder.append(str);
                PluginServiceManager.a(str2, stringBuilder.toString());
            }
            return null;
        }
        StringBuilder stringBuilder2;
        ClassLoader i = plugin.i();
        if (LogDebug.a) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("plugin class loader: in=");
            stringBuilder2.append(str);
            PluginServiceManager.a(str2, stringBuilder2.toString());
        }
        try {
            obj = i.loadClass(str);
        } catch (Throwable th) {
            if (LogDebug.a) {
                if (th.getCause() instanceof ClassNotFoundException) {
                    if (LogDebug.a) {
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("plugin classloader not found className=");
                        stringBuilder2.append(str);
                        PluginServiceManager.a(str2, stringBuilder2.toString());
                    }
                } else if (LogDebug.a) {
                    LogDebug.b(str2, th.getMessage(), th);
                }
            }
        }
        if (LogDebug.a) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("plugin class loader: c=");
            stringBuilder3.append(obj);
            stringBuilder3.append(", loader=");
            stringBuilder3.append(i);
            PluginServiceManager.a(str2, stringBuilder3.toString());
        }
        return obj;
    }

    void p() {
        RePlugin.getConfig().b().initPnPluginOverride();
        if (HostConfigHelper.b) {
            if (IPC.isPersistentProcess()) {
                r();
            } else {
                q();
            }
        } else if (IPC.isUIProcess()) {
            r();
            PMF.b.d();
        } else {
            q();
        }
        PluginTable.c(this.g);
        if (LogDebug.a) {
            for (Plugin plugin : this.g.values()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("plugin: p=");
                stringBuilder.append(plugin.a);
                PluginServiceManager.a("ws001", stringBuilder.toString());
            }
        }
    }

    final void I(PluginInfo pluginInfo, boolean z) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("newPluginFound=");
        stringBuilder.append(pluginInfo);
        stringBuilder.append(",execute update plugintable");
        String str = "ws001";
        LogRelease.d(str, stringBuilder.toString());
        PluginTable.h(pluginInfo);
        s(pluginInfo);
        PluginStatusController.h(pluginInfo.getName(), pluginInfo.getVersion(), 0);
        if (IPC.isPersistentProcess()) {
            z = this.m;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("p.m. n p f n=");
        stringBuilder.append(pluginInfo.getName());
        stringBuilder.append(" b1=");
        stringBuilder.append(z);
        stringBuilder.append(" b2=");
        stringBuilder.append(this.m);
        LogRelease.d(str, stringBuilder.toString());
        Intent uniqueKeyTreeMap = new UniqueKeyTreeMap("com.qihoo360.loader2.ACTION_NEW_PLUGIN");
        uniqueKeyTreeMap.putExtra("plugin_info", pluginInfo);
        uniqueKeyTreeMap.putExtra("persist_need_restart", z);
        uniqueKeyTreeMap.putExtra("self_need_restart", this.m);
        PluginUtils.a(this.a).c(uniqueKeyTreeMap);
    }

    final void f() {
        this.f = PmBase.class.getClassLoader();
        for (Plugin b : this.g.values()) {
            b.b(this.a, this.f, this.q);
        }
        if (PluginManager.c() && !TextUtils.isEmpty(this.j)) {
            Plugin plugin = (Plugin) this.g.get(this.j);
            if (plugin != null) {
                boolean l = plugin.l(3, true);
                if (!l && LogDebug.a) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("failed to load default plugin=");
                    stringBuilder.append(this.j);
                    PluginServiceManager.a("ws001", stringBuilder.toString());
                }
                if (l) {
                    this.k = plugin;
                    this.p.d(plugin);
                }
            }
        }
    }

    final void e() {
        if (IPC.isPersistentProcess()) {
            this.l = PluginProcessMain.r();
        }
        String str = "ws001";
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("initial local cookie=");
            stringBuilder.append(this.l);
            PluginServiceManager.a(str, stringBuilder.toString());
        }
        if (!IPC.isPersistentProcess()) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("ACTION_NEW_PLUGIN");
            intentFilter.addAction("ACTION_UNINSTALL_PLUGIN");
            try {
                PluginUtils.a(this.a).b(this.s, intentFilter);
            } catch (Exception e) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("p m hlc a r e: ");
                stringBuilder2.append(e.getMessage());
                LogRelease.c(str, stringBuilder2.toString(), e);
            }
        }
    }

    private void M() {
        List listPlugins;
        String str = "ws001";
        List list = null;
        try {
            listPlugins = PluginProcessMain.t().listPlugins();
        } catch (Throwable th) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("lst.p: ");
            stringBuilder.append(th.getMessage());
            LogRelease.c(str, stringBuilder.toString(), th);
            listPlugins = null;
        }
        L(listPlugins);
        if (w(listPlugins)) {
            if (LogDebug.a) {
                PluginServiceManager.a(str, "plugins need to perform update operations");
            }
            try {
                list = PluginManagerProxy.k();
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        if (list != null) {
            L(list);
        }
    }

    final boolean c(String str, String str2, String str3, String str4, Class cls) {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("addDynamicClass: class=");
            stringBuilder.append(str);
            stringBuilder.append(" plugin=");
            stringBuilder.append(str2);
            stringBuilder.append(" type=");
            stringBuilder.append(str3);
            stringBuilder.append(" target=");
            stringBuilder.append(str4);
            stringBuilder.append(" def=");
            stringBuilder.append(cls);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        if (this.i.containsKey(str)) {
            return false;
        }
        DynamicClass dynamicClass = new DynamicClass();
        dynamicClass.a = str2;
        dynamicClass.b = str3;
        dynamicClass.d = str4;
        dynamicClass.c = cls;
        this.i.put(str, dynamicClass);
        return true;
    }

    private List<PluginInfo> h(List<PluginInfo> list, List<PluginInfo> list2) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (PluginInfo pluginInfo : list) {
                Object obj = null;
                for (PluginInfo pluginInfo2 : list2) {
                    if (TextUtils.equals(pluginInfo2.getName(), pluginInfo.getName())) {
                        obj = 1;
                        if (pluginInfo.getVersion() > pluginInfo2.getVersion()) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("发现新版内置插件:");
                            stringBuilder.append(pluginInfo);
                            PluginServiceManager.a("nopn", stringBuilder.toString());
                            arrayList.add(pluginInfo);
                            break;
                        }
                    }
                }
                if (obj == null) {
                    arrayList.add(pluginInfo);
                }
            }
        }
        return arrayList;
    }

    final void J(PluginInfo pluginInfo) {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Clear plugin cache. pn=");
            stringBuilder.append(pluginInfo.getName());
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        if (this.g.containsKey(pluginInfo.getName())) {
            this.g.remove(pluginInfo.getName());
        }
        PluginTable.e(pluginInfo);
        Plugin.f(Plugin.t(pluginInfo.getName()));
    }

    private final void q() {
        if (LogDebug.a) {
            PluginServiceManager.a("ws001", "list plugins from persistent process");
        }
        PluginProcessMain.l(new PluginLibraryInternalProxy(this));
        M();
    }

    private final void L(List<PluginInfo> list) {
        if (list != null) {
            for (PluginInfo pluginInfo : list) {
                K(pluginInfo, Plugin.c(pluginInfo));
            }
        }
    }

    static final void g(Intent intent) {
        try {
            intent.removeExtra(IPluginManager.KEY_COMPATIBLE);
            intent.removeExtra(IPluginManager.KEY_PLUGIN);
            intent.removeExtra(IPluginManager.KEY_ACTIVITY);
        } catch (Exception unused) {
        }
    }

    final Plugin D(PluginInfo pluginInfo, PluginCommImpl pluginCommImpl, int i, boolean z) {
        Plugin c = Plugin.c(pluginInfo);
        c.b(this.a, this.f, pluginCommImpl);
        return C(c, i, z);
    }

    final IHostBinderFetcher j(String str) {
        IHostBinderFetcher iHostBinderFetcher;
        synchronized (this.h) {
            iHostBinderFetcher = (IHostBinderFetcher) this.h.get(str);
        }
        return iHostBinderFetcher;
    }

    final void t(String str, IHostBinderFetcher iHostBinderFetcher) {
        synchronized (this.h) {
            this.h.put(str, iHostBinderFetcher);
        }
    }

    final boolean v(String str, String str2) {
        if (!(TextUtils.isEmpty(str2) || TextUtils.isEmpty(str))) {
            DynamicClass dynamicClass = (DynamicClass) this.i.get(str2);
            if (dynamicClass != null) {
                return str.equals(dynamicClass.a);
            }
        }
        return false;
    }

    private final boolean w(List<PluginInfo> list) {
        if (list != null) {
            for (PluginInfo json : list) {
                if (json.getJSON().optJSONObject(PluginInfo.PI_UPINFO) != null) {
                    return true;
                }
            }
        }
        return false;
    }

    final Plugin A(String str, PluginCommImpl pluginCommImpl) {
        return C(Plugin.g(this.a, (Plugin) this.g.get(str), this.f, pluginCommImpl), 2, true);
    }

    final Plugin B(String str, PluginCommImpl pluginCommImpl) {
        return C(Plugin.g(this.a, (Plugin) this.g.get(str), this.f, pluginCommImpl), 0, true);
    }

    final Plugin C(Plugin plugin, int i, boolean z) {
        if (plugin == null) {
            return null;
        }
        if (plugin.l(i, z)) {
            return plugin;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("pmb.lp: f to l. lt=");
        stringBuilder.append(i);
        stringBuilder.append("; i=");
        stringBuilder.append(plugin.a);
        LogRelease.b("ws001", stringBuilder.toString());
        return null;
    }

    final Plugin F(String str, PluginCommImpl pluginCommImpl) {
        return C(Plugin.g(this.a, (Plugin) this.g.get(str), this.f, pluginCommImpl), 1, true);
    }

    final Plugin H(ClassLoader classLoader) {
        for (Plugin plugin : this.g.values()) {
            if (plugin != null && plugin.i() == classLoader) {
                return plugin;
            }
        }
        return null;
    }

    final void d() {
        try {
            this.j = PluginProcessMain.t().attachPluginProcess(IPC.getCurrentProcessName(), PluginManager.c, this.p, this.j);
        } catch (Throwable th) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("c.n.a: ");
            stringBuilder.append(th.getMessage());
            LogRelease.c("ws001", stringBuilder.toString(), th);
        }
    }

    final Context m(String str) {
        DynamicClass dynamicClass = (DynamicClass) this.i.get(str);
        return dynamicClass != null ? dynamicClass.a : "";
    }

    final void n(Service service) {
        try {
            PluginProcessMain.t().regService(PluginManager.c, this.k.a.getName(), service.getClass().getName());
        } catch (Throwable th) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("r.s: ");
            stringBuilder.append(th.getMessage());
            LogRelease.c("ws001", stringBuilder.toString(), th);
        }
    }

    final void o(Service service) {
        try {
            PluginProcessMain.t().unregService(PluginManager.c, this.k.a.getName(), service.getClass().getName());
        } catch (Throwable th) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("ur.s: ");
            stringBuilder.append(th.getMessage());
            LogRelease.c("ws001", stringBuilder.toString(), th);
        }
    }

    final void N(String str) {
        this.i.remove(str);
    }

    final HashMap<String, IModule> i(String str) {
        return (HashMap) this.e.get(str);
    }

    final IBinder k() {
        return this.o;
    }

    final Plugin l(String str) {
        return (Plugin) this.g.get(str);
    }

    final PackageInfo u(String str) {
        return this.b.contains(str);
    }

    final Plugin x(String str) {
        return C((Plugin) this.g.get(str), 3, true);
    }
}