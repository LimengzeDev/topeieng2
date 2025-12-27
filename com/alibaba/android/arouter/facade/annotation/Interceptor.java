package com.alibaba.android.arouter.facade.annotation;

public @interface Interceptor {
    String name();

    int priority();
}