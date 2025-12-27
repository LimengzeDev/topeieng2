package com.qihoo360.loader2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import com.qihoo360.loader2.IPluginClient.Stub;
import com.qihoo360.loader2.alc.ActivityController;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.base.IPC;
import com.qihoo360.replugin.base.LocalBroadcastHelper;
import com.qihoo360.replugin.component.dummy.ForwardActivity;
import com.qihoo360.replugin.component.receiver.PluginReceiverHelper;
import com.qihoo360.replugin.component.service.server.IPluginServiceServer;
import com.qihoo360.replugin.component.service.server.PluginServiceServer;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.helper.LogRelease;
import java.util.HashMap;
import java.util.HashSet;

class PluginProcessPer extends Stub {
    private final Context a;
    private final PmBase b;
    final PluginServiceServer c;
    final PluginContainers d;
    private Plugin e;
    private HashMap<String, BroadcastReceiver> f = new HashMap();

    final String c(String str, int i, String str2, Intent intent) {
        Plugin x = this.b.x(str);
        String str3 = "ws001";
        StringBuilder stringBuilder;
        if (x == null) {
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("PACM: bindActivity: may be invalid plugin name or load plugin failed: plugin=");
                stringBuilder.append(str);
                LogDebug.h(str3, stringBuilder.toString());
            }
            return null;
        }
        ActivityInfo activity = x.i.i.getActivity(str2);
        StringBuilder stringBuilder2;
        if (activity == null) {
            if (LogDebug.a) {
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("PACM: bindActivity: activity not found: activity=");
                stringBuilder2.append(str2);
                PluginServiceManager.a(str3, stringBuilder2.toString());
            }
            return null;
        }
        CharSequence c;
        if (activity.processName == null) {
            activity.processName = activity.applicationInfo.processName;
        }
        if (activity.processName == null) {
            activity.processName = activity.packageName;
        }
        if (activity.processName.contains(":p")) {
            c = this.d.c(activity, str, str2, i, intent, PluginStatusController.b(activity.processName));
        } else {
            c = this.d.b(activity, str, str2, i, intent);
        }
        if (TextUtils.isEmpty(c)) {
            if (LogDebug.a) {
                LogDebug.h(str3, "PACM: bindActivity: activity container is empty");
            }
            return null;
        }
        Class loadClass;
        if (LogDebug.a) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("PACM: bindActivity: lookup activity container: container=");
            stringBuilder.append(c);
            PluginServiceManager.a(str3, stringBuilder.toString());
        }
        try {
            loadClass = x.i.h.loadClass(str2);
        } catch (Throwable th) {
            LogRelease.c(str3, th.getMessage(), th);
            loadClass = null;
        }
        if (loadClass != null) {
            return c;
        }
        if (LogDebug.a) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("PACM: bindActivity: plugin activity class not found: c=");
            stringBuilder2.append(str2);
            LogDebug.h(str3, stringBuilder2.toString());
        }
        return null;
    }

    final Class<?> e(String str) {
        ActivityState l = this.d.l(str);
        String str2 = "ws001";
        if (l == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("use f.a, c=");
            stringBuilder.append(str);
            LogRelease.e(str2, stringBuilder.toString());
            return ForwardActivity.class;
        }
        String str3 = l.c;
        String str4 = l.d;
        boolean z = LogDebug.a;
        if (z) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("PACM: loadActivityClass in=");
            stringBuilder2.append(str);
            stringBuilder2.append(" target=");
            stringBuilder2.append(str4);
            stringBuilder2.append(" plugin=");
            stringBuilder2.append(str3);
            PluginServiceManager.a(str2, stringBuilder2.toString());
        }
        Plugin x = this.b.x(str3);
        Object obj = null;
        StringBuilder stringBuilder3;
        if (x == null) {
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append("load fail: c=");
            stringBuilder3.append(str);
            stringBuilder3.append(" p=");
            stringBuilder3.append(str3);
            stringBuilder3.append(" t=");
            stringBuilder3.append(str4);
            LogRelease.b(str2, stringBuilder3.toString());
            return null;
        }
        ClassLoader i = x.i();
        if (z) {
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append("PACM: loadActivityClass, plugin activity loader: in=");
            stringBuilder3.append(str);
            stringBuilder3.append(" activity=");
            stringBuilder3.append(str4);
            PluginServiceManager.a(str2, stringBuilder3.toString());
        }
        try {
            obj = i.loadClass(str4);
        } catch (Throwable th) {
            LogRelease.c(str2, th.getMessage(), th);
        }
        if (LogDebug.a) {
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("PACM: loadActivityClass, plugin activity loader: c=");
            stringBuilder4.append(obj);
            stringBuilder4.append(", loader=");
            stringBuilder4.append(i);
            PluginServiceManager.a(str2, stringBuilder4.toString());
        }
        return obj;
    }

    public IBinder queryBinder(String str, String str2) throws RemoteException {
        Plugin x = TextUtils.isEmpty(str) ? this.e : this.b.x(str);
        String str3 = "ws001";
        if (x == null) {
            LogRelease.b(str3, "q.b p i n");
            return null;
        }
        Loader loader = x.i;
        if (loader == null) {
            LogRelease.b(str3, "q.b p l i n");
            return null;
        }
        ProxyPlugin proxyPlugin = loader.n;
        if (proxyPlugin == null) {
            LogRelease.b(str3, "q.b p l b i n");
            return null;
        }
        IPlugin iPlugin = proxyPlugin.a;
        if (iPlugin == null) {
            LogRelease.b(str3, "q.b p l b p i n");
            return null;
        }
        IBinder query = iPlugin.query(str2);
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("PluginImpl.query: call plugin aidl: plugin=");
            stringBuilder.append(x.a.getName());
            stringBuilder.append(" binder.name=");
            stringBuilder.append(str2);
            stringBuilder.append(" binder.object=");
            stringBuilder.append(query);
            PluginServiceManager.a(str3, stringBuilder.toString());
        }
        return query;
    }

    public String allocActivityContainer(String str, int i, String str2, Intent intent) throws RemoteException {
        RePlugin.getConfig().d().onPrepareAllocPitActivity(intent);
        if (IPC.isUIProcess()) {
            i = -1;
        }
        String str3 = "ws001";
        if (TextUtils.isEmpty(str)) {
            Plugin plugin = this.e;
            if (plugin == null) {
                LogRelease.b(str3, "a.a.c p i n");
                return null;
            }
            str = plugin.a.getName();
        }
        String c = c(str, i, str2, intent);
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("PACM: eval plugin ");
            stringBuilder.append(str);
            stringBuilder.append(", target=");
            stringBuilder.append(str2);
            stringBuilder.append(", container=");
            stringBuilder.append(c);
            PluginServiceManager.a(str3, stringBuilder.toString());
        }
        return c;
    }

    PluginProcessPer(Context context, PmBase pmBase, int i, HashSet<String> hashSet) {
        this.a = context;
        this.b = pmBase;
        this.c = new PluginServiceServer(context);
        PluginContainers pluginContainers = new PluginContainers();
        this.d = pluginContainers;
        pluginContainers.i(i, hashSet);
    }

    private void f(Intent intent, boolean z) throws RemoteException {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("sendIntent pr=");
            stringBuilder.append(IPC.getCurrentProcessName());
            stringBuilder.append(" intent=");
            stringBuilder.append(intent);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        intent.setExtrasClassLoader(PluginProcessPer.class.getClassLoader());
        if (z) {
            LocalBroadcastHelper.a(this.a, intent);
        } else {
            PluginUtils.a(this.a).c(intent);
        }
    }

    public String dumpServices() {
        try {
            IPluginServiceServer fetchServiceServer = fetchServiceServer();
            if (fetchServiceServer != null) {
                try {
                    return fetchServiceServer.dump();
                } catch (Throwable th) {
                    LogRelease.c("ws001", "psc.sts: pss e", th);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void releaseBinder() throws RemoteException {
        if (LogDebug.a) {
            PluginServiceManager.a("ws001", "PluginImpl.releaseBinder");
        }
        RePlugin.getConfig().d().onBinderReleased();
    }

    final void d(Plugin plugin) {
        this.e = plugin;
    }

    public String dumpActivities() {
        return this.d.e();
    }

    public IPluginServiceServer fetchServiceServer() throws RemoteException {
        return this.c.j();
    }

    public void onReceive(String str, String str2, Intent intent) {
        PluginReceiverHelper.a(str, str2, this.f, intent);
    }

    public void sendIntent(Intent intent) throws RemoteException {
        f(intent, false);
    }

    public void sendIntentSync(Intent intent) throws RemoteException {
        f(intent, true);
    }

    public int sumActivities() throws RemoteException {
        return ActivityController.a();
    }
}