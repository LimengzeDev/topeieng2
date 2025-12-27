package com.tpln.plugin_load.impl;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.RePlugin.App;
import com.qihoo360.replugin.RePluginCallbacks;
import com.qihoo360.replugin.RePluginConfig;
import com.qihoo360.replugin.RePluginEventCallbacks;
import com.qihoo360.replugin.RePluginEventCallbacks.InstallResult;
import com.qihoo360.replugin.model.PluginInfo;
import com.qihoo360.replugin.utils.ReflectUtils;
import com.tpln.core.utils.L;
import com.tpln.core.utils.LDBus;
import com.tpln.plugin_load.bean.PluginEventBean;
import com.tpln.plugin_load.utils.PluginConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B\u0005¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\n\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J\n\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u000e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0006J\u0006\u0010\u0014\u001a\u00020\u0006J\u000e\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0003\u001a\u00020\u0004X.¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/tpln/plugin_load/impl/PluginProviderImpl;", "", "()V", "context", "Landroid/content/Context;", "attachBaseContext", "", "base", "Landroid/app/Application;", "useHostClass", "", "(Landroid/app/Application;Ljava/lang/Boolean;)V", "createCallbacks", "Lcom/qihoo360/replugin/RePluginCallbacks;", "createConfig", "Lcom/qihoo360/replugin/RePluginConfig;", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onCreate", "onLowMemory", "onTrimMemory", "level", "", "HostCallbacks", "HostEventCallbacks", "plugin-load_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: PluginProviderImpl.kt */
public final class PluginProviderImpl {
    private Context context;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J.\u0010\u0005\u001a\u00020\u00062\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J.\u0010\r\u001a\u00020\u00062\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"Lcom/tpln/plugin_load/impl/PluginProviderImpl$HostCallbacks;", "Lcom/qihoo360/replugin/RePluginCallbacks;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "onLoadLargePluginForActivity", "", "plugin", "", "intent", "Landroid/content/Intent;", "process", "", "onPluginNotExistsForActivity", "plugin-load_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: PluginProviderImpl.kt */
    private static final class HostCallbacks extends RePluginCallbacks {
        public boolean onLoadLargePluginForActivity(@Nullable Context context, @Nullable String str, @Nullable Intent intent, int i) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("PluginProviderImpl,onLoadLargePluginForActivity: p=");
            stringBuilder.append(str);
            stringBuilder.append("; process=");
            stringBuilder.append(i);
            stringBuilder.append("; i=");
            stringBuilder.append(intent);
            stringBuilder.append('\"');
            L.d(stringBuilder.toString());
            LDBus.INSTANCE.sendSpecial(PluginConstants.MSG_PLUGIN_INFO, new PluginEventBean(PluginConstants.LOAD_LARGE_PLUGIN_FOR_ACTIVITY, str, null, intent, null, null, Integer.valueOf(i), null, 180, null));
            return super.onLoadLargePluginForActivity(context, str, intent, i);
        }

