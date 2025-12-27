package com.qihoo360.loader2;

import android.app.ActivityManager.RunningAppProcessInfo;
import android.os.IBinder;
import android.os.Process;
import android.text.TextUtils;
import com.qihoo360.i.IPluginManager;
import com.qihoo360.replugin.RePluginInternal;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.helper.LogRelease;
import java.util.List;

public class StubProcessManager {
    static final ProcessRecord[] a = new ProcessRecord[2];

    private static final class ProcessRecord {
        final int a;
        int b;
        long c;
        String d;
        int e;
        IBinder f;
        IPluginClient g;
        int h;
        int i;
        int j;

        int a(String str) {
            this.b = 1;
            this.c = System.currentTimeMillis();
            this.d = str;
            this.e = 0;
            this.f = null;
            this.g = null;
            this.h = 0;
            this.i = 0;
            this.j = 0;
            return;
        }

        private void c(List<RunningAppProcessInfo> list) {
            int a = StubProcessManager.l(list, this.a);
            if (a > 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("ppr k i: ");
                stringBuilder.append(a);
                LogRelease.d("ws001", stringBuilder.toString());
                Process.killProcess(a);
                StubProcessManager.p(a);
            }
        }

        int b(String str) {
            if (TextUtils.equals(str, this.d)) {
                return Integer.MAX_VALUE;
            }
            int i = this.b;
            if (i == 0) {
                return 2147483646;
            }
            if (i == 4) {
                return 2147483645;
            }
            if (System.currentTimeMillis() - this.c > 10000) {
                return 2147483644;
            }
            return (this.h > 0 || this.i > 0 || this.j > 0) ? 0 : 2147483643;
        }

        void g() {
            this.b = 4;
            this.e = 0;
            this.f = null;
            this.g = null;
        }

        ProcessRecord(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public String toString() {
            if (!LogDebug.a) {
                return super.toString();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(super.toString());
            stringBuilder.append(" {index=");
            stringBuilder.append(this.a);
            stringBuilder.append(" state=");
            stringBuilder.append(this.b);
            stringBuilder.append(" mobified=");
            stringBuilder.append(this.c);
            stringBuilder.append(" plugin=");
            stringBuilder.append(this.d);
            stringBuilder.append(" pid=");
            stringBuilder.append(this.e);
            stringBuilder.append(" binder=");
            stringBuilder.append(this.f);
            stringBuilder.append(" client=");
            stringBuilder.append(this.g);
            stringBuilder.append(" activities=");
            stringBuilder.append(this.h);
            stringBuilder.append(" services=");
            stringBuilder.append(this.i);
            stringBuilder.append(" binders=");
            stringBuilder.append(this.j);
            stringBuilder.append("}");
            return stringBuilder.toString();
        }

        void d(String str, List<RunningAppProcessInfo> list) {
            c(list);
            a(str);
        }

        void e(IBinder iBinder, IPluginClient iPluginClient) {
            this.f = iBinder;
            this.g = iPluginClient;
        }

        void f(int i) {
            this.b = 2;
            this.e = i;
        }
    }

    static final int c(String str) {
        boolean z = LogDebug.a;
        if (z) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("alloc plugin process: plugin=");
            stringBuilder.append(str);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        void a = PluginUtils.a(RePluginInternal.b());
        if (a != null) {
            if (!a.isEmpty()) {
                int i = -1;
                ProcessRecord processRecord = null;
                for (PluginStatusController pluginStatusController : a) {
                    synchronized (pluginStatusController) {
                        if (pluginStatusController.b(str) > i) {
                            i = pluginStatusController.b(str);
                        } else {
                            if (pluginStatusController.b(str) == i && pluginStatusController.c < processRecord.c) {
                            }
                        }
                        processRecord = pluginStatusController;
                    }
                }
                if (processRecord == null) {
                    return IPluginManager.PROCESS_AUTO;
                }
                synchronized (processRecord) {
                    if (processRecord.b(str) == Integer.MAX_VALUE) {
                        i = processRecord.b;
                        if (i == 1 || i == 2) {
                            return processRecord.a;
                        }
                    }
                    processRecord.d(str, a);
                    return processRecord.a;
                }
            }
        }
        if (z) {
            PluginServiceManager.a("ws001", "alloc plugin process: get running processes is empty");
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("get list exception p=");
            stringBuilder2.append(str);
            LogDebug.e("ws001", stringBuilder2.toString());
        }
        return IPluginManager.PROCESS_AUTO;
    }

    static final String g(int i, int i2, IBinder iBinder, IPluginClient iPluginClient, String str) {
        PluginManager pluginManager = a[i2];
        synchronized (pluginManager) {
            if (!TextUtils.isEmpty(str)) {
                if (LogDebug.a) {
                    PluginServiceManager.a("ws001", "attach process: allocate now");
                }
                pluginManager.a(str);
            }
            if (pluginManager.b != 1) {
                if (LogDebug.a) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("attach process: state not allocated: state=");
                    stringBuilder.append(pluginManager.b);
                    PluginServiceManager.a("ws001", stringBuilder.toString());
                }
                return null;
            }
            pluginManager.f(i);
            pluginManager.e(iBinder, iPluginClient);
            String str2 = pluginManager.d;
            return str2;
        }
    }

