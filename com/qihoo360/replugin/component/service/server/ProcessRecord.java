package com.qihoo360.replugin.component.service.server;

import android.os.Messenger;
import com.alibaba.android.arouter.thread.CancelableCountDownLatch;
import java.util.ArrayList;

class ProcessRecord {
    final int a;
    final ArrayList<ConnectionBindRecord> b = new ArrayList();
    private String c;

    public String toString() {
        String str = this.c;
        if (str != null) {
            return str;
        }
        StringBuilder cancelableCountDownLatch = new CancelableCountDownLatch(128);
        cancelableCountDownLatch.append("ProcessRecord{");
        cancelableCountDownLatch.append(Integer.toHexString(System.identityHashCode(this)));
        cancelableCountDownLatch.append(" p");
        cancelableCountDownLatch.append(this.a);
        cancelableCountDownLatch.append('}');
        str = cancelableCountDownLatch.toString();
        this.c = str;
        return str;
    }

    ProcessRecord(int i, Messenger messenger) {
        this.a = i;
    }
}