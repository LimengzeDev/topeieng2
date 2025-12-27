package com.qihoo360.loader2;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.qihoo360.i.IPluginManager;
import com.qihoo360.replugin.helper.LogRelease;
import java.util.Set;

class PluginIntent {
    private final Intent a;

    private final int d(String str, int i) {
        Set<String> categories = this.a.getCategories();
        if (categories != null) {
            CharSequence substring;
            for (String str2 : categories) {
                if (str2.startsWith(str)) {
                    substring = str2.substring(str.length());
                    break;
                }
            }
            substring = "";
            if (!TextUtils.isEmpty(substring)) {
                try {
                    return Integer.parseInt(substring);
                } catch (Throwable th) {
                    LogRelease.c("ws001", th.getMessage(), th);
                }
            }
        }
        return i;
    }

    private final String h(String str) {
        Set<String> categories = this.a.getCategories();
        if (categories != null) {
            for (String str2 : categories) {
                if (str2.startsWith(str)) {
                    return str2.substring(str.length());
                }
            }
        }
        return null;
    }

    private final void i(String str) {
        Set<String> categories = this.a.getCategories();
        if (categories != null) {
            for (String str2 : categories) {
                if (str2.startsWith(str)) {
                    this.a.removeCategory(str2);
                    return;
                }
            }
        }
    }

    PluginIntent(Intent intent) {
        this.a = intent;
    }

    private final void m(String str, int i) {
        i(str);
        Intent intent = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(i);
        intent.addCategory(stringBuilder.toString());
    }

    private final void p(String str, String str2) {
        i(str);
        Intent intent = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(str2);
        intent.addCategory(stringBuilder.toString());
    }

    final String e() {
        ComponentName component = this.a.getComponent();
        return component != null ? component.getClassName() : null;
    }

    final String a() {
        return h("activity:");
    }

    final String b() {
        return h("container:");
    }

    final int c() {
        return d("counter:", 0);
    }

    final String f() {
        return h("plugin:");
    }

    final int g() {
        return d("process:", IPluginManager.PROCESS_AUTO);
    }

    final void j(String str) {
        p("activity:", str);
    }

    final void k(String str) {
        p("container:", str);
    }

    final void l(int i) {
        m("counter:", i);
    }

    final PackageInfo n(String str) {
        p("plugin:", str);
        return;
    }

    final void o(int i) {
        m("process:", i);
    }
}