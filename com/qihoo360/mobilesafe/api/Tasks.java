package com.qihoo360.mobilesafe.api;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;

public final class Tasks {
    private static Handler a;
    private static Object b = new Object();
    private static Handler c;

    private static final void b() {
        synchronized (b) {
            if (c == null) {
                HandlerThread uniqueKeyTreeMap = new UniqueKeyTreeMap("daemon-handler-thread");
                uniqueKeyTreeMap.start();
                c = new Handler(uniqueKeyTreeMap.getLooper());
            }
        }
    }

    public static final boolean c(Runnable runnable) {
        b();
        return c.post(runnable);
    }

    public static final boolean e(Runnable runnable, long j) {
        b();
        return c.postDelayed(runnable, j);
    }

    public static final void a() {
        a = new Handler(Looper.getMainLooper());
    }

    public static final boolean d(Runnable runnable) {
        return a.post(runnable);
    }
}