package com.qihoo360.replugin.component.service.server;

import com.alibaba.android.arouter.thread.CancelableCountDownLatch;
import com.qihoo360.loader2.mgr.IServiceConnection;

class ConnectionBindRecord {
    final ProcessBindRecord a;
    final IServiceConnection b;
    final int c;
    boolean d;
    private String e;

    public String toString() {
        String str = this.e;
        if (str != null) {
            return str;
        }
        StringBuilder cancelableCountDownLatch = new CancelableCountDownLatch(128);
        cancelableCountDownLatch.append("ConnectionBindRecord{");
        cancelableCountDownLatch.append(Integer.toHexString(System.identityHashCode(this)));
        cancelableCountDownLatch.append(" p");
        cancelableCountDownLatch.append(this.a.c.a);
        cancelableCountDownLatch.append(' ');
        if ((this.c & 1) != 0) {
            cancelableCountDownLatch.append("CR ");
        }
        if ((this.c & 2) != 0) {
            cancelableCountDownLatch.append("DBG ");
        }
        if ((this.c & 4) != 0) {
            cancelableCountDownLatch.append("!FG ");
        }
        if ((this.c & 8) != 0) {
            cancelableCountDownLatch.append("ABCLT ");
        }
        if ((this.c & 16) != 0) {
            cancelableCountDownLatch.append("OOM ");
        }
        if ((32 & this.c) != 0) {
            cancelableCountDownLatch.append("WPRI ");
        }
        if ((this.c & 64) != 0) {
            cancelableCountDownLatch.append("IMP ");
        }
        if ((128 & this.c) != 0) {
            cancelableCountDownLatch.append("WACT ");
        }
        if (this.d) {
            cancelableCountDownLatch.append("DEAD ");
        }
        cancelableCountDownLatch.append(this.a.a.k);
        cancelableCountDownLatch.append(":@");
        cancelableCountDownLatch.append(Integer.toHexString(System.identityHashCode(this.b.asBinder())));
        cancelableCountDownLatch.append('}');
        str = cancelableCountDownLatch.toString();
        this.e = str;
        return str;
    }

    ConnectionBindRecord(ProcessBindRecord processBindRecord, IServiceConnection iServiceConnection, int i) {
        this.a = processBindRecord;
        this.b = iServiceConnection;
        this.c = i;
    }
}