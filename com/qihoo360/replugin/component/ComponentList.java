package com.qihoo360.replugin.component;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.os.Environment;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.Pair;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.i.Factory;
import com.qihoo360.loader2.PluginManager;
import com.qihoo360.mobilesafe.parser.manifest.ManifestParser;
import com.qihoo360.replugin.component.utils.ApkCommentReader;
import com.qihoo360.replugin.component.utils.IntentMatcherHelper;
import com.qihoo360.replugin.ext.parser.AbstractApkParser;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.model.PluginInfo;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Set;

public class ComponentList {
    final HashMap<String, ActivityInfo> a = new HashMap();
    final HashMap<String, ProviderInfo> b = new HashMap();
    final HashMap<String, ProviderInfo> c = new HashMap();
    final HashMap<String, ServiceInfo> d = new HashMap();
    ApplicationInfo e = null;
    final HashMap<String, ActivityInfo> f = new HashMap();

    public ComponentList(PackageInfo packageInfo, String str, PluginInfo pluginInfo) {
        StringBuilder stringBuilder;
        ActivityInfo[] activityInfoArr = packageInfo.activities;
        String str2 = "ws001";
        if (activityInfoArr != null) {
            for (ActivityInfo activityInfo : activityInfoArr) {
                if (LogDebug.a) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("activity=");
                    stringBuilder.append(activityInfo.name);
                    PluginServiceManager.a(str2, stringBuilder.toString());
                }
                ApplicationInfo applicationInfo = activityInfo.applicationInfo;
                applicationInfo.sourceDir = str;
                if (activityInfo.processName == null) {
                    activityInfo.processName = applicationInfo.processName;
                }
                if (activityInfo.processName == null) {
                    activityInfo.processName = activityInfo.packageName;
                }
                this.a.put(activityInfo.name, activityInfo);
            }
        }
        ProviderInfo[] providerInfoArr = packageInfo.providers;
        if (providerInfoArr != null) {
            for (ProviderInfo providerInfo : providerInfoArr) {
                if (LogDebug.a) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("provider=");
                    stringBuilder.append(providerInfo.name);
                    stringBuilder.append("; auth=");
                    stringBuilder.append(providerInfo.authority);
                    PluginServiceManager.a(str2, stringBuilder.toString());
                }
                if (providerInfo.processName == null) {
                    providerInfo.processName = providerInfo.applicationInfo.processName;
                }
                if (providerInfo.processName == null) {
                    providerInfo.processName = providerInfo.packageName;
                }
                this.b.put(providerInfo.name, providerInfo);
                this.c.put(providerInfo.authority, providerInfo);
            }
        }
        ServiceInfo[] serviceInfoArr = packageInfo.services;
        if (serviceInfoArr != null) {
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                if (LogDebug.a) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("service=");
                    stringBuilder.append(serviceInfo.name);
                    PluginServiceManager.a(str2, stringBuilder.toString());
                }
                if (serviceInfo.processName == null) {
                    serviceInfo.processName = serviceInfo.applicationInfo.processName;
                }
                if (serviceInfo.processName == null) {
                    serviceInfo.processName = serviceInfo.packageName;
                }
                this.d.put(serviceInfo.name, serviceInfo);
            }
        }
        activityInfoArr = packageInfo.receivers;
        if (activityInfoArr != null) {
            for (ActivityInfo activityInfo2 : activityInfoArr) {
                if (LogDebug.a) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("receiver=");
                    stringBuilder2.append(activityInfo2.name);
                    PluginServiceManager.a(str2, stringBuilder2.toString());
                }
                if (activityInfo2.processName == null) {
                    activityInfo2.processName = activityInfo2.applicationInfo.processName;
                }
                if (activityInfo2.processName == null) {
                    activityInfo2.processName = activityInfo2.packageName;
                }
                this.f.put(activityInfo2.name, activityInfo2);
            }
        }
        int a = PluginManager.a(str);
        boolean z = LogDebug.a;
        if (z) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("\n解析插件 ");
            stringBuilder3.append(pluginInfo.getName());
            stringBuilder3.append(" : ");
            stringBuilder3.append(str);
            stringBuilder3.append("\nAndroidManifest: \n");
            stringBuilder3.append(a);
            PluginServiceManager.a(str2, stringBuilder3.toString());
        }
        ManifestParser.INS.parse(pluginInfo, a);
        ApplicationInfo applicationInfo2 = packageInfo.applicationInfo;
        this.e = applicationInfo2;
        if (applicationInfo2.dataDir == null) {
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append(Environment.getDataDirectory());
            String str3 = File.separator;
            stringBuilder4.append(str3);
            stringBuilder4.append("data");
            stringBuilder4.append(str3);
            stringBuilder4.append(this.e.packageName);
            applicationInfo2.dataDir = stringBuilder4.toString();
        }
        if (z) {
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append("mApplication: ");
            stringBuilder5.append(this.e);
            PluginServiceManager.a(str2, stringBuilder5.toString());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0074 A:{SYNTHETIC, Splitter: B:28:0x0074} */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0081 A:{SYNTHETIC, Splitter: B:35:0x0081} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static int a(String str) {
        IOException e;
        Throwable th;
        String c = ApkCommentReader.c(str);
        String str2 = "ws001";
        if (TextUtils.isEmpty(c)) {
            AbstractApkParser abstractApkParser = null;
            try {
                AbstractApkParser uniqueKeyTreeMap = new UniqueKeyTreeMap(str);
                try {
                    int b;
                    if (LogDebug.a) {
                        long currentTimeMillis = System.currentTimeMillis();
                        b = uniqueKeyTreeMap.b();
                        long currentTimeMillis2 = System.currentTimeMillis();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("从 apk 中解析 xml 耗时 ");
                        stringBuilder.append(currentTimeMillis2 - currentTimeMillis);
                        stringBuilder.append(" 毫秒");
                        PluginServiceManager.a(str2, stringBuilder.toString());
                    } else {
                        b = uniqueKeyTreeMap.b();
                    }
                    try {
                        uniqueKeyTreeMap.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    return b;
                } catch (IOException e3) {
                    e = e3;
                    abstractApkParser = uniqueKeyTreeMap;
                    try {
                        e.printStackTrace();
                        if (abstractApkParser != null) {
                        }
                        return "";
                    } catch (Throwable th2) {
                        th = th2;
                        if (abstractApkParser != null) {
                            try {
                                abstractApkParser.close();
                            } catch (IOException e22) {
                                e22.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    abstractApkParser = uniqueKeyTreeMap;
                    if (abstractApkParser != null) {
                    }
                    throw th;
                }
            } catch (IOException e4) {
                e = e4;
                e.printStackTrace();
                if (abstractApkParser != null) {
                    try {
                        abstractApkParser.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                return "";
            }
        }
        if (LogDebug.a) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("从 apk comment 中解析 xml:\n ");
            stringBuilder2.append(c);
            PluginServiceManager.a(str2, stringBuilder2.toString());
        }
        return c;
    }

    public Pair<ServiceInfo, String> getServiceAndPluginByIntent(Context context, Intent intent) {
        String action = intent.getAction();
        if (!TextUtils.isEmpty(action)) {
            Set<String> pluginsByActionWhenStartService = ManifestParser.INS.getPluginsByActionWhenStartService(action);
            if (pluginsByActionWhenStartService != null) {
                for (String str : pluginsByActionWhenStartService) {
                    ServiceInfo queryServiceInfo = Factory.queryServiceInfo(str, IntentMatcherHelper.a(context, intent, ManifestParser.INS.getServiceFilterMap(str)));
                    if (queryServiceInfo != null) {
                        return new Pair(queryServiceInfo, str);
                    }
                }
            }
        }
        return null;
    }

    public ActivityInfo[] getActivities() {
        return (ActivityInfo[]) this.a.values().toArray(new ActivityInfo[0]);
    }

    public ActivityInfo getActivity(String str) {
        return (ActivityInfo) this.a.get(str);
    }

    public HashMap<String, ActivityInfo> getActivityMap() {
        return this.a;
    }

    public ApplicationInfo getApplication() {
        return this.e;
    }

    public ProviderInfo getProvider(String str) {
        return (ProviderInfo) this.b.get(str);
    }

    public ProviderInfo getProviderByAuthority(String str) {
        return (ProviderInfo) this.c.get(str);
    }

    public HashMap<String, ProviderInfo> getProviderMap() {
        return this.c;
    }

    public ProviderInfo[] getProviders() {
        return (ProviderInfo[]) this.b.values().toArray(new ProviderInfo[0]);
    }

    public HashMap<String, ActivityInfo> getReceiverMap() {
        return this.f;
    }

    public ActivityInfo[] getReceivers() {
        return (ActivityInfo[]) this.f.values().toArray(new ActivityInfo[0]);
    }

    public ActivityInfo getReveiver(String str) {
        return (ActivityInfo) this.f.get(str);
    }

    public IBinder getService(String str) {
        return (ServiceInfo) this.d.get(str);
    }

    public HashMap<String, ServiceInfo> getServiceMap() {
        return this.d;
    }

    public ServiceInfo[] getServices() {
        return (ServiceInfo[]) this.d.values().toArray(new ServiceInfo[0]);
    }
}