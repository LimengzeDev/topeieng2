package com.qihoo360.replugin.packages;

import android.os.RemoteException;
import android.text.TextUtils;
import com.qihoo360.loader2.IPluginHost;
import com.qihoo360.loader2.MP;
import com.qihoo360.replugin.base.IPC;
import com.qihoo360.replugin.component.provider.PluginProviderHelper;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.helper.LogRelease;
import com.qihoo360.replugin.model.PluginInfo;
import java.util.List;

public class PluginManagerProxy {
    private static IPluginManagerServer a;
    private static boolean b;
    private static PluginRunningList c;

    public static void m(String str, String str2, int i, boolean z) throws RemoteException {
        PluginInfo b = MP.b(str, false);
        if (b != null) {
            if (b.isUsed() == z) {
                if (LogDebug.a) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("updateUsedIfNeeded: pi.isUsed == used, ignore. used=");
                    stringBuilder.append(z);
                    stringBuilder.append("; pn=");
                    stringBuilder.append(str);
                    LogDebug.e("PluginManagerClient", stringBuilder.toString());
                }
                return;
            }
            IPluginManagerServer iPluginManagerServer = a;
            if (iPluginManagerServer == null) {
                LogRelease.b("ws001", "pmc.uuin: s=null");
            } else {
                iPluginManagerServer.updateUsedNew(str, str2, i, z);
            }
        }
    }

    public static String[] e(String str) {
        IPluginManagerServer iPluginManagerServer = a;
        if (iPluginManagerServer != null) {
            try {
                str = iPluginManagerServer.getRunningProcessesByPlugin(str);
                return str;
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        return c.d(str) ? new String[]{c.b} : new String[0];
    }

    public static boolean g(String str, String str2) throws RemoteException {
        if (TextUtils.equals(str2, IPC.getCurrentProcessName())) {
            return c.d(str);
        }
        IPluginManagerServer iPluginManagerServer = a;
        if (iPluginManagerServer != null) {
            return iPluginManagerServer.isPluginRunning(str, str2);
        }
        LogRelease.b("ws001", "pmp.iprip: s=null");
        return false;
    }

    public static int a(String str) {
        c.a(str);
        IPluginManagerServer iPluginManagerServer = a;
        if (iPluginManagerServer == null) {
            return;
        }
        try {
            PluginRunningList pluginRunningList = c;
            iPluginManagerServer.addToRunningPlugins(pluginRunningList.b, pluginRunningList.c, str);
            return;
        } catch (RemoteException e) {
            e.printStackTrace();
            return;
        }
    }

    public static void b(IPluginHost iPluginHost) throws RemoteException {
        if (a != null) {
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("connectToServer: Already connected! host=");
                stringBuilder.append(a);
                PluginProviderHelper.c("PluginManagerClient", stringBuilder.toString());
            }
            return;
        }
        a = iPluginHost.fetchManagerServer();
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:? A:{SYNTHETIC, RETURN} */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0017  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static PluginRunningList d() {
        PluginRunningList pluginRunningList;
        if (a != null) {
            try {
                pluginRunningList = new PluginRunningList(a.getRunningPlugins());
            } catch (RemoteException e) {
                e.printStackTrace();
            }
            return pluginRunningList != null ? new PluginRunningList(c) : pluginRunningList;
        }
        pluginRunningList = null;
        if (pluginRunningList != null) {
        }
    }

    public static boolean f(String str) throws RemoteException {
        if (c.d(str)) {
            return true;
        }
        IPluginManagerServer iPluginManagerServer = a;
        if (iPluginManagerServer != null) {
            return iPluginManagerServer.isPluginRunning(str, null);
        }
        LogRelease.b("ws001", "pmp.ipr: s=null");
        return false;
    }

    public static void j() throws RemoteException {
        if (!b && c.c()) {
            a.syncRunningPlugins(c);
            b = true;
        }
    }

    static {
        PluginRunningList pluginRunningList = new PluginRunningList();
        c = pluginRunningList;
        pluginRunningList.e(IPC.getCurrentProcessName(), IPC.getCurrentProcessId());
    }

    public static void c() {
        a = null;
        b = false;
    }

    public static List<PluginInfo> h() throws RemoteException {
        return a.load();
    }

    public static List<PluginInfo> i(List<PluginInfo> list) throws RemoteException {
        return a.preInstallBuiltins(list);
    }

    public static List<PluginInfo> k() throws RemoteException {
        return a.load();
    }

    public static void l(String str, int i, String str2) throws RemoteException {
        a.updateTP(str, i, str2);
    }
}