        public boolean onPluginNotExistsForActivity(@Nullable Context context, @Nullable String str, @Nullable Intent intent, int i) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("PluginProviderImpl.onPluginNotExistsForActivity: Start download... p=");
            stringBuilder.append(str);
            stringBuilder.append("; i=");
            stringBuilder.append(intent);
            L.d(stringBuilder.toString());
            return super.onPluginNotExistsForActivity(context, str, intent, i);
        }

        public HostCallbacks(@NotNull Context context) {
            ReflectUtils.g(context, "context");
            super(context);
        }
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0012\u0010\u000e\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0012\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J&\u0010\u0014\u001a\u00020\u00062\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013H\u0016J$\u0010\u0016\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016¨\u0006\u001a"}, d2 = {"Lcom/tpln/plugin_load/impl/PluginProviderImpl$HostEventCallbacks;", "Lcom/qihoo360/replugin/RePluginEventCallbacks;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "onActivityDestroyed", "", "activity", "Landroid/app/Activity;", "onInstallPluginFailed", "path", "", "code", "Lcom/qihoo360/replugin/RePluginEventCallbacks$InstallResult;", "onInstallPluginSucceed", "info", "Lcom/qihoo360/replugin/model/PluginInfo;", "onPrepareAllocPitActivity", "intent", "Landroid/content/Intent;", "onPrepareStartPitActivity", "pittedIntent", "onStartActivityCompleted", "plugin", "result", "", "plugin-load_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: PluginProviderImpl.kt */
    private static final class HostEventCallbacks extends RePluginEventCallbacks {
        /* JADX WARNING: Missing block: B:7:0x0031, code:
            if (r4 == null) goto L_0x0033;
     */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onActivityDestroyed(@Nullable Activity activity) {
            String simpleName;
            String str;
            Activity activity2 = activity;
            Class cls = HostEventCallbacks.class;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("PluginProviderImpl,onActivityDestroyed! activity=");
            stringBuilder.append(activity2);
            stringBuilder.append("--plugin=");
            String str2 = null;
            stringBuilder.append(RePlugin.fetchPluginNameByClassLoader(activity2 != null ? activity.getClassLoader() : null));
            stringBuilder.append("--name=");
            if (activity2 != null) {
                simpleName = cls.getSimpleName();
            }
            simpleName = activity2 != null ? activity.getLocalClassName() : null;
            stringBuilder.append(simpleName);
            L.d(stringBuilder.toString());
            LDBus lDBus = LDBus.INSTANCE;
            String fetchPluginNameByClassLoader = RePlugin.fetchPluginNameByClassLoader(activity2 != null ? activity.getClassLoader() : null);
            if (activity2 != null) {
                String simpleName2 = cls.getSimpleName();
                if (simpleName2 != null) {
                    str = simpleName2;
                    lDBus.sendSpecial(PluginConstants.MSG_PLUGIN_INFO, new PluginEventBean(PluginConstants.ACTIVITY_DESTROYED, fetchPluginNameByClassLoader, str, null, null, null, null, null, 248, null));
                    super.onActivityDestroyed(activity);
                }
            }
            if (activity2 != null) {
                str2 = activity.getLocalClassName();
            }
            str = str2;
            lDBus.sendSpecial(PluginConstants.MSG_PLUGIN_INFO, new PluginEventBean(PluginConstants.ACTIVITY_DESTROYED, fetchPluginNameByClassLoader, str, null, null, null, null, null, 248, null));
            super.onActivityDestroyed(activity);
        }

        public void onInstallPluginFailed(@Nullable String str, @NotNull InstallResult installResult) {
            ReflectUtils.g(installResult, "code");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("PluginProviderImpl,onInstallPluginFailed: Failed! path=");
            stringBuilder.append(str);
            stringBuilder.append("; r=");
            stringBuilder.append(installResult);
            L.d(stringBuilder.toString());
            LDBus.INSTANCE.sendSpecial(PluginConstants.MSG_PLUGIN_INFO, new PluginEventBean(PluginConstants.INSTALL_PLUGIN_FAILED, str, "", null, null, null, null, null, 248, null));
            super.onInstallPluginFailed(str, installResult);
        }

        public void onPrepareAllocPitActivity(@Nullable Intent intent) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("PluginProviderImpl,onPrepareAllocPitActivity! intent=");
            stringBuilder.append(intent);
            L.d(stringBuilder.toString());
            LDBus.INSTANCE.sendSpecial(PluginConstants.MSG_PLUGIN_INFO, new PluginEventBean(PluginConstants.PREPARE_ALLOC_PIT_ACTIVITY, null, null, intent, null, null, null, null, 246, null));
            super.onPrepareAllocPitActivity(intent);
        }

        public void onPrepareStartPitActivity(@Nullable Context context, @Nullable Intent intent, @Nullable Intent intent2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("PluginProviderImpl,onPrepareStartPitActivity! intent=");
            stringBuilder.append(intent);
            stringBuilder.append("; pittedIntent=");
            stringBuilder.append(intent2);
            L.d(stringBuilder.toString());
            LDBus.INSTANCE.sendSpecial(PluginConstants.MSG_PLUGIN_INFO, new PluginEventBean(PluginConstants.PREPARE_START_PIT_ACTIVITY, null, null, intent, intent2, null, null, null, 230, null));
            super.onPrepareStartPitActivity(context, intent, intent2);
        }

        public void onStartActivityCompleted(@Nullable String str, @Nullable String str2, boolean z) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("PluginProviderImpl,onStartActivityCompleted! plugin=");
            stringBuilder.append(str);
            stringBuilder.append("; activity=");
            stringBuilder.append(str2);
            stringBuilder.append("; result=");
            stringBuilder.append(z);
            L.d(stringBuilder.toString());
            LDBus.INSTANCE.sendSpecial(PluginConstants.MSG_PLUGIN_INFO, new PluginEventBean(PluginConstants.START_ACTIVITY_COMPLETED, str, str2, null, null, null, null, Boolean.valueOf(z), 120, null));
            super.onStartActivityCompleted(str, str2, z);
        }

        public void onInstallPluginSucceed(@Nullable PluginInfo pluginInfo) {
            LDBus lDBus = LDBus.INSTANCE;
            String str = null;
            String packageName = pluginInfo != null ? pluginInfo.getPackageName() : null;
            if (pluginInfo != null) {
                str = pluginInfo.getName();
            }
            lDBus.sendSpecial(PluginConstants.MSG_PLUGIN_INFO, new PluginEventBean(PluginConstants.INSTALL_PLUGIN_SUCCEED, packageName, str, null, null, pluginInfo, null, null, 216, null));
            super.onInstallPluginSucceed(pluginInfo);
        }

        public HostEventCallbacks(@Nullable Context context) {
            super(context);
        }
    }

    public final void attachBaseContext(@NotNull Application application, @Nullable Boolean bool) {
        ReflectUtils.g(application, "base");
        this.context = application;
        RePluginConfig createConfig = createConfig();
        if (createConfig == null) {
            createConfig = new RePluginConfig();
        }
        RePluginCallbacks createCallbacks = createCallbacks();
        if (createCallbacks != null) {
            createConfig.k(createCallbacks);
        }
        if (Intrinsics.b(bool, Boolean.TRUE)) {
            createConfig.m(true);
        }
        App.a(application, createConfig);
    }

    private final RePluginConfig createConfig() {
        RePluginConfig rePluginConfig = new RePluginConfig();
        rePluginConfig.m(true);
        rePluginConfig.n(false);
        Context context = this.context;
        if (context != null) {
            rePluginConfig.l(new HostEventCallbacks(context));
            return rePluginConfig;
        }
        Intrinsics.x("context");
        throw null;
    }

    public static /* synthetic */ void attachBaseContext$default(PluginProviderImpl pluginProviderImpl, Application application, Boolean bool, int i, Object obj) {
        if ((i & 2) != 0) {
            bool = Boolean.FALSE;
        }
        pluginProviderImpl.attachBaseContext(application, bool);
    }

    private final RePluginCallbacks createCallbacks() {
        Context context = this.context;
        if (context != null) {
            return new HostCallbacks(context);
        }
        Intrinsics.x("context");
        throw null;
    }

    public final void onConfigurationChanged(@NotNull Configuration configuration) {
        ReflectUtils.g(configuration, "newConfig");
        App.b(configuration);
    }

    public final boolean onCreate() {
        App.c();
        return;
    }

    public final void onLowMemory() {
        App.d();
    }

    public final void onTrimMemory(int i) {
        App.e(i);
    }
}