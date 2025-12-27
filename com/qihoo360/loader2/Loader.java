package com.qihoo360.loader2;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.alibaba.android.arouter.utils.Consts;
import com.qihoo360.i.Factory;
import com.qihoo360.i.IModule;
import com.qihoo360.i.IPlugin;
import com.qihoo360.loader2.BinderCursor.BinderParcelable;
import com.qihoo360.loader2.IPlugin.Stub;
import com.qihoo360.mobilesafe.core.BuildConfig;
import com.qihoo360.mobilesafe.parser.manifest.ManifestParser;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.base.IPC;
import com.qihoo360.replugin.component.ComponentList;
import com.qihoo360.replugin.component.process.PluginProcessHost;
import com.qihoo360.replugin.component.provider.PluginProviderHelper;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.helper.LogRelease;
import com.qihoo360.replugin.model.PluginInfo;
import com.qihoo360.replugin.utils.basic.ArrayMap;
import com.xs.utils.LocalLog;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

class Loader {
    private final Context a;
    private final String b;
    final String c;
    final Plugin d;
    PackageInfo e;
    Resources f;
    Context g;
    ClassLoader h;
    ComponentList i;
    Method j;
    Method k;
    IPlugin l;
    IPluginHost m;
    ProxyPlugin n;
    HashSet<String> o = new HashSet();
    HashMap<String, Constructor<?>> p = new HashMap();

    static class ProxyPlugin implements IPlugin {
        IPlugin a;

        ProxyPlugin(IBinder iBinder) {
            this.a = Stub.a(iBinder);
        }

