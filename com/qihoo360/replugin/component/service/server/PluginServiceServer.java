package com.qihoo360.replugin.component.service.server;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.Intent.FilterComparison;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import com.qihoo360.i.Factory;
import com.qihoo360.i.IPluginManager;
import com.qihoo360.loader2.PluginStatusController;
import com.qihoo360.loader2.mgr.IServiceConnection;
import com.qihoo360.mobilesafe.core.BuildConfig;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.base.IPC;
import com.qihoo360.replugin.base.ThreadUtils;
import com.qihoo360.replugin.component.ComponentList;
import com.qihoo360.replugin.component.provider.PluginProviderHelper;
import com.qihoo360.replugin.helper.JSONHelper;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.helper.LogRelease;
import com.qihoo360.replugin.utils.basic.ArrayMap;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Map.Entry;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONObject;

public class PluginServiceServer {
    private static final byte[] i = new byte[0];
    private final Context a;
    private final Stub b;
    private Method c;
    final ArrayMap<Integer, ProcessRecord> d = new ArrayMap();
    final ArrayMap<IBinder, ArrayList<ConnectionBindRecord>> e = new ArrayMap();
    private final ArrayMap<ComponentName, ServiceRecord> f = new ArrayMap();
    private final ArrayMap<FilterComparison, ServiceRecord> g = new ArrayMap();
    private Handler h = new Handler(this, Looper.getMainLooper()) {
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 1) {
                Intent intent = (Intent) message.getData().getParcelable("intent");
                ServiceRecord serviceRecord = (ServiceRecord) message.obj;
                if (intent != null && serviceRecord != null) {
                    serviceRecord.f.onStartCommand(intent, 0, 0);
                } else if (LogDebug.a) {
                    PluginProviderHelper.c("ws001", "pss.onStartCommand fail.");
                }
            }
        }
    };

    class Stub extends com.qihoo360.replugin.component.service.server.IPluginServiceServer.Stub {
        public int bindService(Intent intent, IServiceConnection iServiceConnection, int i, Messenger messenger) throws RemoteException {
            int e;
            synchronized (PluginServiceServer.i) {
                e = PluginServiceServer.this.e(intent, iServiceConnection, i, messenger);
            }
            return e;
        }

        public String dump() throws RemoteException {
            String c;
            synchronized (PluginServiceServer.i) {
                c = PluginServiceServer.this.h();
            }
            return c;
        }

        public ComponentName startService(Intent intent, Messenger messenger) throws RemoteException {
            ComponentName u;
            synchronized (PluginServiceServer.i) {
                u = PluginServiceServer.this.u(intent, messenger);
            }
            return u;
        }

        public int stopService(Intent intent, Messenger messenger) throws RemoteException {
            int w;
            synchronized (PluginServiceServer.i) {
                w = PluginServiceServer.this.w(intent);
            }
            return w;
        }

        public boolean unbindService(IServiceConnection iServiceConnection) throws RemoteException {
            boolean x;
            synchronized (PluginServiceServer.i) {
                x = PluginServiceServer.this.x(iServiceConnection);
            }
            return x;
        }

        Stub() {
        }
    }

    private void q(ConnectionBindRecord connectionBindRecord) {
        IBinder asBinder = connectionBindRecord.b.asBinder();
        ProcessBindRecord processBindRecord = connectionBindRecord.a;
        ServiceRecord serviceRecord = processBindRecord.a;
        ArrayList arrayList = (ArrayList) serviceRecord.j.get(asBinder);
        if (arrayList != null) {
            arrayList.remove(connectionBindRecord);
            if (arrayList.size() == 0) {
                serviceRecord.j.remove(asBinder);
            }
        }
        processBindRecord.d.remove(connectionBindRecord);
        processBindRecord.c.b.remove(connectionBindRecord);
        arrayList = (ArrayList) this.e.get(asBinder);
        if (arrayList != null) {
            arrayList.remove(connectionBindRecord);
            if (arrayList.size() == 0) {
                this.e.remove(asBinder);
            }
        }
        if (processBindRecord.d.size() == 0) {
            processBindRecord.b.c.remove(processBindRecord.c);
        }
        if (!connectionBindRecord.d) {
            String str = "ws001";
            if (processBindRecord.b.c.size() == 0) {
                IntentBindRecord intentBindRecord = processBindRecord.b;
                if (intentBindRecord.e) {
                    intentBindRecord.e = false;
                    serviceRecord.f.onUnbind(intentBindRecord.b.getIntent());
                    if (LogDebug.a) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("PSM.removeConnectionLocked(): boundRef is 0, call onUnbind(), sr=");
                        stringBuilder.append(serviceRecord);
                        LogDebug.e(str, stringBuilder.toString());
                    }
                    if ((connectionBindRecord.c & 1) != 0) {
                        o(serviceRecord);
                    }
                }
            }
            if (LogDebug.a) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("PSM.removeConnectionLocked(): Not unbind, sr=");
                stringBuilder2.append(serviceRecord);
                LogDebug.e(str, stringBuilder2.toString());
            }
        }
    }

    private ServiceRecord s(Intent intent) {
        ComponentName component = intent.getComponent();
        ServiceRecord serviceRecord = (ServiceRecord) this.f.get(component);
        if (serviceRecord != null) {
            return serviceRecord;
        }
        FilterComparison pluginIntent = new PluginIntent(intent);
        ServiceRecord serviceRecord2 = (ServiceRecord) this.g.get(pluginIntent);
        if (serviceRecord2 != null) {
            return serviceRecord2;
        }
        String packageName = component.getPackageName();
        String className = component.getClassName();
        if (RePlugin.isPluginInstalled(packageName)) {
            ComponentList queryPluginComponentList = Factory.queryPluginComponentList(packageName);
            String str = "PluginServiceServer";
            StringBuilder stringBuilder;
            if (queryPluginComponentList == null) {
                if (LogDebug.a) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("installServiceLocked(): Fetch Component List Error! pn=");
                    stringBuilder.append(packageName);
                    Log.e(str, stringBuilder.toString());
                }
                return null;
            }
            IBinder service = queryPluginComponentList.getService(component.getClassName());
            if (service == null) {
                if (LogDebug.a) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("installServiceLocked(): Not register! pn=");
                    stringBuilder.append(packageName);
                    Log.e(str, stringBuilder.toString());
                }
                return null;
            }
            serviceRecord2 = new ServiceRecord(component, pluginIntent, service);
            this.f.put(component, serviceRecord2);
            this.g.put(pluginIntent, serviceRecord2);
            return serviceRecord2;
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("psm.is: p n ex ");
        stringBuilder2.append(className);
        LogRelease.b("ws001", stringBuilder2.toString());
        return null;
    }

    private void p(ServiceRecord serviceRecord) {
        if (LogDebug.a) {
            LogDebug.e("ws001", "PSM.recycleServiceLocked(): Recycle Now!");
        }
        for (int size = serviceRecord.j.size() - 1; size >= 0; size--) {
            ArrayList arrayList = (ArrayList) serviceRecord.j.k(size);
            for (int i = 0; i < arrayList.size(); i++) {
                ConnectionBindRecord connectionBindRecord = (ConnectionBindRecord) arrayList.get(i);
                connectionBindRecord.d = true;
                f(connectionBindRecord.b, serviceRecord.a, null);
            }
        }
        this.f.remove(serviceRecord.a);
        this.g.remove(serviceRecord.d);
        if (serviceRecord.i.size() > 0) {
            serviceRecord.i.clear();
        }
        serviceRecord.f.onDestroy();
        ComponentName i2 = i();
        serviceRecord.g = i2;
        v(i2);
    }

    int e(Intent intent, IServiceConnection iServiceConnection, int i, Messenger messenger) {
        void g = g(intent);
        ComponentName component = g.getComponent();
        ProcessRecord r = r(messenger);
        ServiceRecord s = s(g);
        if (s == null || !m(s)) {
            return 0;
        }
        ProcessBindRecord e = s.e(g, r);
        l(s, e, iServiceConnection, i);
        IntentBindRecord intentBindRecord = e.b;
        if (intentBindRecord.e) {
            f(iServiceConnection, component, intentBindRecord.d);
        } else if (intentBindRecord.c.size() > 0) {
            IBinder onBind = s.f.onBind(g);
            intentBindRecord = e.b;
            intentBindRecord.e = true;
            intentBindRecord.d = onBind;
            if (onBind != null) {
                f(iServiceConnection, component, onBind);
            }
        }
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("PSM.bindService(): Bind! inb=");
            stringBuilder.append(e);
            stringBuilder.append("; fl=");
            stringBuilder.append(i);
            stringBuilder.append("; sr=");
            stringBuilder.append(s);
            LogDebug.e("ws001", stringBuilder.toString());
        }
        return 1;
    }

    private boolean n(ServiceRecord serviceRecord) {
        Context queryPluginContext = Factory.queryPluginContext(serviceRecord.b);
        String str = "PluginServiceServer";
        StringBuilder stringBuilder;
        if (queryPluginContext == null) {
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("installServiceLocked(): Fetch Context Error! pn=");
                stringBuilder.append(serviceRecord.b);
                Log.e(str, stringBuilder.toString());
            }
            return false;
        }
        ClassLoader classLoader = queryPluginContext.getClassLoader();
        String str2 = "ws001";
        if (classLoader == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("psm.is: cl n ");
            stringBuilder.append(serviceRecord.c);
            LogRelease.b(str2, stringBuilder.toString());
            return false;
        }
        try {
            Service service = (Service) classLoader.loadClass(serviceRecord.e.name).newInstance();
            try {
                d(service, queryPluginContext);
                service.onCreate();
                serviceRecord.f = service;
                ComponentName i = i();
                serviceRecord.g = i;
                t(i);
                return true;
            } catch (Throwable th) {
                LogRelease.c(str2, "psm.is: abc e", th);
                return false;
            }
        } catch (Throwable th2) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("isl: ni f ");
            stringBuilder2.append(serviceRecord.b);
            LogRelease.c(str, stringBuilder2.toString(), th2);
            return false;
        }
    }

    ComponentName u(Intent intent, Messenger messenger) {
        void g = g(intent);
        ComponentName component = g.getComponent();
        ServiceRecord s = s(g);
        if (s == null || !m(s)) {
            return null;
        }
        s.h = true;
        this.f.put(component, s);
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("PSM.startService(): Start! in=");
            stringBuilder.append(g);
            stringBuilder.append("; sr=");
            stringBuilder.append(s);
            LogDebug.e("ws001", stringBuilder.toString());
        }
        Message obtainMessage = this.h.obtainMessage(1);
        Bundle bundle = new Bundle();
        bundle.putParcelable("intent", g);
        obtainMessage.setData(bundle);
        obtainMessage.obj = s;
        this.h.sendMessage(obtainMessage);
        return component;
    }

    private String h() {
        ArrayMap arrayMap = this.f;
        if (arrayMap != null) {
            if (!arrayMap.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                for (Entry entry : this.f.entrySet()) {
                    ComponentName componentName = (ComponentName) entry.getKey();
                    ServiceRecord serviceRecord = (ServiceRecord) entry.getValue();
                    JSONObject jSONObject = new JSONObject();
                    JSONHelper.a(jSONObject, "className", componentName.getClassName());
                    JSONHelper.a(jSONObject, IPluginManager.KEY_PROCESS, serviceRecord.c().processName);
                    JSONHelper.a(jSONObject, IPluginManager.KEY_PLUGIN, serviceRecord.b());
                    JSONHelper.a(jSONObject, "pitClassName", serviceRecord.a().getClassName());
                    jSONArray.put(jSONObject);
                }
                return jSONArray.toString();
            }
        }
        return null;
    }

    private void l(ServiceRecord serviceRecord, ProcessBindRecord processBindRecord, IServiceConnection iServiceConnection, int i) {
        ConnectionBindRecord connectionBindRecord = new ConnectionBindRecord(processBindRecord, iServiceConnection, i);
        IBinder asBinder = iServiceConnection.asBinder();
        ArrayList arrayList = (ArrayList) serviceRecord.j.get(asBinder);
        if (arrayList == null) {
            arrayList = new ArrayList();
            serviceRecord.j.put(asBinder, arrayList);
        }
        arrayList.add(connectionBindRecord);
        processBindRecord.d.add(connectionBindRecord);
        processBindRecord.c.b.add(connectionBindRecord);
        ArrayList arrayList2 = (ArrayList) this.e.get(asBinder);
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
            this.e.put(asBinder, arrayList2);
        }
        arrayList2.add(connectionBindRecord);
    }

    boolean x(IServiceConnection iServiceConnection) {
        ArrayList arrayList = (ArrayList) this.e.get(iServiceConnection.asBinder());
        if (arrayList == null) {
            if (LogDebug.a) {
                LogDebug.e("ws001", "PSM.unbindService(): clist is null!");
            }
            return false;
        }
        while (arrayList.size() > 0) {
            ConnectionBindRecord connectionBindRecord = (ConnectionBindRecord) arrayList.get(0);
            q(connectionBindRecord);
            if (arrayList.size() > 0 && arrayList.get(0) == connectionBindRecord) {
                arrayList.remove(0);
            }
        }
        return true;
    }

    public PluginServiceServer(Context context) {
        this.a = context;
        this.b = new Stub();
    }

    private void d(ContextWrapper contextWrapper, Context context) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException, NoSuchFieldException {
        if (this.c == null) {
            Method declaredMethod = ContextWrapper.class.getDeclaredMethod("attachBaseContext", new Class[]{Context.class});
            this.c = declaredMethod;
            declaredMethod.setAccessible(true);
        }
        this.c.invoke(contextWrapper, new Object[]{context});
        Field declaredField = Service.class.getDeclaredField("mApplication");
        if (declaredField != null) {
            declaredField.setAccessible(true);
            declaredField.set(contextWrapper, context.getApplicationContext());
        }
    }

    private void o(ServiceRecord serviceRecord) {
        String str = "ws001";
        StringBuilder stringBuilder;
        if (serviceRecord.h) {
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("PSM.recycleServiceIfNeededLocked(): Not Recycle because startRequested is true! sr=");
                stringBuilder.append(serviceRecord);
                LogDebug.e(str, stringBuilder.toString());
            }
        } else if (serviceRecord.d()) {
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("PSM.recycleServiceIfNeededLocked(): Not Recycle because bindingCount > 0! sr=");
                stringBuilder.append(serviceRecord);
                LogDebug.e(str, stringBuilder.toString());
            }
        } else {
            p(serviceRecord);
        }
    }

    private void t(ComponentName componentName) {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("startPitService: Start ");
            stringBuilder.append(componentName);
            PluginServiceManager.a("PluginServiceServer", stringBuilder.toString());
        }
        Intent intent = new Intent();
        intent.setComponent(componentName);
        try {
            this.a.startService(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void v(ComponentName componentName) {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("stopPitService: Stop ");
            stringBuilder.append(componentName);
            PluginServiceManager.a("PluginServiceServer", stringBuilder.toString());
        }
        Intent intent = new Intent();
        intent.setComponent(componentName);
        try {
            this.a.stopService(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    int w(Intent intent) {
        void g = g(intent);
        ServiceRecord k = k(g);
        if (k == null) {
            return 0;
        }
        k.h = false;
        o(k);
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("PSM.stopService(): Stop! in=");
            stringBuilder.append(g);
            stringBuilder.append("; sr=");
            stringBuilder.append(k);
            LogDebug.e("ws001", stringBuilder.toString());
        }
        return 1;
    }

    private boolean m(final ServiceRecord serviceRecord) {
        if (serviceRecord.f != null) {
            return true;
        }
        try {
            Boolean bool = (Boolean) ThreadUtils.a(new Callable<Boolean>() {
                /* renamed from: a */
                public Boolean call() {
                    return Boolean.valueOf(PluginServiceServer.this.n(serviceRecord));
                }
            }, 6000);
            return bool == null ? false : bool.booleanValue();
        } catch (Throwable th) {
            if (LogDebug.a) {
                LogDebug.d("ws001", "pss.isinl e:", th);
            }
            return false;
        }
    }

    private ProcessRecord r(Messenger messenger) {
        int callingPid = Binder.getCallingPid();
        ProcessRecord processRecord = (ProcessRecord) this.d.get(Integer.valueOf(callingPid));
        if (processRecord != null) {
            return processRecord;
        }
        processRecord = new ProcessRecord(callingPid, messenger);
        this.d.put(Integer.valueOf(callingPid), processRecord);
        return processRecord;
    }

    private void f(IServiceConnection iServiceConnection, ComponentName componentName, IBinder iBinder) {
        try {
            iServiceConnection.connected(componentName, iBinder);
        } catch (RemoteException e) {
            if (BuildConfig.a) {
                e.printStackTrace();
            }
        }
    }

    private ComponentName i() {
        return PluginPitService.a(this.a, PluginStatusController.b(IPC.getCurrentProcessName()).intValue());
    }

    private ServiceRecord k(Intent intent) {
        return (ServiceRecord) this.f.get(intent.getComponent());
    }

    private void g(Intent intent) {
    }

    public IPluginServiceServer j() {
        return this.b;
    }
}