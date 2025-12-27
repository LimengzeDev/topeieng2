package com.qihoo360.loader2;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.RemoteException;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.alibaba.android.arouter.thread.CancelableCountDownLatch;
import com.alibaba.android.arouter.utils.Consts;
import com.qihoo360.loader.utils.ProcessLocker;
import com.qihoo360.replugin.IHostBinderFetcher;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.RePluginInternal;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.helper.LogRelease;
import com.qihoo360.replugin.model.PluginInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class MP {
    static volatile HashMap<String, String> a;

    public static final class PluginBinder {
        public final String a;
        public final String b;
        public final int c;
        public final IBinder d;

        PluginBinder(String str, String str2, int i, IBinder iBinder) {
            this.a = str;
            this.b = str2;
            this.d = iBinder;
            this.c = i;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x0109  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0108 A:{RETURN} */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0108 A:{RETURN} */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0109  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final PluginBinder a(String str, int i, String str2) {
        IBinder iBinder;
        Throwable th;
        StringBuilder stringBuilder;
        String str3 = "ws001";
        if (LogDebug.a) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("MP.fetchPluginBinder ... plugin=");
            stringBuilder2.append(str);
            stringBuilder2.append(" binder.name=");
            stringBuilder2.append(str2);
            PluginServiceManager.a(str3, stringBuilder2.toString());
        }
        if (RePlugin.getConfig().i()) {
            String str4;
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            int length = stackTrace.length;
            int i2 = 0;
            String str5 = "";
            while (true) {
                str4 = ":";
                if (i2 >= length) {
                    break;
                }
                StackTraceElement stackTraceElement = stackTrace[i2];
                if (!stackTraceElement.isNativeMethod()) {
                    String className = stackTraceElement.getClassName();
                    String methodName = stackTraceElement.getMethodName();
                    String fileName = stackTraceElement.getFileName();
                    int lineNumber = stackTraceElement.getLineNumber();
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(str5);
                    stringBuilder3.append(className);
                    stringBuilder3.append(Consts.DOT);
                    stringBuilder3.append(methodName);
                    stringBuilder3.append("(");
                    stringBuilder3.append(fileName);
                    stringBuilder3.append(str4);
                    stringBuilder3.append(lineNumber);
                    stringBuilder3.append(")\n");
                    str5 = stringBuilder3.toString();
                }
                i2++;
            }
            if (a == null) {
                a = new HashMap();
            }
            HashMap hashMap = a;
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append(str);
            stringBuilder4.append(str4);
            stringBuilder4.append(str2);
            hashMap.put(stringBuilder4.toString(), str5);
        }
        PluginBinderInfo cancelableCountDownLatch = new CancelableCountDownLatch(4);
        IBinder queryBinder;
        try {
            IPluginClient i3 = i(str, i, cancelableCountDownLatch);
            if (i3 == null) {
                LogRelease.b(str3, "mp.f.p.b: s c fail");
                return null;
            }
            queryBinder = i3.queryBinder(str, str2);
            try {
                if (LogDebug.a) {
                    StringBuilder stringBuilder5 = new StringBuilder();
                    stringBuilder5.append("MP.fetchPluginBinder binder.object=");
                    stringBuilder5.append(queryBinder);
                    stringBuilder5.append(" pid=");
                    stringBuilder5.append(cancelableCountDownLatch.b);
                    PluginServiceManager.a(str3, stringBuilder5.toString());
                }
                if (queryBinder != null) {
                    PluginProcessMain.t().regPluginBinder(cancelableCountDownLatch, queryBinder);
                }
            } catch (Throwable th2) {
                Throwable th3 = th2;
                iBinder = queryBinder;
                th = th3;
                stringBuilder = new StringBuilder();
                stringBuilder.append("mp.f.p.b: p=");
                stringBuilder.append(cancelableCountDownLatch.b);
                LogRelease.c(str3, stringBuilder.toString(), th);
                queryBinder = iBinder;
                if (queryBinder == null) {
                }
            }
            return queryBinder == null ? null : new PluginBinder(str, str2, cancelableCountDownLatch.b, queryBinder);
        } catch (Throwable th4) {
            th = th4;
            iBinder = null;
            stringBuilder = new StringBuilder();
            stringBuilder.append("mp.f.p.b: p=");
            stringBuilder.append(cancelableCountDownLatch.b);
            LogRelease.c(str3, stringBuilder.toString(), th);
            queryBinder = iBinder;
            if (queryBinder == null) {
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0054 A:{SYNTHETIC, Splitter: B:13:0x0054} */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x007f A:{Catch:{ all -> 0x0090 }} */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x008c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final PluginInfo f(String str) {
        ProcessLocker processLocker;
        Throwable th;
        PluginInfo pluginDownloaded;
        boolean z = LogDebug.a;
        String str2 = "ws001";
        if (z) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("MP.pluginDownloaded ... path=");
            stringBuilder.append(str);
            PluginServiceManager.a(str2, stringBuilder.toString());
        }
        if (str != null) {
            StringBuilder stringBuilder2;
            try {
                File uniqueKeyTreeMap = new UniqueKeyTreeMap(str);
                String name = uniqueKeyTreeMap.getName();
                String parent = uniqueKeyTreeMap.getParent();
                if (name.startsWith("p-n-")) {
                    Context b = RePluginInternal.b();
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(name);
                    stringBuilder3.append(".lock");
                    processLocker = new ProcessLocker(b, parent, stringBuilder3.toString());
                    if (processLocker != null) {
                        try {
                            if (!processLocker.a() && z) {
                                stringBuilder2 = new StringBuilder();
                                stringBuilder2.append("MP.pluginDownloaded ... lock file + ");
                                stringBuilder2.append(str);
                                stringBuilder2.append(" failed! ");
                                PluginServiceManager.a(str2, stringBuilder2.toString());
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                stringBuilder2 = new StringBuilder();
                                stringBuilder2.append("mp.pded: ");
                                stringBuilder2.append(th.getMessage());
                                LogRelease.c(str2, stringBuilder2.toString(), th);
                                return null;
                            } finally {
                                if (processLocker != null) {
                                    processLocker.c();
                                }
                            }
                        }
                    }
                    pluginDownloaded = PluginProcessMain.t().pluginDownloaded(str);
                    if (pluginDownloaded != null) {
                        RePlugin.getConfig().d().onInstallPluginSucceed(pluginDownloaded);
                    }
                    if (processLocker != null) {
                        processLocker.c();
                    }
                    return pluginDownloaded;
                }
            } catch (Throwable th3) {
                th = th3;
                processLocker = null;
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("mp.pded: ");
                stringBuilder2.append(th.getMessage());
                LogRelease.c(str2, stringBuilder2.toString(), th);
                return null;
            }
        }
        processLocker = null;
        if (processLocker != null) {
        }
        pluginDownloaded = PluginProcessMain.t().pluginDownloaded(str);
        if (pluginDownloaded != null) {
        }
        if (processLocker != null) {
        }
        return pluginDownloaded;
    }

    public static final List<PluginInfo> c(boolean z) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        HashMap hashMap = PluginTable.a;
        synchronized (hashMap) {
            for (Object obj : hashMap.values()) {
                Object obj2;
                String path = obj2.getPath();
                if (!hashSet.contains(path)) {
                    hashSet.add(path);
                    if (z) {
                        obj2 = (PluginInfo) obj2.clone();
                    }
                    arrayList.add(obj2);
                }
            }
        }
        return arrayList;
    }

    public static final void h(PluginBinder pluginBinder) {
        StringBuilder stringBuilder;
        boolean z = LogDebug.a;
        String str = "ws001";
        if (z) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("MP.releasePluginBinder ... pid=");
            stringBuilder.append(pluginBinder.c);
            stringBuilder.append(" binder=");
            stringBuilder.append(pluginBinder.d);
            PluginServiceManager.a(str, stringBuilder.toString());
        }
        if (z && a != null) {
            HashMap hashMap = a;
            stringBuilder = new StringBuilder();
            stringBuilder.append(pluginBinder.a);
            stringBuilder.append(":");
            stringBuilder.append(pluginBinder.b);
            hashMap.remove(stringBuilder.toString());
        }
        PluginBinderInfo cancelableCountDownLatch = new CancelableCountDownLatch(4);
        cancelableCountDownLatch.b = pluginBinder.c;
        try {
            PluginProcessMain.t().unregPluginBinder(cancelableCountDownLatch, pluginBinder.d);
        } catch (Throwable th) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("mp.r.p.b: ");
            stringBuilder2.append(th.getMessage());
            LogRelease.c(str, stringBuilder2.toString(), th);
        }
    }

    public static final boolean g(String str) {
        boolean z = LogDebug.a;
        String str2 = "ws001";
        if (z) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("MP.pluginUninstall ... pluginName=");
            stringBuilder.append(str);
            PluginServiceManager.a(str2, stringBuilder.toString());
        }
        PluginInfo b = b(str, true);
        StringBuilder stringBuilder2;
        if (b == null) {
            if (z) {
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Not installed. pluginName=");
                stringBuilder2.append(str);
                PluginServiceManager.a(str2, stringBuilder2.toString());
            }
            return true;
        }
        try {
            return PluginProcessMain.t().pluginUninstalled(b);
        } catch (Throwable th) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("uninstall. error: ");
            stringBuilder2.append(th.getMessage());
            LogRelease.c(str2, stringBuilder2.toString(), th);
            return false;
        }
    }

    /* JADX WARNING: Missing block: B:10:0x0016, code:
            return r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final PluginInfo b(String str, boolean z) {
        HashMap hashMap = PluginTable.a;
        synchronized (hashMap) {
            PluginInfo pluginInfo = (PluginInfo) hashMap.get(str);
            if (!z || pluginInfo == null) {
            } else {
                pluginInfo = (PluginInfo) pluginInfo.clone();
                return pluginInfo;
            }
        }
    }

    public static int d(String str) throws RemoteException {
        return PluginProcessMain.t().getTaskAffinityGroupIndex(str);
    }

    public static final void e(String str, IHostBinderFetcher iHostBinderFetcher) {
        PMF.b.t(str, iHostBinderFetcher);
    }

    public static final IPluginClient i(String str, int i, PluginBinderInfo pluginBinderInfo) throws RemoteException {
        try {
            return PluginProcessMain.t().startPluginProcess(str, i, pluginBinderInfo);
        } catch (DeadObjectException unused) {
            return null;
        }
    }
}