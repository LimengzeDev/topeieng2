package com.alibaba.android.arouter.thread;

import java.util.concurrent.CountDownLatch;

public class CancelableCountDownLatch extends CountDownLatch {
    public void cancel() {
        while (getCount() > 0) {
            countDown();
        }
    }

    public CancelableCountDownLatch(int i) {
    }
}