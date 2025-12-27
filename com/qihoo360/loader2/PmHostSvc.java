package com.qihoo360.loader2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.os.Binder;
import android.os.IBinder;
import android.os.IBinder.DeathRecipient;
import android.os.RemoteException;
import android.text.TextUtils;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.loader2.IPluginHost.Stub;
import com.qihoo360.mobilesafe.api.Tasks;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.RePluginEventCallbacks.InstallResult;
import com.qihoo360.replugin.RePluginInternal;
import com.qihoo360.replugin.base.IPC;
import com.qihoo360.replugin.base.LocalBroadcastHelper;
import com.qihoo360.replugin.component.ComponentList;
import com.qihoo360.replugin.component.receiver.PluginReceiverHelper;
import com.qihoo360.replugin.component.receiver.PluginReceiverProxy;
import com.qihoo360.replugin.component.service.server.IPluginServiceServer;
import com.qihoo360.replugin.component.service.server.PluginServiceServer;
import com.qihoo360.replugin.helper.HostConfigHelper;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.helper.LogRelease;
import com.qihoo360.replugin.model.PluginInfo;
import com.qihoo360.replugin.packages.IPluginManagerServer;
import com.qihoo360.replugin.packages.PluginManagerServer;
import com.qihoo360.replugin.utils.basic.ArraySet;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

class PmHostSvc extends Stub {
    private static final int i = HostConfigHelper.l;
    private static Map<String, Integer> j = new HashMap();
    Context a;
    PmBase b;
    PluginServiceServer c;
    PluginManagerServer d;
    private boolean e;
    PluginReceiverProxy f;
    private HashMap<String, BroadcastReceiver> g = new HashMap();
    private final HashMap<String, HashMap<String, List<String>>> h = new HashMap();

    private static final class BinderDied implements DeathRecipient {
        String a;
        IBinder b;

        public void binderDied() {
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("binder died: n=");
                stringBuilder.append(this.a);
                stringBuilder.append(" b=");
                stringBuilder.append(this.b);
                PluginServiceManager.a("ws001", stringBuilder.toString());
            }
            synchronized (PluginProcessMain.d) {
                PluginProcessMain.d.remove(this.a);
            }
        }

