package com.qihoo360.replugin.component.service;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IBinder.DeathRecipient;
import android.os.RemoteException;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.loader2.mgr.IServiceConnection;
import com.qihoo360.loader2.mgr.IServiceConnection.Stub;
import com.qihoo360.replugin.utils.basic.ArrayMap;
import java.lang.ref.WeakReference;

final class ServiceDispatcher {
    private final InnerConnection a = new InnerConnection(this);
    private final ServiceConnection b;
    private final Context c;
    private final Handler d;
    private final ServiceConnectionLeaked e;
    private final int f;
    private final int g;
    private RuntimeException h;
    private boolean i;
    private final ArrayMap<ComponentName, ConnectionInfo> j = new ArrayMap();

    private static class ConnectionInfo {
        IBinder a;
        DeathRecipient b;

        private ConnectionInfo() {
        }
    }

    private final class DeathMonitor implements DeathRecipient {
        final ComponentName a;
        final IBinder b;

        DeathMonitor(ComponentName componentName, IBinder iBinder) {
            this.a = componentName;
            this.b = iBinder;
        }

        public void binderDied() {
            ServiceDispatcher.this.b(this.a, this.b);
        }
    }

    private static class InnerConnection extends Stub {
        final WeakReference<ServiceDispatcher> a;

        InnerConnection(ServiceDispatcher serviceDispatcher) {
            this.a = new WeakReference(serviceDispatcher);
        }

        public void connected(ComponentName componentName, IBinder iBinder) throws RemoteException {
            ServiceDispatcher serviceDispatcher = (ServiceDispatcher) this.a.get();
            if (serviceDispatcher != null) {
                serviceDispatcher.a(componentName, iBinder);
            }
        }
    }

    private final class RunConnection implements Runnable {
        final ComponentName a;
        final IBinder b;
        final int c;

        RunConnection(ComponentName componentName, IBinder iBinder, int i) {
            this.a = componentName;
            this.b = iBinder;
            this.c = i;
        }

        public void run() {
            int i = this.c;
            if (i == 0) {
                ServiceDispatcher.this.c(this.a, this.b);
            } else if (i == 1) {
                ServiceDispatcher.this.d(this.a, this.b);
            }
        }
    }

    ServiceDispatcher(ServiceConnection serviceConnection, Context context, Handler handler, int i, int i2) {
        this.b = serviceConnection;
        this.c = context;
        this.d = handler;
        ServiceConnectionLeaked uniqueKeyTreeMap = new UniqueKeyTreeMap(null);
        this.e = uniqueKeyTreeMap;
        uniqueKeyTreeMap.fillInStackTrace();
        this.f = i;
        this.g = i2;
    }

