package com.qihoo360.replugin.component.service;

import android.os.IBinder;
import android.os.IBinder.DeathRecipient;
import com.qihoo360.replugin.component.service.server.IPluginServiceServer;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.helper.LogRelease;
import com.qihoo360.replugin.utils.basic.ArrayMap;

public class PluginServiceServerFetcher {
    private static final byte[] b = new byte[0];
    private ArrayMap<Integer, IPluginServiceServer> a = new ArrayMap();

    private final class PSSDeathMonitor implements DeathRecipient {
        final int a;

        public void binderDied() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("psc.dm: d, rm p ");
            stringBuilder.append(this.a);
            LogRelease.b("ws001", stringBuilder.toString());
            synchronized (PluginServiceServerFetcher.b) {
                PluginServiceServerFetcher.this.a.remove(Integer.valueOf(this.a));
            }
        }

        PSSDeathMonitor(int i, IBinder iBinder) {
            this.a = i;
        }
    }

    /* JADX WARNING: Missing block: B:12:0x0034, code:
            return r2;
     */
    /* JADX WARNING: Missing block: B:15:0x0038, code:
            if (com.qihoo360.replugin.helper.LogDebug.a == false) goto L_0x0051;
     */
    /* JADX WARNING: Missing block: B:16:0x003a, code:
            r3 = new java.lang.StringBuilder();
            r3.append("PluginServiceClient.fsmbp(): Create a new one! p=");
            r3.append(r6);
            com.qihoo360.mobilesafe.svcmanager.PluginServiceManager.a("ws001", r3.toString());
     */
    /* JADX WARNING: Missing block: B:18:0x0053, code:
            if (r6 != -2) goto L_0x005f;
     */
    /* JADX WARNING: Missing block: B:20:?, code:
            r0 = com.qihoo360.loader2.PluginProcessMain.t().fetchServiceServer();
     */
    /* JADX WARNING: Missing block: B:21:0x005d, code:
            r2 = r0;
     */
    /* JADX WARNING: Missing block: B:22:0x005f, code:
            r0 = com.qihoo360.loader2.MP.i(null, r6, new com.alibaba.android.arouter.thread.CancelableCountDownLatch(0)).fetchServiceServer();
     */
    /* JADX WARNING: Missing block: B:23:0x006d, code:
            r2.asBinder().linkToDeath(new com.qihoo360.replugin.component.service.PluginServiceServerFetcher.PSSDeathMonitor(r5, r6, r2.asBinder()), 0);
     */
    /* JADX WARNING: Missing block: B:24:0x007e, code:
            r0 = move-exception;
     */
    /* JADX WARNING: Missing block: B:25:0x007f, code:
            com.qihoo360.replugin.helper.LogRelease.c("ws001", "psc.fsm: e", r0);
     */
    /* JADX WARNING: Missing block: B:26:0x0087, code:
            if (r2 != null) goto L_0x0089;
     */
    /* JADX WARNING: Missing block: B:28:0x008b, code:
            monitor-enter(b);
     */
    /* JADX WARNING: Missing block: B:30:?, code:
            r5.a.put(java.lang.Integer.valueOf(r6), r2);
     */
    /* JADX WARNING: Missing block: B:36:0x009a, code:
            return r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public IPluginServiceServer c(int i) {
        if (i == Integer.MAX_VALUE) {
            return null;
        }
        synchronized (b) {
            Object obj = (IPluginServiceServer) this.a.get(Integer.valueOf(i));
            if (obj != null) {
                if (LogDebug.a) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("PluginServiceClient.fsmbp(): Exists! p=");
                    stringBuilder.append(i);
                    PluginServiceManager.a("ws001", stringBuilder.toString());
                }
            }
        }
    }
}