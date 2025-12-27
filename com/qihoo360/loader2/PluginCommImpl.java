package com.qihoo360.loader2;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.res.Resources;
import android.net.Uri;
import android.net.Uri.Builder;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.thread.CancelableCountDownLatch;
import com.qihoo360.i.IModule;
import com.qihoo360.i.IPluginManager;
import com.qihoo360.mobilesafe.svcmanager.QihooServiceManager;
import com.qihoo360.replugin.IHostBinderFetcher;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.base.IPC;
import com.qihoo360.replugin.component.ComponentList;
import com.qihoo360.replugin.component.process.PluginProcessHost;
import com.qihoo360.replugin.component.provider.PluginProviderHelper;
import com.qihoo360.replugin.component.utils.IntentMatcherHelper;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.helper.LogRelease;
import com.qihoo360.replugin.model.PluginInfo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PluginCommImpl {
    Context a;
    PmBase b;

    /* JADX WARNING: Removed duplicated region for block: B:34:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00b2 A:{RETURN} */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00b2 A:{RETURN} */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00b3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public ComponentName d(Intent intent, String str, String str2, int i) {
        Throwable th;
        CharSequence charSequence;
        StringBuilder stringBuilder;
        String str3 = "ws001";
        PluginBinderInfo cancelableCountDownLatch = new CancelableCountDownLatch(1);
        ActivityInfo b;
        try {
            b = b(str, str2, intent);
            if (b == null) {
                try {
                    if (LogDebug.a) {
                        PluginServiceManager.a(str3, "PACM: bindActivity: activity not found");
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    charSequence = null;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("l.p.a spp|aac: ");
                    stringBuilder.append(th.getMessage());
                    LogRelease.c(str3, stringBuilder.toString(), th);
                    if (TextUtils.isEmpty(charSequence)) {
                    }
                }
            } else {
                intent.putExtra("__themeId", b.theme);
                boolean z = LogDebug.a;
                if (z) {
                    PluginServiceManager.a("theme", String.format("intent.putExtra(%s, %s);", new Object[]{b.name, Integer.valueOf(b.theme)}));
                }
                String str4 = b.processName;
                if (str4 != null) {
                    i = PluginStatusController.b(str4).intValue();
                }
                IPluginClient i2 = MP.i(str, i, cancelableCountDownLatch);
                if (i2 != null) {
                    if (i2.asBinder().isBinderAlive()) {
                        charSequence = i2.allocActivityContainer(str, i, b.name, intent);
                        if (z) {
                            try {
                                stringBuilder = new StringBuilder();
                                stringBuilder.append("alloc success: container=");
                                stringBuilder.append(charSequence);
                                stringBuilder.append(" plugin=");
                                stringBuilder.append(str);
                                stringBuilder.append(" activity=");
                                stringBuilder.append(str2);
                                LogDebug.e(str3, stringBuilder.toString());
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        if (TextUtils.isEmpty(charSequence)) {
                            return null;
                        }
                        PmBase.g(intent);
                        PluginIntent pluginIntent = new PluginIntent(intent);
                        pluginIntent.n(str);
                        pluginIntent.j(b.name);
                        pluginIntent.o(IPluginManager.PROCESS_AUTO);
                        pluginIntent.k(charSequence);
                        pluginIntent.l(0);
                        return new Postcard(PluginContext.getPackageName(), charSequence);
                    }
                }
                return null;
            }
        } catch (Throwable th4) {
            th = th4;
            charSequence = null;
            b = charSequence;
            stringBuilder = new StringBuilder();
            stringBuilder.append("l.p.a spp|aac: ");
            stringBuilder.append(th.getMessage());
            LogRelease.c(str3, stringBuilder.toString(), th);
            if (TextUtils.isEmpty(charSequence)) {
            }
        }
    }

    public IBinder i(String str, String str2, int i) {
        if (IPC.isPersistentProcess() && i == -2) {
            return h(str, str2);
        }
        if (IPC.isUIProcess() && i == -1) {
            return h(str, str2);
        }
        int b = PluginStatusController.b(IPC.getCurrentProcessName());
        Map map = PluginProcessHost.a;
        if (map.containsKey(b) && i == ((Integer) map.get(b)).intValue()) {
            return h(str, str2);
        }
        if (i != -2) {
            return QihooServiceManager.getPluginService(this.a, str, str2);
        }
        try {
            return PluginProcessMain.t().queryPluginBinder(str, str2);
        } catch (Throwable th) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("q.p.b: ");
            stringBuilder.append(th.getMessage());
            LogRelease.c("ws001", stringBuilder.toString(), th);
            return null;
        }
    }

    public IBinder h(String str, String str2) {
        boolean z = LogDebug.a;
        String str3 = " binder=";
        String str4 = "ws001";
        if (z) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("query: name=");
            stringBuilder.append(str);
            stringBuilder.append(str3);
            stringBuilder.append(str2);
            PluginServiceManager.a(str4, stringBuilder.toString());
        }
        IHostBinderFetcher j = this.b.j(str);
        if (j != null) {
            if (z) {
                PluginServiceManager.a(str4, "use buildin plugin");
            }
            return j.query(str2);
        }
        Plugin x = this.b.x(str);
        if (x != null) {
            return x.p(str2);
        }
        if (z) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("query: not found plugin,  name=");
            stringBuilder2.append(str);
            stringBuilder2.append(str3);
            stringBuilder2.append(str2);
            PluginServiceManager.a(str4, stringBuilder2.toString());
        }
        return null;
    }

    public IModule j(String str, Class<? extends IModule> cls) {
        boolean z = LogDebug.a;
        String str2 = " class=";
        String str3 = "ws001";
        if (z) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("query: name=");
            stringBuilder.append(str);
            stringBuilder.append(str2);
            stringBuilder.append(cls.getName());
            PluginServiceManager.a(str3, stringBuilder.toString());
        }
        HashMap i = this.b.i(str);
        if (i != null) {
            return (IModule) i.get(cls.getName());
        }
        Plugin x = this.b.x(str);
        if (x != null) {
            return x.q(cls);
        }
        if (z) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("query: not found plugin,  name=");
            stringBuilder2.append(str);
            stringBuilder2.append(str2);
            stringBuilder2.append(cls.getName());
            PluginServiceManager.a(str3, stringBuilder2.toString());
        }
        return null;
    }

    public ActivityInfo b(String str, String str2, Intent intent) {
        Plugin x = this.b.x(str);
        if (x == null) {
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("PACM: bindActivity: may be invalid plugin name or load plugin failed: plugin=");
                stringBuilder.append(x);
                PluginServiceManager.a("ws001", stringBuilder.toString());
            }
            return null;
        }
        return !TextUtils.isEmpty(str2) ? x.i.i.getActivity(str2) : IntentMatcherHelper.b(this.a, str, intent);
    }

    public Uri f(String str, String str2, int i) {
        PluginBinderInfo cancelableCountDownLatch = new CancelableCountDownLatch(3);
        try {
            if (MP.i(str, i, cancelableCountDownLatch) == null) {
                return null;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(PluginContext.getPackageName());
            stringBuilder.append(".loader.p.pr");
            stringBuilder.append(cancelableCountDownLatch.c);
            return new Builder().scheme("content").encodedAuthority(stringBuilder.toString()).encodedPath(RePlugin.PLUGIN_NAME_MAIN).build();
        } catch (Throwable th) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("l.p.p spp: ");
            stringBuilder2.append(th.getMessage());
            LogRelease.c("ws001", stringBuilder2.toString(), th);
            return null;
        }
    }

    public ComponentName g(String str, String str2, int i) {
        PluginBinderInfo cancelableCountDownLatch = new CancelableCountDownLatch(2);
        try {
            if (MP.i(str, i, cancelableCountDownLatch) == null) {
                return null;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(PluginContext.getPackageName());
            stringBuilder.append(".loader.s.Service");
            stringBuilder.append(cancelableCountDownLatch.c);
            return new Postcard(PluginContext.getPackageName(), stringBuilder.toString());
        } catch (Throwable th) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("l.p.p spp: ");
            stringBuilder2.append(th.getMessage());
            LogRelease.c("ws001", stringBuilder2.toString(), th);
            return null;
        }
    }

    public ClassLoader k(String str) {
        ClassLoader r = Plugin.r(Plugin.t(str));
        if (r != null) {
            return r;
        }
        Plugin A = this.b.A(str, this);
        if (A != null) {
            return A.i.h;
        }
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("not found plugin=");
            stringBuilder.append(str);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        return null;
    }

    public ComponentList l(String str) {
        ComponentList s = Plugin.s(Plugin.t(str));
        if (s != null) {
            return s;
        }
        Plugin B = this.b.B(str, this);
        if (B != null) {
            return B.i.i;
        }
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("not found plugin=");
            stringBuilder.append(str);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        return null;
    }

    public PackageInfo n(String str) {
        PackageInfo u = Plugin.u(Plugin.t(str));
        if (u != null) {
            return u;
        }
        Plugin B = this.b.B(str, this);
        if (B != null) {
            return B.i.e;
        }
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("not found plugin=");
            stringBuilder.append(str);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        return null;
    }

    public IBinder p(String str) {
        Resources v = Plugin.v(Plugin.t(str));
        if (v != null) {
            return v;
        }
        Plugin F = this.b.F(str, this);
        if (F != null) {
            return F.i.f;
        }
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("not found plugin=");
            stringBuilder.append(str);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        return null;
    }

    public boolean c(String str) {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("isPluginLoaded: name=");
            stringBuilder.append(str);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        Plugin l = this.b.l(str);
        return l == null ? false : l.k();
    }

    public ClassLoader e(PluginInfo pluginInfo) {
        Plugin D = this.b.D(pluginInfo, this, 2, false);
        if (D != null) {
            return D.i.h;
        }
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("not found plugin=");
            stringBuilder.append(pluginInfo.getName());
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        return null;
    }

    public Context m(String str) {
        Plugin x = this.b.x(str);
        if (x != null) {
            return x.i.g;
        }
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("not found plugin=");
            stringBuilder.append(str);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        return null;
    }

    public List<ActivityInfo> q(Intent intent) {
        IPluginHost t = PluginProcessMain.t();
        if (t != null) {
            try {
                return t.queryPluginsReceiverList(intent);
            } catch (Throwable th) {
                if (LogDebug.a) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Query PluginsReceiverList fail:");
                    stringBuilder.append(th.toString());
                    PluginProviderHelper.c("ws001", stringBuilder.toString());
                }
            }
        }
        return null;
    }

    PluginCommImpl(Context context, PmBase pmBase) {
        this.a = context;
        this.b = pmBase;
    }

    public String a(ClassLoader classLoader) {
        if (classLoader == this.a.getClassLoader()) {
            return RePlugin.PLUGIN_NAME_MAIN;
        }
        Plugin H = this.b.H(classLoader);
        return H == null ? null : H.a.getName();
    }

    public PackageInfo o(String str, int i) {
        str = Plugin.w(str);
        return !TextUtils.isEmpty(str) ? n(str) : null;
    }

    public boolean r(Context context, Intent intent, String str, String str2, int i) {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("start activity: intent=");
            stringBuilder.append(intent);
            stringBuilder.append(" plugin=");
            stringBuilder.append(str);
            stringBuilder.append(" activity=");
            stringBuilder.append(str2);
            stringBuilder.append(" process=");
            stringBuilder.append(i);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        return this.b.r.t(context, intent, str, str2, i, true);
    }

    public boolean s(Activity activity, Intent intent, int i, Bundle bundle) {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("startActivityForResult: intent=");
            stringBuilder.append(intent);
            stringBuilder.append(" requestCode=");
            stringBuilder.append(i);
            stringBuilder.append(" options=");
            stringBuilder.append(bundle);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        return this.b.r.u(activity, intent, i, bundle);
    }
}