    /* JADX WARNING: Missing block: B:9:0x0017, code:
            r0 = r3.d;
     */
    /* JADX WARNING: Missing block: B:10:0x0019, code:
            if (r0 == null) goto L_0x0025;
     */
    /* JADX WARNING: Missing block: B:11:0x001b, code:
            r0.post(new com.qihoo360.replugin.component.service.ServiceDispatcher.RunConnection(r3, r4, r5, 1));
     */
    /* JADX WARNING: Missing block: B:12:0x0025, code:
            d(r4, r5);
     */
    /* JADX WARNING: Missing block: B:13:0x0028, code:
            return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(ComponentName componentName, IBinder iBinder) {
        synchronized (this) {
            ConnectionInfo connectionInfo = (ConnectionInfo) this.j.remove(componentName);
            if (connectionInfo != null) {
                IBinder iBinder2 = connectionInfo.a;
                if (iBinder2 == iBinder) {
                    iBinder2.unlinkToDeath(connectionInfo.b, 0);
                }
            }
        }
    }

    void e() {
        synchronized (this) {
            for (int i = 0; i < this.j.size(); i++) {
                ConnectionInfo connectionInfo = (ConnectionInfo) this.j.k(i);
                connectionInfo.a.unlinkToDeath(connectionInfo.b, 0);
            }
            this.j.clear();
            this.i = true;
        }
    }

    void k(Context context, Handler handler) {
        String str = ")";
        String str2 = " now ";
        String str3 = "ServiceConnection ";
        StringBuilder stringBuilder;
        if (this.c != context) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str3);
            stringBuilder.append(this.b);
            stringBuilder.append(" registered with differing Context (was ");
            stringBuilder.append(this.c);
            stringBuilder.append(str2);
            stringBuilder.append(context);
            stringBuilder.append(str);
            throw new UniqueKeyTreeMap(stringBuilder.toString());
        } else if (this.d != handler) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str3);
            stringBuilder.append(this.b);
            stringBuilder.append(" registered with differing handler (was ");
            stringBuilder.append(this.d);
            stringBuilder.append(str2);
            stringBuilder.append(handler);
            stringBuilder.append(str);
            throw new UniqueKeyTreeMap(stringBuilder.toString());
        }
    }

    public void a(ComponentName componentName, IBinder iBinder) {
        Handler handler = this.d;
        if (handler != null) {
            handler.post(new RunConnection(componentName, iBinder, 0));
        } else {
            c(componentName, iBinder);
        }
    }

    public void d(ComponentName componentName, IBinder iBinder) {
        this.b.onServiceDisconnected(componentName);
    }

    int f() {
        return this.f;
    }

    IServiceConnection g() {
        return this.a;
    }

    int h() {
        return this.g;
    }

    RuntimeException i() {
        return this.h;
    }

    void j(RuntimeException runtimeException) {
        this.h = runtimeException;
    }

    /*  JADX ERROR: NullPointerException in pass: BlockSplitter
        java.lang.NullPointerException: Attempt to invoke virtual method 'boolean jadx.core.dex.attributes.AttrNode.contains(jadx.core.dex.attributes.AType)' on a null object reference
        	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.connectExceptionHandlers(Unknown Source:64)
        	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.setupConnections(Unknown Source:58)
        	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.splitBasicBlocks(Unknown Source:22)
        	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.visit(Unknown Source:13)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    public void c(android.content.ComponentName r5, android.os.IBinder r6) {
        /*
        r4 = this;
        monitor-enter(r4);
        r0 = r4.i;	 Catch:{ all -> 0x0057 }
        if (r0 == 0) goto L_0x0007;	 Catch:{ all -> 0x0057 }
    L_0x0005:
        monitor-exit(r4);	 Catch:{ all -> 0x0057 }
        return;	 Catch:{ all -> 0x0057 }
    L_0x0007:
        r0 = r4.j;	 Catch:{ all -> 0x0057 }
        r0 = r0.get(r5);	 Catch:{ all -> 0x0057 }
        r0 = (com.qihoo360.replugin.component.service.ServiceDispatcher.ConnectionInfo) r0;	 Catch:{ all -> 0x0057 }
        if (r0 == 0) goto L_0x0017;	 Catch:{ all -> 0x0057 }
    L_0x0011:
        r1 = r0.a;	 Catch:{ all -> 0x0057 }
        if (r1 != r6) goto L_0x0017;	 Catch:{ all -> 0x0057 }
    L_0x0015:
        monitor-exit(r4);	 Catch:{ all -> 0x0057 }
        return;	 Catch:{ all -> 0x0057 }
    L_0x0017:
        r1 = 0;	 Catch:{ all -> 0x0057 }
        if (r6 == 0) goto L_0x0039;	 Catch:{ all -> 0x0057 }
    L_0x001a:
        r2 = new com.qihoo360.replugin.component.service.ServiceDispatcher$ConnectionInfo;	 Catch:{ all -> 0x0057 }
        r3 = 0;	 Catch:{ all -> 0x0057 }
        r2.<init>();	 Catch:{ all -> 0x0057 }
        r2.a = r6;	 Catch:{ all -> 0x0057 }
        r3 = new com.qihoo360.replugin.component.service.ServiceDispatcher$DeathMonitor;	 Catch:{ all -> 0x0057 }
        r3.<init>(r5, r6);	 Catch:{ all -> 0x0057 }
        r2.b = r3;	 Catch:{ all -> 0x0057 }
        r6.linkToDeath(r3, r1);	 Catch:{ RemoteException -> 0x0032 }
        r3 = r4.j;	 Catch:{ RemoteException -> 0x0032 }
        r3.put(r5, r2);	 Catch:{ RemoteException -> 0x0032 }
        goto L_0x003e;
    L_0x0032:
        r6 = r4.j;
        r6.remove(r5);
        monitor-exit(r4);
        return;
    L_0x0039:
        r2 = r4.j;
        r2.remove(r5);
    L_0x003e:
        if (r0 == 0) goto L_0x0047;
    L_0x0040:
        r2 = r0.a;
        r3 = r0.b;
        r2.unlinkToDeath(r3, r1);
    L_0x0047:
        monitor-exit(r4);
        if (r0 == 0) goto L_0x004f;
    L_0x004a:
        r0 = r4.b;
        r0.onServiceDisconnected(r5);
    L_0x004f:
        if (r6 == 0) goto L_0x0056;
    L_0x0051:
        r0 = r4.b;
        r0.onServiceConnected(r5, r6);
    L_0x0056:
        return;
        r5 = move-exception;
        monitor-exit(r4);
        throw r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qihoo360.replugin.component.service.ServiceDispatcher.c(android.content.ComponentName, android.os.IBinder):void");
    }
}