    static final boolean d(int i, int i2, String str, String str2, String str3) {
        boolean z = LogDebug.a;
        if (z) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("reg activity: pid=");
            stringBuilder.append(i);
            stringBuilder.append(" index=");
            stringBuilder.append(i2);
            stringBuilder.append(" plugin=");
            stringBuilder.append(str);
            stringBuilder.append(" activity=");
            stringBuilder.append(str2);
            stringBuilder.append(" container=");
            stringBuilder.append(str3);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        if (i2 >= 0) {
            ProcessRecord[] processRecordArr = a;
            if (i2 < processRecordArr.length) {
                ProcessRecord processRecord = processRecordArr[i2];
                synchronized (processRecord) {
                    processRecord.h++;
                    processRecord.c = System.currentTimeMillis();
                    if (z) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("activities=");
                        stringBuilder2.append(processRecord.h);
                        stringBuilder2.append(" services=");
                        stringBuilder2.append(processRecord.i);
                        stringBuilder2.append(" binders=");
                        stringBuilder2.append(processRecord.j);
                        PluginServiceManager.a("ws001", stringBuilder2.toString());
                    }
                }
                h();
                return true;
            }
        }
        if (z) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("reg activity: invalid index=");
            stringBuilder3.append(i2);
            PluginServiceManager.a("ws001", stringBuilder3.toString());
        }
        return false;
    }

    static final boolean f(int i, int i2, String str, String str2) {
        boolean z = LogDebug.a;
        if (z) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("reg service: pid=");
            stringBuilder.append(i);
            stringBuilder.append(" index=");
            stringBuilder.append(i2);
            stringBuilder.append(" plugin=");
            stringBuilder.append(str);
            stringBuilder.append(" service=");
            stringBuilder.append(str2);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        if (i2 >= 0) {
            ProcessRecord[] processRecordArr = a;
            if (i2 < processRecordArr.length) {
                ProcessRecord processRecord = processRecordArr[i2];
                synchronized (processRecord) {
                    processRecord.i++;
                    processRecord.c = System.currentTimeMillis();
                    if (z) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("activities=");
                        stringBuilder2.append(processRecord.h);
                        stringBuilder2.append(" services=");
                        stringBuilder2.append(processRecord.i);
                        stringBuilder2.append(" binders=");
                        stringBuilder2.append(processRecord.j);
                        PluginServiceManager.a("ws001", stringBuilder2.toString());
                    }
                }
                h();
                return true;
            }
        }
        if (z) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("reg service: invalid index=");
            stringBuilder3.append(i2);
            PluginServiceManager.a("ws001", stringBuilder3.toString());
        }
        return false;
    }

    static final boolean i(int i, int i2, String str, String str2, String str3) {
        boolean z = LogDebug.a;
        if (z) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unreg activity: pid=");
            stringBuilder.append(i);
            stringBuilder.append(" index=");
            stringBuilder.append(i2);
            stringBuilder.append(" plugin=");
            stringBuilder.append(str);
            stringBuilder.append(" activity=");
            stringBuilder.append(str2);
            stringBuilder.append(" container=");
            stringBuilder.append(str3);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        if (i2 >= 0) {
            ProcessRecord[] processRecordArr = a;
            if (i2 < processRecordArr.length) {
                ProcessRecord processRecord = processRecordArr[i2];
                synchronized (processRecord) {
                    processRecord.h--;
                    processRecord.c = System.currentTimeMillis();
                    if (z) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("activities=");
                        stringBuilder2.append(processRecord.h);
                        stringBuilder2.append(" services=");
                        stringBuilder2.append(processRecord.i);
                        stringBuilder2.append(" binders=");
                        stringBuilder2.append(processRecord.j);
                        PluginServiceManager.a("ws001", stringBuilder2.toString());
                    }
                }
                m(11000);
                return true;
            }
        }
        if (z) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("unreg activity: invalid index=");
            stringBuilder3.append(i2);
            PluginServiceManager.a("ws001", stringBuilder3.toString());
        }
        return false;
    }

    static final boolean k(int i, int i2, String str, String str2) {
        boolean z = LogDebug.a;
        if (z) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unreg service: pid=");
            stringBuilder.append(i);
            stringBuilder.append(" index=");
            stringBuilder.append(i2);
            stringBuilder.append(" plugin=");
            stringBuilder.append(str);
            stringBuilder.append(" service=");
            stringBuilder.append(str2);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        if (i2 >= 0) {
            ProcessRecord[] processRecordArr = a;
            if (i2 < processRecordArr.length) {
                ProcessRecord processRecord = processRecordArr[i2];
                synchronized (processRecord) {
                    processRecord.i--;
                    processRecord.c = System.currentTimeMillis();
                    if (z) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("activities=");
                        stringBuilder2.append(processRecord.h);
                        stringBuilder2.append(" services=");
                        stringBuilder2.append(processRecord.i);
                        stringBuilder2.append(" binders=");
                        stringBuilder2.append(processRecord.j);
                        PluginServiceManager.a("ws001", stringBuilder2.toString());
                    }
                }
                m(11000);
                return true;
            }
        }
        if (z) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("unreg service: invalid index=");
            stringBuilder3.append(i2);
            PluginServiceManager.a("ws001", stringBuilder3.toString());
        }
        return false;
    }

    static final void e(int i, IBinder iBinder) {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("reg binder: pid=");
            stringBuilder.append(i);
            stringBuilder.append(" binder=");
            stringBuilder.append(iBinder);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        for (ProcessRecord processRecord : a) {
            if (processRecord.e == i) {
                synchronized (processRecord) {
                    processRecord.j++;
                    processRecord.c = System.currentTimeMillis();
                    if (LogDebug.a) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("activities=");
                        stringBuilder2.append(processRecord.h);
                        stringBuilder2.append(" services=");
                        stringBuilder2.append(processRecord.i);
                        stringBuilder2.append(" binders=");
                        stringBuilder2.append(processRecord.j);
                        PluginServiceManager.a("ws001", stringBuilder2.toString());
                    }
                }
                h();
            }
        }
        h();
    }

    static final void j(int i, IBinder iBinder) {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unreg binder: pid=");
            stringBuilder.append(i);
            stringBuilder.append(" binder=");
            stringBuilder.append(iBinder);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        for (ProcessRecord processRecord : a) {
            if (processRecord.e == i) {
                synchronized (processRecord) {
                    processRecord.j--;
                    processRecord.c = System.currentTimeMillis();
                    if (LogDebug.a) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("activities=");
                        stringBuilder2.append(processRecord.h);
                        stringBuilder2.append(" services=");
                        stringBuilder2.append(processRecord.i);
                        stringBuilder2.append(" binders=");
                        stringBuilder2.append(processRecord.j);
                        PluginServiceManager.a("ws001", stringBuilder2.toString());
                    }
                }
                m(11000);
            }
        }
        m(11000);
    }

    /* JADX WARNING: Missing block: B:11:0x0013, code:
            r2 = r2 + 1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static final void n(IBinder iBinder) {
        ProcessRecord[] processRecordArr = a;
        int length = processRecordArr.length;
        int i = 0;
        while (i < length) {
            ProcessRecord processRecord = processRecordArr[i];
            synchronized (processRecord) {
                if (processRecord.f == iBinder) {
                    processRecord.g();
                    return;
                }
            }
        }
    }

    static final int o(int i) {
        if (i >= 0) {
            ProcessRecord[] processRecordArr = a;
            if (i < processRecordArr.length) {
                synchronized (processRecordArr[i]) {
                    i = processRecordArr[i].j;
                }
                return i;
            }
        }
        return -1;
    }

    /*  JADX ERROR: UnsupportedOperationException in pass: LoopRegionVisitor
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(Unknown Source:20)
        	at jadx.core.dex.visitors.regions.LoopRegionVisitor.fixIterableType(Unknown Source:104)
        	at jadx.core.dex.visitors.regions.LoopRegionVisitor.checkIterableForEach(Unknown Source:170)
        	at jadx.core.dex.visitors.regions.LoopRegionVisitor.processLoopRegion(Unknown Source:21)
        	at jadx.core.dex.visitors.regions.LoopRegionVisitor.enterRegion(Unknown Source:6)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(Unknown Source:16)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(Unknown Source:43)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(Unknown Source:43)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(Unknown Source:43)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(Unknown Source:43)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(Unknown Source:43)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(Unknown Source:43)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(Unknown Source:43)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(Unknown Source:4)
        	at jadx.core.dex.visitors.regions.LoopRegionVisitor.visit(Unknown Source:0)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private static final void p(int r5) {
        /*
        r0 = 0;
        r1 = 0;
    L_0x0002:
        r2 = 10;
        if (r1 >= r2) goto L_0x003b;
    L_0x0006:
        r2 = 100;
        java.lang.Thread.sleep(r2, r0);	 Catch:{ all -> 0x000c }
        goto L_0x000d;
    L_0x000d:
        r2 = com.qihoo360.replugin.RePluginInternal.b();
        r2 = com.qihoo360.loader2.PluginUtils.a(r2);
        if (r2 == 0) goto L_0x0038;
    L_0x0017:
        r3 = r2.isEmpty();
        if (r3 == 0) goto L_0x001e;
    L_0x001d:
        goto L_0x0038;
    L_0x001e:
        r2 = r2.iterator();
        r3 = 0;
    L_0x0023:
        r4 = r2.hasNext();
        if (r4 == 0) goto L_0x0035;
    L_0x0029:
        r4 = r2.next();
        r4 = (android.app.ActivityManager.RunningAppProcessInfo) r4;
        r4 = r4.pid;
        if (r4 != r5) goto L_0x0023;
    L_0x0033:
        r3 = 1;
        goto L_0x0023;
    L_0x0035:
        if (r3 != 0) goto L_0x0038;
    L_0x0037:
        return;
    L_0x0038:
        r1 = r1 + 1;
        goto L_0x0002;
    L_0x003b:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qihoo360.loader2.StubProcessManager.p(int):void");
    }

    private static final int l(List<RunningAppProcessInfo> list, int i) {
        for (RunningAppProcessInfo runningAppProcessInfo : list) {
            if (runningAppProcessInfo.uid == PluginManager.b) {
                if (PluginManager.a(runningAppProcessInfo.processName) == i) {
                    return runningAppProcessInfo.pid;
                }
            }
        }
        return -1;
    }

    static {
        for (int i = 0; i < 2; i++) {
            a[i] = new ProcessRecord(i, 0);
        }
    }

    static final void h() {
    }

    static final void m(long j) {
    }
}