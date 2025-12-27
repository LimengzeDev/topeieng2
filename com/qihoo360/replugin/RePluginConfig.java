package com.qihoo360.replugin;

import android.content.Context;
import com.qihoo360.replugin.RePlugin.App;
import com.qihoo360.replugin.helper.LogRelease;
import java.io.File;

public final class RePluginConfig {
    private RePluginCallbacks a;
    private RePluginEventCallbacks b;
    private File c;
    private boolean d = false;
    private boolean e = false;
    private boolean f = true;
    private boolean g = false;
    private int h = 4;

    void g(Context context) {
        if (this.c == null) {
            this.c = context.getFilesDir();
        }
        if (this.a == null) {
            this.a = new RePluginCallbacks(context);
        }
        if (this.b == null) {
            this.b = new RePluginEventCallbacks(context);
        }
    }

    private boolean a() {
        if (!App.a) {
            return true;
        }
        LogRelease.c("ws001", "rpc.cam: do not modify", new Throwable());
        return false;
    }

    public RePluginConfig k(RePluginCallbacks rePluginCallbacks) {
        if (!a()) {
            return this;
        }
        this.a = rePluginCallbacks;
        return this;
    }

    public RePluginConfig l(RePluginEventCallbacks rePluginEventCallbacks) {
        if (!a()) {
            return this;
        }
        this.b = rePluginEventCallbacks;
        return this;
    }

    public RePluginConfig m(boolean z) {
        if (!a()) {
            return this;
        }
        this.e = z;
        return this;
    }

    public RePluginConfig n(boolean z) {
        if (!a()) {
            return this;
        }
        this.d = z;
        return this;
    }

    public RePluginCallbacks b() {
        return this.a;
    }

    public int c() {
        return this.h;
    }

    public RePluginEventCallbacks d() {
        return this.b;
    }

    public File e() {
        return this.c;
    }

    public boolean f() {
        return this.d;
    }

    public boolean h() {
        return this.f;
    }

    public boolean i() {
        return this.g;
    }

    public boolean j() {
        return this.e;
    }
}