        BinderDied(String str, IBinder iBinder) {
            this.a = str;
            this.b = iBinder;
        }
    }

    public void regReceiver(String str, Map map) throws RemoteException {
        PluginInfo b = MP.b(str, false);
        if (b != null) {
            if (b.getFrameworkVersion() >= 4) {
                if (map != null) {
                    for (Entry entry : ((HashMap) map).entrySet()) {
                        if (this.f == null) {
                            PluginReceiverProxy pluginReceiverProxy = new PluginReceiverProxy();
                            this.f = pluginReceiverProxy;
                            pluginReceiverProxy.c(this.h);
                        }
                        String str2 = (String) entry.getKey();
                        List<IntentFilter> list = (List) entry.getValue();
                        if (list != null) {
                            for (IntentFilter intentFilter : list) {
                                for (int countActions = intentFilter.countActions(); countActions >= 1; countActions--) {
                                    e(intentFilter.getAction(countActions - 1), str, str2);
                                }
                                this.a.registerReceiver(this.f, intentFilter);
                            }
                        }
                    }
                }
            }
        }
    }

    private PluginInfo d(String str) {
        StringBuilder stringBuilder;
        File uniqueKeyTreeMap = new UniqueKeyTreeMap(str);
        V5FileInfo a = V5FileInfo.a(uniqueKeyTreeMap, 1);
        String str2 = "ws001";
        if (a == null) {
            a = V5FileInfo.a(uniqueKeyTreeMap, 3);
            if (a == null) {
                if (LogDebug.a) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("pluginDownloaded: unknown v5 plugin file: ");
                    stringBuilder.append(str);
                    PluginServiceManager.a(str2, stringBuilder.toString());
                }
                RePlugin.getConfig().d().onInstallPluginFailed(str, InstallResult.V5_FILE_BUILD_FAIL);
                return null;
            }
        }
        PluginInfo c = a.c(this.a, this.a.getDir("plugins_v3", 0), false, true);
        if (c != null) {
            return c;
        }
        if (LogDebug.a) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("pluginDownloaded: failed to update v5 plugin: ");
            stringBuilder.append(str);
            PluginServiceManager.a(str2, stringBuilder.toString());
        }
        RePlugin.getConfig().d().onInstallPluginFailed(str, InstallResult.V5_FILE_UPDATE_FAIL);
        return null;
    }

    private void i(PluginInfo pluginInfo) {
        StringBuilder stringBuilder;
        Object pluginInfo2;
        boolean z = LogDebug.a;
        String str = "ws001";
        if (z) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("syncInstalledPluginInfo2All： pn=");
            stringBuilder.append(pluginInfo2);
            PluginServiceManager.a(str, stringBuilder.toString());
        }
        PluginInfo parentInfo = pluginInfo2.getParentInfo();
        if (parentInfo != null) {
            pluginInfo2 = parentInfo;
        }
        if (z) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("syncInstalledPluginInfo2All,newPluginFound=");
            stringBuilder.append(pluginInfo2);
            PluginServiceManager.a(str, stringBuilder.toString());
        }
        this.b.I(pluginInfo2, false);
        Intent uniqueKeyTreeMap = new UniqueKeyTreeMap("ACTION_NEW_PLUGIN");
        uniqueKeyTreeMap.putExtra("persist_need_restart", this.e);
        uniqueKeyTreeMap.putExtra("obj", pluginInfo2);
        if (z) {
            PluginServiceManager.a(str, "ACTION_NEW_PLUGIN broadcast start");
        }
        IPC.sendLocalBroadcast2AllSync(this.a, uniqueKeyTreeMap);
        if (z) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("syncInstalledPluginInfo2All: Sync complete! syncPi=");
            stringBuilder2.append(pluginInfo2);
            PluginServiceManager.a("task-affinity", stringBuilder2.toString());
        }
    }

    private void e(String str, String str2, String str3) {
        HashMap hashMap = (HashMap) this.h.get(str);
        if (hashMap == null) {
            hashMap = new HashMap();
            this.h.put(str, hashMap);
        }
        ArraySet arraySet = (List) hashMap.get(str2);
        if (arraySet == null) {
            arraySet = new ArrayList();
            hashMap.put(str2, arraySet);
        }
        if (!arraySet.contains(str3)) {
            arraySet.add(str3);
            if (LogDebug.a) {
                Object[] objArr = new Object[]{str, str2, str3};
                PluginServiceManager.a("ms-receiver", String.format("保存 Receiver (%s, %s, %s)", objArr));
            }
        }
    }

    public List<ActivityInfo> queryPluginsReceiverList(Intent intent) {
        ArrayList arrayList = new ArrayList();
        if (intent == null) {
            return arrayList;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return arrayList;
        }
        Map map = (Map) this.h.get(action);
        if (map.isEmpty()) {
            return arrayList;
        }
        for (Entry key : map.entrySet()) {
            ComponentList l = this.b.q.l((String) key.getKey());
            if (l != null) {
                HashMap receiverMap = l.getReceiverMap();
                if (receiverMap != null) {
                    arrayList.addAll(receiverMap.values());
                }
            }
        }
        return arrayList;
    }

    public boolean pluginExtracted(String str) throws RemoteException {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("pluginExtracted： path=");
            stringBuilder.append(str);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        PluginInfo build = PluginInfo.build(new UniqueKeyTreeMap(str));
        if (build == null) {
            return false;
        }
        this.b.I(build, false);
        Intent uniqueKeyTreeMap = new UniqueKeyTreeMap("ACTION_NEW_PLUGIN");
        uniqueKeyTreeMap.putExtra("persist_need_restart", this.e);
        uniqueKeyTreeMap.putExtra("obj", build);
        IPC.sendLocalBroadcast2AllSync(this.a, uniqueKeyTreeMap);
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0057  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public PluginInfo pluginDownloaded(String str) throws RemoteException {
        Object install;
        boolean z = LogDebug.a;
        String str2 = "ws001";
        if (z) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("pluginDownloaded： path=");
            stringBuilder.append(str);
            PluginServiceManager.a(str2, stringBuilder.toString());
        }
        String name = new UniqueKeyTreeMap(str).getName();
        if (!(name.startsWith("p-n-") || name.startsWith("v-plugin-") || name.startsWith("plugin-s-"))) {
            if (!name.startsWith("p-m-")) {
                install = this.d.u().install(str);
                if (install != null) {
                    if (z) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("plugin install success,pi=");
                        stringBuilder2.append(install);
                        PluginServiceManager.a(str2, stringBuilder2.toString());
                    }
                    i(install);
                }
                return install;
            }
        }
        install = d(str);
        if (install != null) {
        }
        return install;
    }

    PmHostSvc(Context context, PmBase pmBase) {
        this.a = context;
        this.b = pmBase;
        this.c = new PluginServiceServer(context);
        this.d = new PluginManagerServer(context);
    }

    private void h(String str, Intent intent, boolean z) throws RemoteException {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("sendIntent2Process target=");
            stringBuilder.append(str);
            stringBuilder.append(" intent=");
            stringBuilder.append(intent);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        if (TextUtils.equals(str, IPC.getPluginHostProcessName())) {
            g(intent, z);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            g(intent, z);
        }
        PluginProcessMain.G(str, intent, z);
    }

    public void installBinder(String str, IBinder iBinder) throws RemoteException {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("install binder: n=");
            stringBuilder.append(str);
            stringBuilder.append(" b=");
            stringBuilder.append(iBinder);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        synchronized (PluginProcessMain.d) {
            if (iBinder != null) {
                PluginProcessMain.d.put(str, iBinder);
                iBinder.linkToDeath(new BinderDied(str, iBinder), 0);
            } else {
                PluginProcessMain.d.remove(str);
            }
        }
    }

    private void j(PluginInfo pluginInfo) {
        this.b.J(pluginInfo);
        final Intent uniqueKeyTreeMap = new UniqueKeyTreeMap("ACTION_UNINSTALL_PLUGIN");
        uniqueKeyTreeMap.putExtra("obj", pluginInfo);
        if (RePluginInternal.b().getApplicationContext() != null) {
            IPC.sendLocalBroadcast2AllSync(RePluginInternal.b(), uniqueKeyTreeMap);
        } else {
            Tasks.d(new Runnable(this) {
                public void run() {
                    IPC.sendLocalBroadcast2All(RePluginInternal.b(), uniqueKeyTreeMap);
                }
            });
        }
    }

    public IBinder fetchBinder(String str) throws RemoteException {
        IBinder iBinder;
        synchronized (PluginProcessMain.d) {
            iBinder = (IBinder) PluginProcessMain.d.get(str);
        }
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("fetch binder: n=");
            stringBuilder.append(str);
            stringBuilder.append(str);
            stringBuilder.append(" b=");
            stringBuilder.append(iBinder);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        return iBinder;
    }

    public int getTaskAffinityGroupIndex(String str) {
        int intValue;
        if (j.containsKey(str)) {
            intValue = ((Integer) j.get(str)).intValue();
        } else {
            intValue = c();
            if (intValue == -1) {
                if (LogDebug.a) {
                    PluginServiceManager.a("task-affinity", "Get groupID fail, not enough TaskAffinity group");
                }
                return -1;
            }
            j.put(str, Integer.valueOf(intValue));
        }
        return intValue;
    }

    private void f(String str, Intent intent, boolean z) throws RemoteException {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("sendIntent2Plugin target=");
            stringBuilder.append(str);
            stringBuilder.append(" intent=");
            stringBuilder.append(intent);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        String str2 = "ui";
        if (!TextUtils.equals(str, str2)) {
            PluginProcessMain.F(str, intent, z);
        }
        PluginProcessMain.F(str2, intent, z);
    }

    public void unregPluginBinder(PluginBinderInfo pluginBinderInfo, IBinder iBinder) throws RemoteException {
        PluginProcessMain.n(pluginBinderInfo.b, iBinder);
        IPluginClient C = PluginProcessMain.C(pluginBinderInfo.b, pluginBinderInfo);
        if (C == null) {
            if (LogDebug.a) {
                PluginServiceManager.a("ws001", "unregPluginBinder ... client is null");
            }
            return;
        }
        C.releaseBinder();
    }

    public String attachPluginProcess(String str, int i, IBinder iBinder, String str2) throws RemoteException {
        IPluginClient a;
        int callingPid = Binder.getCallingPid();
        try {
            a = IPlugin.Stub.a(iBinder);
        } catch (Throwable th) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("a.p.p pc.s.ai: ");
            stringBuilder.append(th.getMessage());
            LogRelease.c("ws001", stringBuilder.toString(), th);
            a = null;
        }
        if (a == null) {
            return null;
        }
        return PluginProcessMain.i(callingPid, str, i, iBinder, a, str2, this.d);
    }

    public boolean pluginUninstalled(PluginInfo pluginInfo) throws RemoteException {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("pluginUninstalled： pn=");
            stringBuilder.append(pluginInfo.getName());
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        boolean uninstall = this.d.u().uninstall(pluginInfo);
        if (uninstall) {
            j(pluginInfo);
        }
        return uninstall;
    }

    private void g(Intent intent, boolean z) {
        intent.setExtrasClassLoader(PmHostSvc.class.getClassLoader());
        if (z) {
            LocalBroadcastHelper.a(this.a, intent);
        } else {
            PluginUtils.a(this.a).c(intent);
        }
    }

    public void unregReceiver() throws RemoteException {
        try {
            this.a.unregisterReceiver(this.f);
        } catch (Throwable th) {
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("unregProxyReceiver failed, ");
                stringBuilder.append(th.toString());
                PluginServiceManager.a("ms-receiver", stringBuilder.toString());
            }
        }
    }

    public void updatePluginInfo(PluginInfo pluginInfo) throws RemoteException {
        Plugin l = this.b.l(pluginInfo.getName());
        if (l != null) {
            l.x(pluginInfo);
        }
        PluginTable.g(pluginInfo);
    }

    private int c() {
        for (int i = 0; i < i; i++) {
            if (!j.containsValue(Integer.valueOf(i))) {
                return i;
            }
        }
        return -1;
    }

    public void regActivity(int i, String str, String str2, String str3) throws RemoteException {
        PluginProcessMain.g(Binder.getCallingPid(), i, str, str3, str2);
    }

    public void regService(int i, String str, String str2) throws RemoteException {
        PluginProcessMain.j(Binder.getCallingPid(), i, str, str2);
    }

    public void unregActivity(int i, String str, String str2, String str3) throws RemoteException {
        PluginProcessMain.m(Binder.getCallingPid(), i, str, str3, str2);
    }

    public void unregService(int i, String str, String str2) throws RemoteException {
        PluginProcessMain.o(Binder.getCallingPid(), i, str, str2);
    }

    public String dump() {
        return PluginProcessMain.p();
    }

    public IPluginManagerServer fetchManagerServer() throws RemoteException {
        return this.d.u();
    }

    public long fetchPersistentCookie() throws RemoteException {
        return PluginProcessMain.r();
    }

    public IPluginServiceServer fetchServiceServer() throws RemoteException {
        return this.c.j();
    }

    public int getPidByProcessName(String str) throws RemoteException {
        return Plugin.s(str);
    }

    public String getProcessNameByPid(int i) throws RemoteException {
        return PluginProcessMain.u(i);
    }

    public boolean isProcessAlive(String str) throws RemoteException {
        return PluginProcessMain.A(str);
    }

    public List<PluginInfo> listPlugins() throws RemoteException {
        return PluginTable.a();
    }

    public void onReceive(String str, String str2, Intent intent) {
        PluginReceiverHelper.a(str, str2, this.g, intent);
    }

    public IBinder queryPluginBinder(String str, String str2) throws RemoteException {
        return this.b.q.h(str, str2);
    }

    public void regPluginBinder(PluginBinderInfo pluginBinderInfo, IBinder iBinder) throws RemoteException {
        PluginProcessMain.h(pluginBinderInfo.b, iBinder);
    }

    public void sendIntent2Plugin(String str, Intent intent) throws RemoteException {
        f(str, intent, false);
    }

    public void sendIntent2PluginSync(String str, Intent intent) throws RemoteException {
        f(str, intent, true);
    }

    public void sendIntent2Process(String str, Intent intent) throws RemoteException {
        h(str, intent, false);
    }

    public void sendIntent2ProcessSync(String str, Intent intent) throws RemoteException {
        h(str, intent, true);
    }

    public IPluginClient startPluginProcess(String str, int i, PluginBinderInfo pluginBinderInfo) throws RemoteException {
        return this.b.O(str, i, pluginBinderInfo);
    }

    public int sumBinders(int i) throws RemoteException {
        return PluginProcessMain.H(i);
    }
}