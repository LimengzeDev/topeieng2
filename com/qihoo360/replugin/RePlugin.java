package com.qihoo360.replugin;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.qihoo360.i.Factory;
import com.qihoo360.i.Factory2;
import com.qihoo360.i.IPluginManager;
import com.qihoo360.loader2.CertUtils;
import com.qihoo360.loader2.DumpUtils;
import com.qihoo360.loader2.MP;
import com.qihoo360.loader2.PMF;
import com.qihoo360.loader2.PluginUtils;
import com.qihoo360.mobilesafe.api.Tasks;
import com.qihoo360.mobilesafe.svcmanager.QihooServiceManager;
import com.qihoo360.replugin.base.IPC;
import com.qihoo360.replugin.component.ComponentList;
import com.qihoo360.replugin.component.app.PluginApplicationClient;
import com.qihoo360.replugin.component.provider.PluginProviderHelper;
import com.qihoo360.replugin.debugger.DebuggerReceivers;
import com.qihoo360.replugin.helper.HostConfigHelper;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.model.PluginInfo;
import com.qihoo360.replugin.packages.PluginFastInstallProviderProxy;
import com.qihoo360.replugin.packages.PluginManagerProxy;
import com.qihoo360.replugin.packages.PluginRunningList;
import com.qihoo360.replugin.packages.RePluginInstaller;
import java.io.File;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public class RePlugin {
    public static final String PLUGIN_NAME_MAIN = "main";
    public static final String PROCESS_AUTO = "-2147483648";
    public static final String PROCESS_PERSIST = "-2";
    public static final String PROCESS_UI = "-1";
    private static RePluginConfig a;

    public static class App {
        static boolean a;
        static AtomicBoolean b = new AtomicBoolean(false);

        public static void a(Application application, RePluginConfig rePluginConfig) {
            String str = "RePlugin";
            if (a) {
                if (LogDebug.a) {
                    PluginServiceManager.a(str, "attachBaseContext: Already called");
                }
                return;
            }
            RePluginInternal.c(application);
            RePlugin.a = rePluginConfig;
            RePlugin.a.g(application);
            IProvider.init(application);
            if (LogDebug.a && RePlugin.getConfig().i()) {
                LogDebug.f(str, "act=, init, flag=, Start, pn=, framework, func=, attachBaseContext, lib=, RePlugin");
            }
            HostConfigHelper.a();
            PMF.g(application);
            PMF.g(application);
            PMF.b();
            a = true;
        }

        public static void c() {
            if (!a) {
                throw new IllegalStateException();
            } else if (b.compareAndSet(false, true)) {
                Tasks.a();
                PMF.a();
                if (!IPC.isPersistentProcess()) {
                    Loader.c(RePluginInternal.b());
                }
                if (LogDebug.a && RePlugin.getConfig().i()) {
                    LogDebug.f("RePlugin", "act=, init, flag=, End, pn=, framework, func=, onCreate, lib=, RePlugin");
                }
            }
        }

        public static void b(Configuration configuration) {
            if (VERSION.SDK_INT < 14) {
                PluginApplicationClient.n(configuration);
            }
        }

        public static void d() {
            if (VERSION.SDK_INT < 14) {
                PluginApplicationClient.o();
            }
        }

        public static void e(int i) {
            if (VERSION.SDK_INT < 14) {
                PluginApplicationClient.p(i);
            }
        }
    }

    public static PluginInfo install(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        }
        File uniqueKeyTreeMap = new UniqueKeyTreeMap(str);
        String str2 = "RePlugin";
        StringBuilder stringBuilder;
        if (!uniqueKeyTreeMap.exists()) {
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("install: File not exists. path=");
                stringBuilder.append(str);
                PluginProviderHelper.c(str2, stringBuilder.toString());
            }
            return null;
        } else if (uniqueKeyTreeMap.isFile()) {
            if (str.startsWith("p-n-")) {
                String absolutePath = getConfig().e().getAbsolutePath();
                if (!str.startsWith(absolutePath)) {
                    if (LogDebug.a) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("install: Must be installed from the specified path. Path=");
                        stringBuilder2.append(str);
                        stringBuilder2.append("; Allowed=");
                        stringBuilder2.append(absolutePath);
                        PluginProviderHelper.c(str2, stringBuilder2.toString());
                    }
                    return null;
                }
            }
            return MP.f(str);
        } else {
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("install: Not a valid file. path=");
                stringBuilder.append(str);
                PluginProviderHelper.c(str2, stringBuilder.toString());
            }
            return null;
        }
    }

    public static int fetchResourceIdByName(String str, String str2) {
        PackageInfo fetchPackageInfo = fetchPackageInfo(str);
        String str3 = "; resName=";
        String str4 = "RePlugin";
        StringBuilder stringBuilder;
        if (fetchPackageInfo == null) {
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("fetchResourceIdByName: Plugin not found. pn=");
                stringBuilder.append(str);
                stringBuilder.append(str3);
                stringBuilder.append(str2);
                PluginProviderHelper.c(str4, stringBuilder.toString());
            }
            return 0;
        }
        Resources fetchResources = fetchResources(str);
        if (fetchResources == null) {
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("fetchResourceIdByName: Plugin not found (fetchResources). pn=");
                stringBuilder.append(str);
                stringBuilder.append(str3);
                stringBuilder.append(str2);
                PluginProviderHelper.c(str4, stringBuilder.toString());
            }
            return 0;
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(fetchPackageInfo.packageName);
        stringBuilder2.append(":");
        stringBuilder2.append(str2);
        return fetchResources.getIdentifier(stringBuilder2.toString(), null, null);
    }

    public static <T extends View> T fetchViewByLayoutName(String str, String str2, ViewGroup viewGroup) {
        StringBuilder stringBuilder;
        Context fetchContext = fetchContext(str);
        String str3 = "; layoutName=";
        String str4 = "RePlugin";
        if (fetchContext == null && LogDebug.a) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("fetchViewByLayoutName: Plugin not found. pn=");
            stringBuilder.append(str);
            stringBuilder.append(str3);
            stringBuilder.append(str2);
            PluginProviderHelper.c(str4, stringBuilder.toString());
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("layout/");
        stringBuilder.append(str2);
        int fetchResourceIdByName = fetchResourceIdByName(str, stringBuilder.toString());
        if (fetchResourceIdByName > 0) {
            return LayoutInflater.from(fetchContext).inflate(fetchResourceIdByName, viewGroup);
        }
        if (LogDebug.a) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("fetchViewByLayoutName: fetch failed! pn=");
            stringBuilder2.append(str);
            stringBuilder2.append(str3);
            stringBuilder2.append(str2);
            PluginProviderHelper.c(str4, stringBuilder2.toString());
        }
        return null;
    }

    public static boolean preload(String str) {
        PluginInfo pluginInfo = getPluginInfo(str);
        if (pluginInfo != null) {
            return preload(pluginInfo);
        }
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("preload: Plugin not found! pn=");
            stringBuilder.append(str);
            PluginProviderHelper.c("RePlugin", stringBuilder.toString());
        }
        return false;
    }

    public static boolean startActivity(Context context, Intent intent) {
        ComponentName component = intent.getComponent();
        return component == null ? false : Factory.startActivityWithNoInjectCN(context, intent, component.getPackageName(), component.getClassName(), IPluginManager.PROCESS_AUTO);
    }

    public static void addCertSignature(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new UniqueKeyTreeMap("arg is null");
        }
        CertUtils.a.add(str.toUpperCase());
    }

    public static boolean uninstall(String str) {
        if (!TextUtils.isEmpty(str)) {
            return MP.g(str);
        }
        throw new IllegalArgumentException();
    }

    public static String convertToPnFile(String str) {
        File b = RePluginInstaller.b(RePluginInternal.b(), str);
        return b != null ? b.getAbsolutePath() : null;
    }

    public static Intent createIntent(String str, String str2) {
        Intent intent = new Intent();
        intent.setComponent(createComponentName(str, str2));
        return intent;
    }

    public static boolean enableDebugger(Context context, boolean z) {
        if (context != null && z) {
            new DebuggerReceivers().e(context);
        }
        return true;
    }

    public static int getPluginVersion(String str) {
        PluginInfo b = MP.b(str, false);
        return b == null ? -1 : b.getVersion();
    }

    public static boolean isPluginDexExtracted(String str) {
        PluginInfo b = MP.b(str, false);
        return b != null && b.isDexExtracted();
    }

    public static boolean isPluginRunning(String str) {
        try {
            return PluginManagerProxy.f(str);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean isPluginRunningInProcess(String str, String str2) {
        try {
            return PluginManagerProxy.g(str, str2);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean isPluginUsed(String str) {
        PluginInfo b = MP.b(str, false);
        return b != null && b.isUsed();
    }

    public static void registerInstalledReceiver(Context context, BroadcastReceiver broadcastReceiver) {
        PluginUtils.a(context).b(broadcastReceiver, new UniqueKeyTreeMap("com.qihoo360.loader2.ACTION_NEW_PLUGIN"));
    }

    public static ComponentName createComponentName(String str, String str2) {
        return new Postcard(str, str2);
    }

    public static void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        DumpUtils.a(fileDescriptor, printWriter, strArr);
    }

    public static IBinder fetchBinder(String str, String str2) {
        return Factory.query(str, str2);
    }

    public static IBinder fetchBinder(String str, String str2, String str3) {
        return Factory.query(str, str2, Integer.parseInt(str3));
    }

    public static ClassLoader fetchClassLoader(String str) {
        return Factory.queryPluginClassLoader(str);
    }

    public static ComponentList fetchComponentList(String str) {
        return Factory.queryPluginComponentList(str);
    }

    public static Context fetchContext(String str) {
        return Factory.queryPluginContext(str);
    }

    public static PackageInfo fetchPackageInfo(String str) {
        return Factory.queryPluginPackageInfo(str);
    }

    public static String fetchPluginNameByClassLoader(ClassLoader classLoader) {
        return Factory.fetchPluginName(classLoader);
    }

    public static Resources fetchResources(String str) {
        return Factory.queryPluginResouces(str);
    }

    public static RePluginConfig getConfig() {
        return a;
    }

    public static IBinder getGlobalBinder(String str) {
        return QihooServiceManager.getService(RePluginInternal.b(), str);
    }

    public static PluginInfo getPluginInfo(String str) {
        return MP.b(str, true);
    }

    public static List<PluginInfo> getPluginInfoList() {
        return MP.c(true);
    }

    public static PluginRunningList getRunningPlugins() {
        return PluginManagerProxy.d();
    }

    public static String[] getRunningProcessesByPlugin(String str) {
        return PluginManagerProxy.e(str);
    }

    public static boolean isCurrentPersistentProcess() {
        return IPC.isPersistentProcess();
    }

    public static boolean isForDev() {
        return RePluginInternal.a;
    }

    public static boolean isHookingClass(ComponentName componentName) {
        return Factory2.isDynamicClass(componentName.getPackageName(), componentName.getClassName());
    }

    public static boolean isPluginInstalled(String str) {
        return MP.b(str, false) != null;
    }

    public static boolean preload(PluginInfo pluginInfo) {
        return pluginInfo == null ? false : PluginFastInstallProviderProxy.b(RePluginInternal.b(), pluginInfo);
    }

    public static boolean registerGlobalBinder(String str, IBinder iBinder) {
        return QihooServiceManager.addService(RePluginInternal.b(), str, iBinder);
    }

    public static boolean registerGlobalBinderDelayed(String str, IBinderGetter iBinderGetter) {
        return QihooServiceManager.addService(RePluginInternal.b(), str, iBinderGetter);
    }

    public static void registerHookingClass(String str, ComponentName componentName, Class cls) {
        Factory2.registerDynamicClass(str, componentName.getPackageName(), componentName.getClassName(), cls);
    }

    public static void registerHostBinder(IHostBinderFetcher iHostBinderFetcher) {
        MP.e(PLUGIN_NAME_MAIN, iHostBinderFetcher);
    }

    public static boolean startActivity(Context context, Intent intent, String str, String str2) {
        return Factory.startActivity(context, intent, str, str2, IPluginManager.PROCESS_AUTO);
    }

    public static boolean startActivityForResult(Activity activity, Intent intent, int i) {
        return Factory2.startActivityForResult(activity, intent, i, null);
    }

    public static boolean startActivityForResult(Activity activity, Intent intent, int i, Bundle bundle) {
        return Factory2.startActivityForResult(activity, intent, i, bundle);
    }

    public static boolean unregisterGlobalBinder(String str) {
        return QihooServiceManager.removeService(RePluginInternal.b(), str, null);
    }

    public static void unregisterHookingClass(String str) {
        Factory2.unregisterDynamicClass(str);
    }

    public static String getVersion() {
        return "0.0.7";
    }
}