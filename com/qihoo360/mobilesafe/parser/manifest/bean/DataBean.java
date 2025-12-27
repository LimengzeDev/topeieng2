package com.qihoo360.mobilesafe.parser.manifest.bean;

import android.text.TextUtils;

public class DataBean {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;

    public int a() {
        if (TextUtils.isEmpty(this.f) && TextUtils.isEmpty(this.f)) {
            return 0;
        }
        return !TextUtils.isEmpty(this.g) ? 1 : 2;
    }

    public String toString() {
        return String.format("{scheme:%s, host:%s, mimeType:%s, path:%s, pathPattern:%s, pathPrefix:%s, port:%s}", new Object[]{this.a, this.b, this.d, this.f, this.g, this.e, this.c});
    }
}