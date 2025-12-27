package com.alibaba.android.arouter.facade.annotation;

public @interface Route {
    int extras();

    String group();

    String name();

    String path();

    int priority();
}