        public IModule query(Class<? extends IModule> cls) {
            try {
                this.a.query(cls.getName());
            } catch (Throwable th) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("query(");
                stringBuilder.append(cls);
                stringBuilder.append(") exception: ");
                stringBuilder.append(th.getMessage());
                LogRelease.c("ws001", stringBuilder.toString(), th);
            }
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:129:0x0253  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x0248  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    final boolean q(ClassLoader classLoader, int i) {
        StringBuilder stringBuilder;
        try {
            StringBuilder stringBuilder2;
            HashMap hashMap;
            PackageManager packageManager = this.a.getPackageManager();
            PackageInfo u = Plugin.u(this.c);
            this.e = u;
            if (u == null) {
                u = packageManager.getPackageArchiveInfo(this.c, 143);
                this.e = u;
                if (u != null) {
                    if (u.applicationInfo != null) {
                        if (LogDebug.a) {
                            stringBuilder2 = new StringBuilder();
                            stringBuilder2.append("get package archive info, pi=");
                            stringBuilder2.append(this.e);
                            PluginServiceManager.a("ws001", stringBuilder2.toString());
                        }
                        ApplicationInfo applicationInfo = this.e.applicationInfo;
                        String str = this.c;
                        applicationInfo.sourceDir = str;
                        applicationInfo.publicSourceDir = str;
                        if (TextUtils.isEmpty(applicationInfo.processName)) {
                            applicationInfo = this.e.applicationInfo;
                            applicationInfo.processName = applicationInfo.packageName;
                        }
                        this.e.applicationInfo.nativeLibraryDir = this.d.a.getNativeLibsDir().getAbsolutePath();
                        hashMap = Plugin.l;
                        synchronized (hashMap) {
                            hashMap.put(this.e.packageName, this.b);
                        }
                        hashMap = Plugin.m;
                        synchronized (hashMap) {
                            hashMap.put(this.b, this.c);
                        }
                        hashMap = Plugin.p;
                        synchronized (hashMap) {
                            hashMap.put(this.c, new WeakReference(this.e));
                        }
                    }
                }
                if (LogDebug.a) {
                    PluginServiceManager.a("ws001", "get package archive info null");
                }
                this.e = null;
                return false;
            }
            if (this.d.a.getFrameworkVersion() == 0) {
                this.d.a.setFrameworkVersionByMeta(this.e.applicationInfo.metaData);
            }
            ComponentList s = Plugin.s(this.c);
            this.i = s;
            if (s == null) {
                this.i = new ComponentList(this.e, this.c, this.d.a);
                u();
                hashMap = Plugin.q;
                synchronized (hashMap) {
                    hashMap.put(this.c, new WeakReference(this.i));
                }
                a(this.e.applicationInfo);
                b(this.b, this.e.applicationInfo);
            }
            if (i == 0) {
                return o();
            }
            Resources v = Plugin.v(this.c);
            this.f = v;
            if (v == null) {
                try {
                    if (BuildConfig.a) {
                        Resources resourcesForApplication = packageManager.getResourcesForApplication(this.e.applicationInfo);
                        this.f = new Resources(resourcesForApplication.getAssets(), resourcesForApplication.getDisplayMetrics(), resourcesForApplication.getConfiguration());
                    } else {
                        this.f = packageManager.getResourcesForApplication(this.e.applicationInfo);
                    }
                    if (this.f == null) {
                        if (LogDebug.a) {
                            PluginServiceManager.a("ws001", "get resources null");
                        }
                        return false;
                    }
                    if (LogDebug.a) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("get resources for app, r=");
                        stringBuilder.append(this.f);
                        PluginServiceManager.a("ws001", stringBuilder.toString());
                    }
                    HashMap hashMap2 = Plugin.o;
                    synchronized (hashMap2) {
                        hashMap2.put(this.c, new WeakReference(this.f));
                    }
                } catch (NameNotFoundException e) {
                    if (LogDebug.a) {
                        LogDebug.b("ws001", e.getMessage(), e);
                    }
                    return false;
                }
            }
            if (i == 1) {
                return p();
            }
            ClassLoader r = Plugin.r(this.c);
            this.h = r;
            if (r == null) {
                Object obj;
                StringBuilder stringBuilder3;
                String path = this.d.a.getDexParentDir().getPath();
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("load ");
                stringBuilder2.append(this.c);
                stringBuilder2.append(" ...");
                LocalLog.i("dex", stringBuilder2.toString());
                ClassLoader systemClassLoader = BuildConfig.a ? ClassLoader.getSystemClassLoader() : getClass().getClassLoader().getParent();
                String str2 = this.e.applicationInfo.nativeLibraryDir;
                boolean z = LogDebug.a;
                long currentTimeMillis;
                if (z) {
                    currentTimeMillis = System.currentTimeMillis();
                    File dexFile = this.d.a.getDexFile();
                    if (dexFile.exists() && dexFile.length() > 0) {
                        obj = 1;
                        this.h = RePlugin.getConfig().b().createPluginClassLoader(this.d.a, this.c, path, str2, systemClassLoader);
                        stringBuilder3 = new StringBuilder();
                        stringBuilder3.append("load ");
                        stringBuilder3.append(this.c);
                        stringBuilder3.append(" = ");
                        stringBuilder3.append(this.h);
                        LocalLog.i("dex", stringBuilder3.toString());
                        if (this.h != null) {
                            if (z) {
                                PluginServiceManager.a("ws001", "get dex null");
                            }
                            return false;
                        }
                        if (z) {
                            if (obj == null) {
                                stringBuilder2 = new StringBuilder();
                                stringBuilder2.append(" --释放DEX, (plugin=");
                                stringBuilder2.append(this.b);
                                stringBuilder2.append(", version=");
                                stringBuilder2.append(this.d.a.getVersion());
                                stringBuilder2.append("), use:");
                                stringBuilder2.append(System.currentTimeMillis() - currentTimeMillis);
                                stringBuilder2.append(", process:");
                                stringBuilder2.append(IPC.getCurrentProcessName());
                                Log.d("createClassLoader", stringBuilder2.toString());
                            } else {
                                stringBuilder2 = new StringBuilder();
                                stringBuilder2.append(" --无需释放DEX, (plugin=");
                                stringBuilder2.append(this.b);
                                stringBuilder2.append(", version=");
                                stringBuilder2.append(this.d.a.getVersion());
                                stringBuilder2.append("), use:");
                                stringBuilder2.append(System.currentTimeMillis() - currentTimeMillis);
                                stringBuilder2.append(", process:");
                                stringBuilder2.append(IPC.getCurrentProcessName());
                                Log.d("createClassLoader", stringBuilder2.toString());
                            }
                        }
                        hashMap = Plugin.n;
                        synchronized (hashMap) {
                            hashMap.put(this.c, new WeakReference(this.h));
                        }
                    }
                } else {
                    currentTimeMillis = 0;
                }
                obj = null;
                this.h = RePlugin.getConfig().b().createPluginClassLoader(this.d.a, this.c, path, str2, systemClassLoader);
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append("load ");
                stringBuilder3.append(this.c);
                stringBuilder3.append(" = ");
                stringBuilder3.append(this.h);
                LocalLog.i("dex", stringBuilder3.toString());
                if (this.h != null) {
                }
            }
            if (i == 2) {
                return n();
            }
            this.g = new PluginContext(this.a, 16973829, this.h, this.f, this.b, this);
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("pkg context=");
                stringBuilder.append(this.g);
                PluginServiceManager.a("ws001", stringBuilder.toString());
            }
            return true;
        } catch (Throwable th) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("p=");
            stringBuilder.append(this.c);
            stringBuilder.append(" m=");
            stringBuilder.append(th.getMessage());
            LogRelease.c("ws001", stringBuilder.toString(), th);
            return false;
        }
    }

    private void a(ApplicationInfo applicationInfo) {
        ArrayMap f = f(applicationInfo);
        if (f == null || f.isEmpty()) {
            PluginInfo b = MP.b(this.b, false);
            if (b != null && b.getFrameworkVersion() >= 4) {
                f = e();
            }
        }
        String str = "ws001";
        if (LogDebug.a) {
            Log.d(str, "--- 调整插件中组件的进程 BEGIN ---");
            for (Entry entry : f.entrySet()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append((String) entry.getKey());
                stringBuilder.append(" -> ");
                stringBuilder.append((String) entry.getValue());
                Log.d(str, stringBuilder.toString());
            }
        }
        d(f, this.i.getActivityMap());
        d(f, this.i.getServiceMap());
        d(f, this.i.getReceiverMap());
        d(f, this.i.getProviderMap());
        if (LogDebug.a) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("--- 调整插件中组件的进程 END --- ");
            stringBuilder2.append(IPC.getCurrentProcessName());
            Log.d(str, stringBuilder2.toString());
        }
    }

    private HashMap<String, String> f(ApplicationInfo applicationInfo) {
        HashMap hashMap = new HashMap();
        Bundle bundle = applicationInfo.metaData;
        if (bundle != null) {
            String str = "process_map";
            if (!TextUtils.isEmpty(bundle.getString(str))) {
                try {
                    JSONArray uniqueKeyTreeMap = new UniqueKeyTreeMap(bundle.getString(str));
                    for (int i = 0; i < uniqueKeyTreeMap.length(); i++) {
                        JSONObject jSONObject = (JSONObject) uniqueKeyTreeMap.get(i);
                        if (jSONObject != null) {
                            Object toLowerCase = jSONObject.getString("to").toLowerCase();
                            if (toLowerCase.equals("$ui")) {
                                toLowerCase = PluginContext.getPackageName();
                            } else if (toLowerCase.contains("$p")) {
                                toLowerCase = (String) PluginProcessHost.b.get(toLowerCase);
                            }
                            hashMap.put(jSONObject.getString("from"), toLowerCase);
                        }
                    }
                } catch (JSONException e) {
                    if (BuildConfig.a) {
                        e.printStackTrace();
                    }
                }
            }
        }
        return hashMap;
    }

    private void b(String str, ApplicationInfo applicationInfo) {
        if (applicationInfo != null) {
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null) {
                boolean z = bundle.getBoolean("use_default_task_affinity", true);
                boolean z2 = LogDebug.a;
                String str2 = "task-affinity";
                if (z2) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("useDefault = ");
                    stringBuilder.append(z);
                    PluginServiceManager.a(str2, stringBuilder.toString());
                }
                if (!z) {
                    if (z2) {
                        PluginServiceManager.a(str2, String.format("替换插件 %s 中默认的 TaskAffinity", new Object[]{str}));
                    }
                    String str3 = applicationInfo.packageName;
                    for (Entry value : this.i.getActivityMap().entrySet()) {
                        ActivityInfo activityInfo = (ActivityInfo) value.getValue();
                        boolean z3 = LogDebug.a;
                        if (z3 && activityInfo != null) {
                            PluginServiceManager.a(str2, String.format("%s.taskAffinity = %s ", new Object[]{activityInfo.name, activityInfo.taskAffinity}));
                        }
                        if (activityInfo != null && activityInfo.taskAffinity.equals(str3)) {
                            StringBuilder stringBuilder2 = new StringBuilder();
                            stringBuilder2.append(activityInfo.taskAffinity);
                            stringBuilder2.append(Consts.DOT);
                            stringBuilder2.append(str);
                            activityInfo.taskAffinity = stringBuilder2.toString();
                            if (z3) {
                                PluginServiceManager.a(str2, String.format("修改 %s 的 TaskAffinity 为 %s", new Object[]{activityInfo.name, r7}));
                            }
                        }
                    }
                }
            }
        }
    }

    final boolean r(boolean z) {
        String str = "ws001";
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("com.qihoo360.plugin.");
            stringBuilder.append(this.b);
            stringBuilder.append(Consts.DOT);
            stringBuilder.append(Factory.PLUGIN_ENTRY_CLASS_NAME);
            String stringBuilder2 = stringBuilder.toString();
            Class loadClass = this.h.loadClass(stringBuilder2);
            if (LogDebug.a) {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("found entry: className=");
                stringBuilder3.append(stringBuilder2);
                stringBuilder3.append(", loader=");
                stringBuilder3.append(loadClass.getClassLoader());
                PluginServiceManager.a(str, stringBuilder3.toString());
            }
            this.j = loadClass.getDeclaredMethod(Factory.PLUGIN_ENTRY_EXPORT_METHOD_NAME, Factory.PLUGIN_ENTRY_EXPORT_METHOD_PARAMS);
        } catch (Throwable th) {
            if (z) {
                LogRelease.c(str, th.getMessage(), th);
            } else if (LogDebug.a) {
                PluginServiceManager.a(str, "loadEntryMethod exception");
            }
        }
        return this.j != null;
    }

    final boolean s() {
        StringBuilder stringBuilder;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            stringBuilder = new StringBuilder();
            stringBuilder.append("com.qihoo360.plugin.");
            stringBuilder.append(this.b);
            stringBuilder.append(Consts.DOT);
            stringBuilder.append(Factory.PLUGIN_ENTRY_CLASS_NAME);
            String stringBuilder2 = stringBuilder.toString();
            Class loadClass = this.h.loadClass(stringBuilder2);
            if (LogDebug.a) {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("found entry: className=");
                stringBuilder3.append(stringBuilder2);
                stringBuilder3.append(", loader=");
                stringBuilder3.append(loadClass.getClassLoader());
                PluginServiceManager.a("ws001", stringBuilder3.toString());
            }
            this.k = loadClass.getDeclaredMethod(Factory.PLUGIN_ENTRY_EXPORT_METHOD_NAME, Factory.PLUGIN_ENTRY_EXPORT_METHOD2_PARAMS);
        } catch (Throwable unused) {
        }
        if (LogDebug.a) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("load loadEntryMethod2 for  ");
            stringBuilder.append(this.b);
            stringBuilder.append(" time=");
            stringBuilder.append(System.currentTimeMillis() - currentTimeMillis);
            Log.d("nopn", stringBuilder.toString());
        }
        return this.k != null;
    }

    private void d(HashMap<String, String> hashMap, HashMap<String, ? extends ComponentInfo> hashMap2) {
        if (hashMap == null) {
            return;
        }
        if (!hashMap.isEmpty()) {
            for (Entry value : hashMap2.entrySet()) {
                ComponentInfo componentInfo = (ComponentInfo) value.getValue();
                if (componentInfo != null) {
                    String str = (String) hashMap.get(componentInfo.processName);
                    if (!TextUtils.isEmpty(str)) {
                        if (LogDebug.a) {
                            Log.d("task-affinity", String.format("--- 调整组件 %s, %s -> %s", new Object[]{componentInfo.name, componentInfo.processName, str}));
                        }
                        componentInfo.processName = str;
                    }
                }
            }
        }
    }

    private List<String> j() {
        HashSet hashSet = new HashSet();
        String str = this.i.getApplication().packageName;
        i(hashSet, this.i.getProviders());
        i(hashSet, this.i.getActivities());
        i(hashSet, this.i.getServices());
        i(hashSet, this.i.getReceivers());
        hashSet.remove(str);
        return Arrays.asList(hashSet.toArray(new String[0]));
    }

    final boolean l(PluginCommImpl pluginCommImpl) {
        String str = "ws001";
        try {
            System.currentTimeMillis();
            IBinder iBinder = (IBinder) this.k.invoke(null, new Object[]{this.g, getClass().getClassLoader(), null});
            if (iBinder == null) {
                LogRelease.b(str, "p.e.r.b n");
                return false;
            }
            ProxyPlugin binderParcelable = new BinderParcelable(iBinder);
            this.n = binderParcelable;
            this.l = binderParcelable;
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Loader.invoke2(): plugin=");
                stringBuilder.append(this.c);
                stringBuilder.append(", plugin.binder.cl=");
                stringBuilder.append(iBinder.getClass().getClassLoader());
                PluginServiceManager.a(str, stringBuilder.toString());
            }
            return true;
        } catch (Throwable th) {
            LogRelease.c(str, th.getMessage(), th);
            return false;
        }
    }

    Loader(Context context, String str, String str2, Plugin plugin) {
        this.a = context;
        this.b = str;
        this.c = str2;
        this.d = plugin;
    }

    private HashMap<String, String> e() {
        HashMap hashMap = new HashMap();
        List g = g();
        List j = j();
        int i = 0;
        int size = g != null ? g.size() : 0;
        if (size <= 0) {
            return hashMap;
        }
        int size2 = j != null ? j.size() : 0;
        while (i < size2) {
            hashMap.put(j.get(i), g.get(i % size));
            i++;
        }
        return hashMap;
    }

    private void u() throws RemoteException {
        String name = this.d.a.getName();
        Map receiverFilterMap = ManifestParser.INS.getReceiverFilterMap(name);
        if (receiverFilterMap == null) {
            return;
        }
        if (receiverFilterMap.size() != 0) {
            if (this.m == null) {
                this.m = h();
            }
            IPluginHost iPluginHost = this.m;
            if (iPluginHost != null) {
                iPluginHost.regReceiver(name, receiverFilterMap);
            }
        }
    }

    final boolean t() {
        String str = "ws001";
        try {
            String str2 = "com.qihoo360.replugin.Entry";
            Class loadClass = this.h.loadClass(str2);
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("found entry: className=");
                stringBuilder.append(str2);
                stringBuilder.append(", loader=");
                stringBuilder.append(loadClass.getClassLoader());
                PluginServiceManager.a(str, stringBuilder.toString());
            }
            this.k = loadClass.getDeclaredMethod(Factory.PLUGIN_ENTRY_EXPORT_METHOD_NAME, Factory.PLUGIN_ENTRY_EXPORT_METHOD2_PARAMS);
        } catch (Throwable th) {
            LogRelease.c(str, th.getMessage(), th);
        }
        return this.k != null;
    }

    private IPluginHost h() {
        void b = PluginManager.b(this.a);
        if (b != null) {
            return Stub.a(b);
        }
        if (LogDebug.a) {
            PluginProviderHelper.c("ms-receiver", "p.p fhb fail");
        }
        return null;
    }

    final boolean k(PluginCommImpl pluginCommImpl) {
        String str = "ws001";
        try {
            this.l = (IPlugin) this.j.invoke(null, new Object[]{this.g, pluginCommImpl});
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Loader.invoke(): plugin=");
                stringBuilder.append(this.c);
                stringBuilder.append(", cl=");
                IPlugin iPlugin = this.l;
                stringBuilder.append(iPlugin != null ? iPlugin.getClass().getClassLoader() : "null");
                PluginServiceManager.a(str, stringBuilder.toString());
            }
            return true;
        } catch (Throwable th) {
            LogRelease.c(str, th.getMessage(), th);
            return false;
        }
    }

    private List<String> g() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 3; i++) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(PluginContext.getPackageName());
            stringBuilder.append(":p");
            stringBuilder.append(i);
            arrayList.add(stringBuilder.toString());
        }
        return arrayList;
    }

    private void i(Set<String> set, ComponentInfo[] componentInfoArr) {
        if (componentInfoArr != null) {
            for (ComponentInfo componentInfo : componentInfoArr) {
                set.add(componentInfo.processName);
            }
        }
    }

    final Context c(Context context) {
        return new PluginContext(context, 16973829, this.h, this.f, this.b, this);
    }

    final boolean m() {
        return this.l != null;
    }

    final boolean n() {
        return p() && this.h != null;
    }

    final boolean o() {
        return this.e != null;
    }

    final boolean p() {
        return o() && this.f != null;
    }
}