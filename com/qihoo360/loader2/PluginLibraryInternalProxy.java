package com.qihoo360.loader2;

import android.app.Activity;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.utils.Consts;
import com.qihoo360.i.Factory;
import com.qihoo360.i.Factory2;
import com.qihoo360.i.IPluginManager;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.compat.CompatConfig;
import com.qihoo360.replugin.component.activity.ActivityInjector;
import com.qihoo360.replugin.helper.HostConfigHelper;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.helper.LogRelease;
import com.qihoo360.replugin.model.PluginInfo;
import com.qihoo360.replugin.utils.ReflectUtils;
import java.io.File;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;

public class PluginLibraryInternalProxy {
    PmBase a;

    public boolean s(Context context, Intent intent) {
        StringBuilder stringBuilder;
        boolean z = LogDebug.a;
        String str = "ws001";
        if (z) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("start context: intent=");
            stringBuilder.append(intent);
            PluginServiceManager.a(str, stringBuilder.toString());
        }
        String str2 = IPluginManager.KEY_COMPATIBLE;
        if (intent.getBooleanExtra(str2, false)) {
            PmBase.g(intent);
            if (z) {
                PluginServiceManager.a(str, "start context: COMPATIBLE is true, direct start");
            }
            return false;
        }
        String stringExtra = intent.getStringExtra(IPluginManager.KEY_ACTIVITY);
        if (TextUtils.isEmpty(stringExtra)) {
            ComponentName component = intent.getComponent();
            if (component != null) {
                stringExtra = component.getClassName();
                if (z) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("start context: custom context=");
                    stringBuilder2.append(context);
                    PluginServiceManager.a(str, stringBuilder2.toString());
                }
            }
        }
        if (this.a.u(stringExtra) != null) {
            PmBase.g(intent);
            if (z) {
                PluginServiceManager.a(str, "start context: context is container, direct start");
            }
            return false;
        }
        CharSequence stringExtra2 = intent.getStringExtra(IPluginManager.KEY_PLUGIN);
        ComponentName component2 = intent.getComponent();
        if (component2 != null) {
            if (z) {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("isHookingClass(");
                stringBuilder3.append(stringExtra2);
                stringBuilder3.append(",");
                stringBuilder3.append(component2.getClassName());
                stringBuilder3.append(") = ");
                stringBuilder3.append(o(stringExtra2, component2.getClassName()));
                PluginServiceManager.a("loadClass", stringBuilder3.toString());
            }
            if (o(stringExtra2, component2.getClassName())) {
                intent.putExtra(str2, true);
                intent.setComponent(new Postcard(PluginContext.getPackageName(), component2.getClassName()));
                context.startActivity(intent);
                return false;
            }
        }
        if (TextUtils.isEmpty(stringExtra2)) {
            if (context instanceof Activity) {
                stringExtra2 = b((Activity) context);
            }
            if (z) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("start context: custom plugin is empty, query plugin=");
                stringBuilder.append(stringExtra2);
                PluginServiceManager.a(str, stringBuilder.toString());
            }
        }
        if (TextUtils.isEmpty(stringExtra2)) {
            stringExtra2 = RePlugin.fetchPluginNameByClassLoader(context.getClassLoader());
        }
        if (TextUtils.isEmpty(stringExtra2)) {
            PmBase.g(intent);
            if (z) {
                PluginServiceManager.a(str, "start context: plugin and context is empty, direct start");
            }
            return false;
        }
        int intExtra = intent.getIntExtra(IPluginManager.KEY_PROCESS, IPluginManager.PROCESS_AUTO);
        PmBase.g(intent);
        return Factory.startActivityWithNoInjectCN(context, intent, stringExtra2, stringExtra, intExtra);
    }

    public boolean t(Context context, Intent intent, String str, String str2, int i, boolean z) {
        StringBuilder stringBuilder;
        boolean z2 = LogDebug.a;
        String str3 = " process=";
        String str4 = " activity=";
        String str5 = " plugin=";
        String str6 = "ws001";
        if (z2) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("start activity: intent=");
            stringBuilder2.append(intent);
            stringBuilder2.append(str5);
            stringBuilder2.append(str);
            stringBuilder2.append(str4);
            stringBuilder2.append(str2);
            stringBuilder2.append(str3);
            stringBuilder2.append(i);
            stringBuilder2.append(" download=");
            stringBuilder2.append(z);
            PluginServiceManager.a(str6, stringBuilder2.toString());
        }
        if (z && PluginStatusController.b(str) == 0) {
            if (z2) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("plugin=");
                stringBuilder.append(str);
                stringBuilder.append(" not found, start download ...");
                PluginServiceManager.a(str6, stringBuilder.toString());
            }
            if (p(context, str)) {
                return RePlugin.getConfig().b().onPluginNotExistsForActivity(context, str, intent, i);
            }
        }
        if (z2) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("isHookingClass(");
            stringBuilder.append(str);
            stringBuilder.append(" , ");
            stringBuilder.append(str2);
            stringBuilder.append(") = ");
            stringBuilder.append(Factory2.isDynamicClass(str, str2));
            PluginServiceManager.a("loadClass", stringBuilder.toString());
        }
        StringBuilder stringBuilder3;
        if (Factory2.isDynamicClass(str, str2)) {
            intent.putExtra(IPluginManager.KEY_COMPATIBLE, true);
            intent.setComponent(new Postcard(PluginContext.getPackageName(), str2));
            context.startActivity(intent);
            return true;
        } else if (PluginStatusController.b(str) < 0) {
            if (z2) {
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append("PluginLibraryInternalProxy.startActivity(): Plugin Disabled. pn=");
                stringBuilder3.append(str);
                PluginServiceManager.a(str6, stringBuilder3.toString());
            }
            return RePlugin.getConfig().b().onPluginNotExistsForActivity(context, str, intent, i);
        } else {
            if (!RePlugin.isPluginDexExtracted(str)) {
                PluginDesc e = PluginDesc.e(str);
                if (e != null && e.h()) {
                    if (z2) {
                        stringBuilder3 = new StringBuilder();
                        stringBuilder3.append("PM.startActivity(): Large Plugin! p=");
                        stringBuilder3.append(str);
                        PluginServiceManager.a(str6, stringBuilder3.toString());
                    }
                    return RePlugin.getConfig().b().onLoadLargePluginForActivity(context, str, intent, i);
                }
            }
            Intent pluginIntent = new PluginIntent(intent);
            if (!(TextUtils.isEmpty(str) || TextUtils.isEmpty(str2))) {
                pluginIntent.setComponent(new Postcard(str, str2));
            }
            ComponentName d = this.a.q.d(intent, str, str2, i);
            if (d == null) {
                if (z2) {
                    StringBuilder stringBuilder4 = new StringBuilder();
                    stringBuilder4.append("plugin cn not found: intent=");
                    stringBuilder4.append(intent);
                    stringBuilder4.append(str5);
                    stringBuilder4.append(str);
                    stringBuilder4.append(str4);
                    stringBuilder4.append(str2);
                    stringBuilder4.append(str3);
                    stringBuilder4.append(i);
                    PluginServiceManager.a(str6, stringBuilder4.toString());
                }
                return false;
            }
            intent.setComponent(d);
            if (z2) {
                StringBuilder stringBuilder5 = new StringBuilder();
                stringBuilder5.append("start activity: real intent=");
                stringBuilder5.append(intent);
                PluginServiceManager.a(str6, stringBuilder5.toString());
            }
            context.startActivity(intent);
            RePlugin.getConfig().d().onPrepareStartPitActivity(context, pluginIntent, intent);
            return true;
        }
    }

    public void i(Activity activity, Bundle bundle) {
        StringBuilder stringBuilder;
        boolean z = LogDebug.a;
        String str = "ws001";
        if (z) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("activity create: ");
            stringBuilder.append(activity.getClass().getName());
            stringBuilder.append(" this=");
            stringBuilder.append(activity.hashCode());
            stringBuilder.append(" taskid=");
            stringBuilder.append(activity.getTaskId());
            PluginServiceManager.a(str, stringBuilder.toString());
        }
        if (activity.getIntent() != null) {
            try {
                Intent pluginIntent = new PluginIntent(activity.getIntent());
                PluginIntent pluginIntent2 = new PluginIntent(pluginIntent);
                String f = pluginIntent2.f();
                String a = pluginIntent2.a();
                int g = pluginIntent2.g();
                String b = pluginIntent2.b();
                int c = pluginIntent2.c();
                String str2 = " activity=";
                if (z) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("activity create: name=");
                    stringBuilder2.append(f);
                    stringBuilder2.append(str2);
                    stringBuilder2.append(a);
                    stringBuilder2.append(" process=");
                    stringBuilder2.append(g);
                    stringBuilder2.append(" container=");
                    stringBuilder2.append(b);
                    stringBuilder2.append(" counter=");
                    stringBuilder2.append(c);
                    PluginServiceManager.a(str, stringBuilder2.toString());
                }
                StringBuilder stringBuilder3;
                if (!TextUtils.equals(a, activity.getClass().getName())) {
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("a.c.1: a=");
                    stringBuilder3.append(a);
                    stringBuilder3.append(" l=");
                    stringBuilder3.append(activity.getClass().getName());
                    LogRelease.e(str, stringBuilder3.toString());
                    PMF.c(activity, pluginIntent);
                    return;
                } else if (z) {
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("perfect: container=");
                    stringBuilder3.append(b);
                    stringBuilder3.append(" plugin=");
                    stringBuilder3.append(f);
                    stringBuilder3.append(str2);
                    stringBuilder3.append(a);
                    LogDebug.e(str, stringBuilder3.toString());
                }
            } catch (Throwable th) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("a.c.2: exception: ");
                stringBuilder.append(th.getMessage());
                LogRelease.c(str, stringBuilder.toString(), th);
            }
        }
        ActivityState activityState = null;
        if (activity.getComponentName() != null) {
            activityState = this.a.p.d.l(activity.getComponentName().getClassName());
        }
        if (activityState == null) {
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("a.c1: l=");
            stringBuilder4.append(activity.getClass().getName());
            LogRelease.b(str, stringBuilder4.toString());
            return;
        }
        this.a.p.d.g(activityState.c, activity, activityState.a);
        try {
            PluginProcessMain.t().regActivity(PluginManager.c, activityState.c, activityState.a, activity.getClass().getName());
        } catch (Throwable th2) {
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append("a.c2: ");
            stringBuilder5.append(th2.getMessage());
            LogRelease.c(str, stringBuilder5.toString(), th2);
        }
        if (bundle != null) {
            bundle.setClassLoader(activity.getClassLoader());
        }
        Intent intent = activity.getIntent();
        if (intent != null) {
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("set activity intent cl=");
                stringBuilder.append(activity.getClassLoader());
                PluginServiceManager.a(str, stringBuilder.toString());
            }
            intent.setExtrasClassLoader(activity.getClassLoader());
        }
        ActivityInjector.inject(activity, activityState.c, activityState.d);
    }

    public void k(Activity activity) {
        StringBuilder stringBuilder;
        String str = "ws001";
        if (LogDebug.a) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("activity destroy: ");
            stringBuilder.append(activity.getClass().getName());
            stringBuilder.append(" this=");
            stringBuilder.append(activity.hashCode());
            stringBuilder.append(" taskid=");
            stringBuilder.append(activity.getTaskId());
            PluginServiceManager.a(str, stringBuilder.toString());
        }
        this.a.p.d.h(activity);
        ActivityState activityState = null;
        if (activity.getComponentName() != null) {
            activityState = this.a.p.d.l(activity.getComponentName().getClassName());
        }
        if (activityState == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("p a h a d c f p a ");
            stringBuilder.append(activity.getClass().getName());
            LogRelease.b(str, stringBuilder.toString());
            return;
        }
        try {
            PluginProcessMain.t().unregActivity(PluginManager.c, activityState.c, activityState.a, activity.getClass().getName());
        } catch (Throwable th) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ur.a: ");
            stringBuilder2.append(th.getMessage());
            LogRelease.c(str, stringBuilder2.toString(), th);
        }
        RePlugin.getConfig().d().onActivityDestroyed(activity);
    }

    public boolean u(Activity activity, Intent intent, int i, Bundle bundle) {
        String g = g(activity, intent);
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("start activity with startActivityForResult: intent=");
            stringBuilder.append(intent);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        if (TextUtils.isEmpty(g)) {
            return false;
        }
        ComponentName component = intent.getComponent();
        if (component == null) {
            return false;
        }
        ComponentName loadPluginActivity = Factory.loadPluginActivity(intent, g, component.getClassName(), IPluginManager.PROCESS_AUTO);
        if (loadPluginActivity == null) {
            return false;
        }
        intent.setComponent(loadPluginActivity);
        if (VERSION.SDK_INT >= 16) {
            activity.startActivityForResult(intent, i, bundle);
        } else {
            activity.startActivityForResult(intent, i);
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0072  */
    /* JADX WARNING: Missing block: B:14:0x006b, code:
            if (r7 != 0) goto L_0x006d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int h(Activity activity, Intent intent) {
        int e = e(activity);
        int intExtra = intent.getIntExtra("__themeId", 0);
        if (intExtra == 0) {
            intExtra = activity.getApplicationInfo().theme;
        }
        int d = d();
        if (LaunchModeStates.e(intExtra)) {
            d = 16973840;
        }
        boolean z = LogDebug.a;
        String str = "theme";
        if (z) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("defaultThemeId = ");
            stringBuilder.append(d);
            PluginServiceManager.a(str, stringBuilder.toString());
            stringBuilder = new StringBuilder();
            stringBuilder.append("dynamicThemeId = ");
            stringBuilder.append(e);
            PluginServiceManager.a(str, stringBuilder.toString());
            stringBuilder = new StringBuilder();
            stringBuilder.append("manifestThemeId = ");
            stringBuilder.append(intExtra);
            PluginServiceManager.a(str, stringBuilder.toString());
        }
        if (e != -1) {
            if (e == d) {
                if (intExtra != 0) {
                }
                e = d;
            }
            if (z) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("themeId = ");
                stringBuilder2.append(e);
                PluginServiceManager.a(str, stringBuilder2.toString());
            }
            return e;
        }
        e = intExtra;
        if (z) {
        }
        return e;
    }

    private boolean p(Context context, String str) {
        File file = new File(RePlugin.getConfig().e(), PluginStatusController.b(str));
        String str2 = "ws001";
        StringBuilder stringBuilder;
        if (file.exists()) {
            boolean z = LogDebug.a;
            if (z) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("isNeedToDownload(): V5 file exists. Extracting... Plugin = ");
                stringBuilder2.append(str);
                PluginServiceManager.a(str2, stringBuilder2.toString());
            }
            if (MP.f(file.getAbsolutePath()) == null) {
                if (z) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("isNeedToDownload(): V5 file is invalid. Plugin = ");
                    stringBuilder.append(str);
                    PluginServiceManager.a(str2, stringBuilder.toString());
                }
                return true;
            }
            if (z) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("isNeedToDownload(): V5 file is Okay. Loading... Plugin = ");
                stringBuilder.append(str);
                PluginServiceManager.a(str2, stringBuilder.toString());
            }
            return false;
        }
        if (LogDebug.a) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("isNeedToDownload(): V5 file not exists. Plugin = ");
            stringBuilder.append(str);
            PluginServiceManager.a(str2, stringBuilder.toString());
        }
        return true;
    }

    public JSONArray c(String str) {
        List<PluginInfo> c = MP.c(false);
        JSONArray jSONArray = new JSONArray();
        synchronized (PluginTable.a) {
            for (PluginInfo pluginInfo : c) {
                if (TextUtils.isEmpty(str) || TextUtils.equals(pluginInfo.getName(), str)) {
                    jSONArray.put(pluginInfo.getJSON());
                }
            }
        }
        return jSONArray;
    }

    public void j(Activity activity, Bundle bundle) {
        StringBuilder stringBuilder;
        String str = "ws001";
        if (LogDebug.a) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("activity create before: ");
            stringBuilder.append(activity.getClass().getName());
            stringBuilder.append(" this=");
            stringBuilder.append(activity.hashCode());
            stringBuilder.append(" taskid=");
            stringBuilder.append(activity.getTaskId());
            PluginServiceManager.a(str, stringBuilder.toString());
        }
        if (bundle != null) {
            bundle.setClassLoader(activity.getClassLoader());
            try {
                bundle.remove("android:support:fragments");
            } catch (Throwable th) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("a.c.b1: ");
                stringBuilder.append(th.getMessage());
                LogRelease.c(str, stringBuilder.toString(), th);
            }
        }
        Intent intent = activity.getIntent();
        if (intent != null) {
            intent.setExtrasClassLoader(activity.getClassLoader());
            activity.setTheme(h(activity, intent));
        }
    }

    public void l(Activity activity, Bundle bundle) {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("activity restore instance state: ");
            stringBuilder.append(activity.getClass().getName());
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        if (bundle != null) {
            bundle.setClassLoader(activity.getClassLoader());
            Set<String> keySet = bundle.keySet();
            if (keySet != null) {
                for (String str : keySet) {
                    Object obj = bundle.get(str);
                    if (obj instanceof Bundle) {
                        ((Bundle) obj).setClassLoader(activity.getClassLoader());
                    }
                }
            }
        }
    }

    private static int d() {
        String str = "androidx.appcompat.R$style";
        if (HostConfigHelper.m) {
            try {
                boolean z = CompatConfig.a;
                return ((Integer) ReflectUtils.i(PluginStatusController.b(str), "Theme_AppCompat")).intValue();
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            } catch (IllegalAccessException e2) {
                e2.printStackTrace();
            } catch (NoSuchFieldException e3) {
                e3.printStackTrace();
            }
        }
        return 16973830;
    }

    private static String g(Activity activity, Intent intent) {
        String packageName = intent.getComponent() != null ? intent.getComponent().getPackageName() : "";
        return (TextUtils.isEmpty(packageName) || packageName.contains(Consts.DOT)) ? RePlugin.fetchPluginNameByClassLoader(activity.getClassLoader()) : packageName;
    }

    public Context a(Activity activity, Context context) {
        Plugin H = this.a.H(activity.getClass().getClassLoader());
        if (H != null) {
            return H.i.c(context);
        }
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("PACM: createActivityContext: can't found plugin object for activity=");
            stringBuilder.append(activity.getClass().getName());
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        return null;
    }

    private String b(Activity activity) {
        ActivityState l = activity.getComponentName() != null ? this.a.p.d.l(activity.getComponentName().getClassName()) : null;
        return l != null ? l.c : null;
    }

    PluginLibraryInternalProxy(PmBase pmBase) {
        this.a = pmBase;
    }

    private int e(Activity activity) {
        try {
            return ((Integer) ReflectUtils.e(activity.getClassLoader(), "android.view.ContextThemeWrapper", "getThemeResId", activity, null, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public String f(String str) {
        return this.a.m(str);
    }

    public void m(Service service) {
        this.a.n(service);
    }

    public void n(Service service) {
        this.a.o(service);
    }

    public boolean o(String str, String str2) {
        return this.a.v(str, str2);
    }

    public boolean q(String str, String str2, String str3, Class cls) {
        return this.a.c(str, str2, "", str3, cls);
    }

    public boolean r(String str, String str2, String str3, String str4) {
        return this.a.c(str, str2, str3, str4, null);
    }

    public Resources v(String str) {
        this.a.N(str);
        return;
    }
}