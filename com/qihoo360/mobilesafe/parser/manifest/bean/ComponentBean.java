package com.qihoo360.mobilesafe.parser.manifest.bean;

import android.content.IntentFilter;
import java.util.List;

public class ComponentBean {
    public String a;
    public List<IntentFilter> b;

    public String toString() {
        return String.format("{name:%s, intent-filter.size():%s}", new Object[]{this.a, Integer.valueOf(this.b.size())});
    }
}