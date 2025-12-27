package com.qihoo360.replugin.base;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.android.arouter.thread.CancelableCountDownLatch;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public class ThreadUtils {
    private static Handler a = new Handler(Looper.getMainLooper());

    private static <T> T b(final Callable<T> callable, int i) throws Throwable {
        final AtomicReference atomicReference = new AtomicReference();
        final AtomicReference atomicReference2 = new AtomicReference();
        final CountDownLatch cancelableCountDownLatch = new CancelableCountDownLatch(1);
        a.post(new Runnable() {
            public void run() {
                try {
                    atomicReference.set(callable.call());
                } catch (Throwable th) {
                    atomicReference2.set(th);
                }
                cancelableCountDownLatch.countDown();
            }
        });
        try {
            cancelableCountDownLatch.await((long) i, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
        }
        Throwable th = (Throwable) atomicReference2.get();
        if (th == null) {
            return atomicReference.get();
        }
        throw th;
    }

    public static <T> T a(Callable<T> callable, int i) throws Throwable {
        return a.getLooper() == Looper.myLooper() ? callable.call() : b(callable, i);
    }
}