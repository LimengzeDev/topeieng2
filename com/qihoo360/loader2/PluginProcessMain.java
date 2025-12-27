package com.qihoo360.loader2;

import android.content.Intent;
import android.os.IBinder;
import android.os.IBinder.DeathRecipient;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.alibaba.android.arouter.thread.CancelableCountDownLatch;
import com.qihoo360.i.IPluginManager;
import com.qihoo360.loader2.IPlugin.Stub;
import com.qihoo360.replugin.base.IPC;
import com.qihoo360.replugin.component.ComponentList;
import com.qihoo360.replugin.component.process.PluginProcessHost;
import com.qihoo360.replugin.component.provider.PluginProviderHelper;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.helper.LogRelease;
import com.qihoo360.replugin.model.PluginInfo;
import com.qihoo360.replugin.packages.PluginManagerProxy;
import com.qihoo360.replugin.packages.PluginManagerServer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class PluginProcessMain {
    public static final String a = "PluginProcessMain";
    private static IPluginHost b;
    private static IPluginHost c;
    static HashMap<String, IBinder> d = new HashMap();
    private static final Map<String, ProcessClientRecord> e = new HashMap();
    private static final ReentrantReadWriteLock f = new ReentrantReadWriteLock();
    private static final Object g = new Object();
    private static boolean h;
    private static long i;

    private interface Action<T> {
        T call();
    }

    /* renamed from: com.qihoo360.loader2.PluginProcessMain$10 */
    static class AnonymousClass10 implements Action<String> {
        final /* synthetic */ int a;

        /* renamed from: a */
        public String call() {
            for (ProcessClientRecord processClientRecord : PluginProcessMain.e.values()) {
                if (processClientRecord.c == this.a) {
                    if (PluginProcessMain.z(processClientRecord)) {
                        return processClientRecord.a;
                    }
                }
            }
            return null;
        }

        AnonymousClass10(int i) {
            this.a = i;
        }
    }

    /* renamed from: com.qihoo360.loader2.PluginProcessMain$4 */
    static class AnonymousClass4 implements Action<Map<String, ProcessClientRecord>> {
        final /* synthetic */ String a;

        /* renamed from: a */
        public Map<String, ProcessClientRecord> call() {
            HashMap hashMap = new HashMap();
            for (ProcessClientRecord processClientRecord : PluginProcessMain.e.values()) {
                if (!TextUtils.isEmpty(this.a)) {
                    if (!TextUtils.equals(processClientRecord.a, this.a)) {
                    }
                }
                hashMap.put(processClientRecord.a, processClientRecord);
            }
            return hashMap;
        }

        AnonymousClass4(String str) {
            this.a = str;
        }
    }

    /* renamed from: com.qihoo360.loader2.PluginProcessMain$5 */
    static class AnonymousClass5 implements Action<Map<String, ProcessClientRecord>> {
        final /* synthetic */ String a;

        /* renamed from: a */
        public Map<String, ProcessClientRecord> call() {
            HashMap cancelableCountDownLatch = new CancelableCountDownLatch(16);
            for (ProcessClientRecord processClientRecord : PluginProcessMain.e.values()) {
                if (TextUtils.equals(processClientRecord.b, this.a)) {
                    cancelableCountDownLatch.put(processClientRecord.a, processClientRecord);
                }
            }
            return cancelableCountDownLatch;
        }

        AnonymousClass5(String str) {
            this.a = str;
        }
    }

    /* renamed from: com.qihoo360.loader2.PluginProcessMain$6 */
    static class AnonymousClass6 implements Action<Boolean> {
        final /* synthetic */ String a;

        /* renamed from: a */
        public Boolean call() {
            return Boolean.valueOf(PluginProcessMain.z((ProcessClientRecord) PluginProcessMain.e.get(this.a)));
        }

        AnonymousClass6(String str) {
            this.a = str;
        }
    }

    /* renamed from: com.qihoo360.loader2.PluginProcessMain$9 */
    static class AnonymousClass9 implements Action<Integer> {
        final /* synthetic */ String a;

        /* renamed from: a */
        public Integer call() {
            ProcessClientRecord processClientRecord = (ProcessClientRecord) PluginProcessMain.e.get(this.a);
            return (processClientRecord == null || !PluginProcessMain.z(processClientRecord)) ? Integer.valueOf(-1) : Integer.valueOf(processClientRecord.c);
        }

        AnonymousClass9(String str) {
            this.a = str;
        }
    }

    public interface DiedAction {
        void onDied();
    }

    private static final class ProcessClientRecord implements DeathRecipient {
        String a;
        String b;
        int c;
        int d;
        IBinder e;
        IPluginClient f;
        PluginManagerServer g;

        public ProcessClientRecord(String str, String str2, int i, int i2, IBinder iBinder, IPluginClient iPluginClient, PluginManagerServer pluginManagerServer) {
            this.a = str;
            this.b = str2;
            this.c = i;
            this.d = i2;
            this.e = iBinder;
            this.f = iPluginClient;
            this.g = pluginManagerServer;
        }

        public String toString() {
            if (!LogDebug.a) {
                return super.toString();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(super.toString());
            stringBuilder.append(" {name=");
            stringBuilder.append(this.a);
            stringBuilder.append(" plugin=");
            stringBuilder.append(this.b);
            stringBuilder.append(" pid=");
            stringBuilder.append(this.c);
            stringBuilder.append(" index=");
            stringBuilder.append(this.d);
            stringBuilder.append(" binder=");
            stringBuilder.append(this.e);
            stringBuilder.append(" client=");
            stringBuilder.append(this.f);
            stringBuilder.append("}");
            return stringBuilder.toString();
        }

        public IPluginClient a() {
            return this.f;
        }

        public void binderDied() {
            PluginProcessMain.w(this);
        }
    }

    static final String p() {
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        Iterator it = e.values().iterator();
        while (true) {
            int i = 0;
            if (!it.hasNext()) {
                break;
            }
            try {
                IPluginClient a = ((ProcessClientRecord) it.next()).a();
                if (a != null) {
                    String dumpActivities = a.dumpActivities();
                    if (!TextUtils.isEmpty(dumpActivities)) {
                        JSONArray uniqueKeyTreeMap = new UniqueKeyTreeMap(dumpActivities);
                        int length = uniqueKeyTreeMap.length();
                        if (length > 0) {
                            for (int i2 = 0; i2 < length; i2++) {
                                jSONArray.put(uniqueKeyTreeMap.getJSONObject(i2));
                            }
                        }
                    }
                    String dumpServices = a.dumpServices();
                    if (!TextUtils.isEmpty(dumpServices)) {
                        JSONArray uniqueKeyTreeMap2 = new UniqueKeyTreeMap(dumpServices);
                        int length2 = uniqueKeyTreeMap2.length();
                        if (length2 > 0) {
                            while (i < length2) {
                                jSONArray2.put(uniqueKeyTreeMap2.getJSONObject(i));
                                i++;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        JSONArray jSONArray3 = new JSONArray();
        List<PluginInfo> c = MP.c(false);
        if (c != null) {
            for (PluginInfo pluginInfo : c) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(pluginInfo.getName(), pluginInfo.toString());
                    jSONArray3.put(jSONObject);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(IPluginManager.KEY_ACTIVITY, jSONArray);
            jSONObject2.put("service", jSONArray2);
            jSONObject2.put(IPluginManager.KEY_PLUGIN, jSONArray3);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject2.toString();
    }

    static final void l(final DiedAction diedAction) {
        void b = PluginManager.b(PMF.d());
        String str = "ws001";
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("host binder = ");
            stringBuilder.append(b);
            PluginServiceManager.a(str, stringBuilder.toString());
        }
        if (b == null) {
            LogRelease.b(str, "p.p fhb fail");
            System.exit(1);
        }
        try {
            b.linkToDeath(new DeathRecipient() {
                public void binderDied() {
                    LogRelease.d("ws001", "p.p d, p.h s n");
                    if (PluginManager.c()) {
                        LogRelease.d("ws000", "p p e, pp q n");
                        System.exit(0);
                    }
                    PluginProcessMain.c = null;
                    PluginManagerProxy.c();
                    DiedAction diedAction = diedAction;
                    if (diedAction != null) {
                        diedAction.onDied();
                    }
                }
            }, 0);
        } catch (RemoteException e) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("p.p p.h l2a: ");
            stringBuilder2.append(e.getMessage());
            LogRelease.c(str, stringBuilder2.toString(), e);
            System.exit(1);
        }
        c = Stub.a(b);
        if (LogDebug.a) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("host binder.i = ");
            stringBuilder3.append(c);
            PluginServiceManager.a(str, stringBuilder3.toString());
        }
        try {
            PluginManagerProxy.b(c);
            PluginManagerProxy.j();
        } catch (RemoteException e2) {
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("p.p p.h l3a: ");
            stringBuilder4.append(e2.getMessage());
            LogRelease.c(str, stringBuilder4.toString(), e2);
            System.exit(1);
        }
        PMF.b.d();
    }

    private static <T> T D(Action<T> action) {
        String str = "%s(%sms@%s) READING DONE";
        long currentTimeMillis = System.currentTimeMillis();
        try {
            ReentrantReadWriteLock reentrantReadWriteLock = f;
            reentrantReadWriteLock.readLock().lock();
            boolean z = LogDebug.a;
            if (z) {
                Log.d(a, String.format("%s(%sms@%s) READING", new Object[]{Thread.currentThread().getStackTrace()[3], Long.valueOf(System.currentTimeMillis() - currentTimeMillis), Thread.currentThread()}));
            }
            Object call = action.call();
            reentrantReadWriteLock.readLock().unlock();
            if (z) {
                Log.d(a, String.format(str, new Object[]{Thread.currentThread().getStackTrace()[3], Long.valueOf(System.currentTimeMillis() - currentTimeMillis), Thread.currentThread()}));
            }
            return call;
        } catch (Throwable th) {
            f.readLock().unlock();
            if (LogDebug.a) {
                Log.d(a, String.format(str, new Object[]{Thread.currentThread().getStackTrace()[3], Long.valueOf(System.currentTimeMillis() - currentTimeMillis), Thread.currentThread()}));
            }
        }
    }

    private static <T> T I(Action<T> action) {
        String str = "%s(%sms@%s) WRITING DONE";
        long currentTimeMillis = System.currentTimeMillis();
        try {
            ReentrantReadWriteLock reentrantReadWriteLock = f;
            reentrantReadWriteLock.writeLock().lock();
            boolean z = LogDebug.a;
            if (z) {
                Log.d(a, String.format("%s(%sms@%s) WRITING", new Object[]{Thread.currentThread().getStackTrace()[3], Long.valueOf(System.currentTimeMillis() - currentTimeMillis), Thread.currentThread()}));
            }
            Object call = action.call();
            reentrantReadWriteLock.writeLock().unlock();
            if (z) {
                Log.d(a, String.format(str, new Object[]{Thread.currentThread().getStackTrace()[3], Long.valueOf(System.currentTimeMillis() - currentTimeMillis), Thread.currentThread()}));
            }
            return call;
        } catch (Throwable th) {
            f.writeLock().unlock();
            if (LogDebug.a) {
                Log.d(a, String.format(str, new Object[]{Thread.currentThread().getStackTrace()[3], Long.valueOf(System.currentTimeMillis() - currentTimeMillis), Thread.currentThread()}));
            }
        }
    }

    static final long r() {
        long j;
        synchronized (g) {
            if (!h) {
                h = true;
                if (IPC.isPersistentProcess()) {
                    i = System.currentTimeMillis();
                    if (LogDebug.a) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("generate cookie: ");
                        stringBuilder.append(i);
                        PluginServiceManager.a("ws001", stringBuilder.toString());
                    }
                }
            }
            j = i;
        }
        return j;
    }

    public static final IPluginHost t() {
        IPluginHost iPluginHost = b;
        if (iPluginHost != null) {
            return iPluginHost;
        }
        if (c == null) {
            if (LogDebug.a) {
                if (IPC.isPersistentProcess()) {
                    String str = "插件框架未正常初始化";
                    PluginProviderHelper.c("ws001", str);
                    throw new UniqueKeyTreeMap(str);
                }
            }
            k();
        }
        return c;
    }

    @Deprecated
    static final int f(String str, int i) {
        if (!"ui".equals(str)) {
            if (i != -1) {
                if (PluginProcessHost.a(i)) {
                    return i;
                }
                if (PluginStatusController.b(str) != 0) {
                    return StubProcessManager.c(str);
                }
                if (LogDebug.a) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("alloc process: plugin not found: name=");
                    stringBuilder.append(str);
                    PluginServiceManager.a("ws001", stringBuilder.toString());
                }
                return IPluginManager.PROCESS_AUTO;
            }
        }
        return -1;
    }

    private static void E(Map<String, ProcessClientRecord> map, Intent intent, boolean z) {
        for (ProcessClientRecord processClientRecord : map.values()) {
            if (z(processClientRecord)) {
                if (z) {
                    try {
                        processClientRecord.f.sendIntentSync(intent);
                    } catch (Throwable th) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("p.p sic e: ");
                        stringBuilder.append(th.getMessage());
                        LogRelease.c("ws001", stringBuilder.toString(), th);
                    }
                } else {
                    processClientRecord.f.sendIntent(intent);
                }
            }
        }
    }

    static final String i(int i, String str, int i2, IBinder iBinder, IPluginClient iPluginClient, String str2, PluginManagerServer pluginManagerServer) {
        str2 = q(i, i2, iBinder, iPluginClient, str2);
        final ProcessClientRecord processClientRecord = new ProcessClientRecord(str, str2, i, i2, iBinder, iPluginClient, pluginManagerServer);
        try {
            processClientRecord.e.linkToDeath(processClientRecord, 0);
        } catch (Throwable th) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("ap l2d: ");
            stringBuilder.append(th.getMessage());
            LogRelease.c("ws001", stringBuilder.toString(), th);
        }
        I(new Action<Void>() {
            /* renamed from: a */
            public Void call() {
                Map c = PluginProcessMain.e;
                ProcessClientRecord processClientRecord = processClientRecord;
                c.put(processClientRecord.a, processClientRecord);
                return null;
            }
        });
        return str2;
    }

    private static final String q(int i, int i2, IBinder iBinder, IPluginClient iPluginClient, String str) {
        if (i2 == -1) {
            return "ui";
        }
        if (PluginProcessHost.a(i2)) {
            return v(i2);
        }
        return PluginManager.d(i2) ? StubProcessManager.g(i, i2, iBinder, iPluginClient, str) : null;
    }

    static final ComponentList s(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        return TextUtils.equals(str, IPC.getCurrentProcessName()) ? IPC.getCurrentProcessId() : ((Integer) D(new UniqueKeyTreeMap(str))).intValue();
    }

    static final void F(String str, Intent intent, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            E((Map) D(new UniqueKeyTreeMap(str)), intent, z);
        }
    }

    static final String u(int i) {
        return i == IPC.getCurrentProcessId() ? IPC.getCurrentProcessName() : (String) D(new CancelableCountDownLatch(i));
    }

    private static final void w(ProcessClientRecord processClientRecord) {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("plugin process has died: plugin=");
            stringBuilder.append(processClientRecord.b);
            stringBuilder.append(" index=");
            stringBuilder.append(processClientRecord.d);
            stringBuilder.append(" pid=");
            stringBuilder.append(processClientRecord.c);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        x(processClientRecord);
    }

    private static final void x(final ProcessClientRecord processClientRecord) {
        if (processClientRecord != null) {
            I(new Action<Void>() {
                /* renamed from: a */
                public Void call() {
                    ProcessClientRecord processClientRecord = (ProcessClientRecord) PluginProcessMain.e.get(processClientRecord.a);
                    if (processClientRecord == processClientRecord) {
                        PluginProcessMain.e.remove(processClientRecord.a);
                    }
                    return null;
                }
            });
            StubProcessManager.n(processClientRecord.e);
            processClientRecord.g.A(processClientRecord.a);
        }
    }

    static final void y(IPluginHost iPluginHost) {
        b = iPluginHost;
        try {
            PluginManagerProxy.b(iPluginHost);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    static final boolean A(String str) {
        return TextUtils.isEmpty(str) ? false : ((Boolean) D(new UniqueKeyTreeMap(str))).booleanValue();
    }

    static final void G(String str, Intent intent, boolean z) {
        E((Map) D(new UniqueKeyTreeMap(str)), intent, z);
    }

    static final IPluginClient B(final String str, final int i, final PluginBinderInfo pluginBinderInfo) {
        return (IPluginClient) D(new Action<IPluginClient>() {
            /* renamed from: a */
            public IPluginClient call() {
                for (ProcessClientRecord processClientRecord : PluginProcessMain.e.values()) {
                    int i = i;
                    if (i == -1) {
                        if (TextUtils.equals(processClientRecord.b, "ui")) {
                        }
                    } else if (PluginProcessHost.a(i)) {
                        if (TextUtils.equals(processClientRecord.b, PluginProcessMain.v(i))) {
                        }
                    } else if (TextUtils.equals(processClientRecord.b, str)) {
                    }
                    if (!PluginProcessMain.z(processClientRecord) || !processClientRecord.e.pingBinder()) {
                        return null;
                    }
                    PluginBinderInfo pluginBinderInfo = pluginBinderInfo;
                    pluginBinderInfo.b = processClientRecord.c;
                    pluginBinderInfo.c = processClientRecord.d;
                    return processClientRecord.f;
                }
                return null;
            }
        });
    }

    static final IPluginClient C(final int i, final PluginBinderInfo pluginBinderInfo) {
        return (IPluginClient) D(new Action<IPluginClient>() {
            /* renamed from: a */
            public IPluginClient call() {
                for (ProcessClientRecord processClientRecord : PluginProcessMain.e.values()) {
                    if (processClientRecord.c == i) {
                        if (!PluginProcessMain.z(processClientRecord) || !processClientRecord.e.pingBinder()) {
                            return null;
                        }
                        PluginBinderInfo pluginBinderInfo = pluginBinderInfo;
                        pluginBinderInfo.b = processClientRecord.c;
                        pluginBinderInfo.c = processClientRecord.d;
                        return processClientRecord.f;
                    }
                }
                return null;
            }
        });
    }

    static final int H(int i) {
        return StubProcessManager.o(i);
    }

    static final boolean g(int i, int i2, String str, String str2, String str3) {
        return StubProcessManager.d(i, i2, str, str2, str3);
    }

    static final void h(int i, IBinder iBinder) {
        StubProcessManager.e(i, iBinder);
    }

    static final boolean j(int i, int i2, String str, String str2) {
        return StubProcessManager.f(i, i2, str, str2);
    }

    static final void k() {
        l(null);
    }

    static final boolean m(int i, int i2, String str, String str2, String str3) {
        return StubProcessManager.i(i, i2, str, str2, str3);
    }

    static final void n(int i, IBinder iBinder) {
        StubProcessManager.j(i, iBinder);
    }

    static final boolean o(int i, int i2, String str, String str2) {
        return StubProcessManager.k(i, i2, str, str2);
    }

    private static String v(int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(":p");
        stringBuilder.append(i + 100);
        return stringBuilder.toString();
    }

    private static boolean z(ProcessClientRecord processClientRecord) {
        if (processClientRecord != null) {
            IBinder iBinder = processClientRecord.e;
            if (!(iBinder == null || processClientRecord.f == null || !iBinder.isBinderAlive())) {
                return true;
            }
        }
        return false;
    }
}