package com.qihoo360.replugin.component.service.server;

import android.content.Intent.FilterComparison;
import android.os.IBinder;
import com.alibaba.android.arouter.thread.CancelableCountDownLatch;
import com.qihoo360.replugin.utils.basic.ArrayMap;
import com.qihoo360.replugin.utils.basic.ArraySet;

class IntentBindRecord {
    final ServiceRecord a;
    final FilterComparison b;
    final ArrayMap<ProcessRecord, ProcessBindRecord> c = new ArrayMap();
    IBinder d;
    boolean e;
    String f;

    public String toString() {
        String str = this.f;
        if (str != null) {
            return str;
        }
        StringBuilder cancelableCountDownLatch = new CancelableCountDownLatch(128);
        cancelableCountDownLatch.append("IntentBindRecord{");
        cancelableCountDownLatch.append(Integer.toHexString(System.identityHashCode(this)));
        cancelableCountDownLatch.append(' ');
        if ((a() & 1) != 0) {
            cancelableCountDownLatch.append("CR ");
        }
        cancelableCountDownLatch.append(this.a.k);
        cancelableCountDownLatch.append(':');
        FilterComparison filterComparison = this.b;
        if (filterComparison != null) {
            cancelableCountDownLatch.append(filterComparison.getIntent().toString());
        }
        cancelableCountDownLatch.append(':');
        if (this.c.size() > 0) {
            cancelableCountDownLatch.append(this.c.toString());
        }
        cancelableCountDownLatch.append('}');
        str = cancelableCountDownLatch.toString();
        this.f = str;
        return str;
    }

    IntentBindRecord(ServiceRecord serviceRecord, FilterComparison filterComparison) {
        this.a = serviceRecord;
        this.b = filterComparison;
    }

    int a() {
        int i = 0;
        for (int size = this.c.size() - 1; size >= 0; size--) {
            ArraySet arraySet = ((ProcessBindRecord) this.c.k(size)).d;
            for (int size2 = arraySet.size() - 1; size2 >= 0; size2--) {
                i |= ((ConnectionBindRecord) arraySet.h(size2)).c;
            }
        }
        return i;
    }
}