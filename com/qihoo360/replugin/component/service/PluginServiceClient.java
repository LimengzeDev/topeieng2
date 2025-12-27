package com.qihoo360.replugin.component.service;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ServiceInfo;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.alibaba.android.arouter.facade.Postcard;
import com.qihoo360.i.Factory;
import com.qihoo360.loader2.PMF;
import com.qihoo360.loader2.PluginStatusController;
import com.qihoo360.replugin.component.ComponentList;
import com.qihoo360.replugin.component.service.server.IPluginServiceServer;
import com.qihoo360.replugin.component.utils.PluginClientHelper;
import com.qihoo360.replugin.component.utils.PluginClientHelper.ShouldCallSystem;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.helper.LogRelease;

public class PluginServiceClient {
    private static PluginServiceServerFetcher a = new PluginServiceServerFetcher();
    private static PluginServiceDispatcherManager b = new PluginServiceDispatcherManager();
    private static Handler c = new Handler(Looper.getMainLooper());
    private static Messenger d = new Messenger(c);

    public static boolean bindService(Context context, Intent intent, ServiceConnection serviceConnection, int i, boolean z) {
        ComponentName a = PluginClientHelper.a(context, intent.getComponent());
        int a2 = a(a);
        String str = "ws001";
        if (a2 == Integer.MAX_VALUE) {
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("PSS.bindService(): Call SystemAPI: in=");
                stringBuilder.append(intent);
                PluginServiceManager.a(str, stringBuilder.toString());
            }
            if (!z) {
                return context.bindService(intent, serviceConnection, i);
            }
            throw new ShouldCallSystem();
        }
        intent.setComponent(a);
        IPluginServiceServer c = a.c(a2);
        boolean z2 = false;
        if (c == null) {
            LogRelease.b(str, "psc.bs: pss n");
            return false;
        }
        try {
            if (c.bindService(intent, b.b(serviceConnection, context, c, i, a2).g(), i, d) != 0) {
                z2 = true;
            }
            return z2;
        } catch (Throwable th) {
            LogRelease.c(str, "psc.bs: pss e", th);
            return false;
        }
    }

    public static ComponentName startService(Context context, Intent intent, boolean z) {
        ComponentName b = b(context, intent);
        int a = a(b);
        String str = "ws001";
        if (a == Integer.MAX_VALUE) {
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("PSS.startService(): Call SystemAPI: in=");
                stringBuilder.append(intent);
                PluginServiceManager.a(str, stringBuilder.toString());
            }
            if (!z) {
                return context.startService(intent);
            }
            throw new ShouldCallSystem();
        }
        intent.setComponent(b);
        IPluginServiceServer c = a.c(a);
        if (c == null) {
            LogRelease.b(str, "psc.ss: pss n");
            return null;
        }
        try {
            return c.startService(intent, d);
        } catch (Throwable th) {
            LogRelease.c(str, "psc.ss: pss e", th);
            return null;
        }
    }

    public static boolean stopService(Context context, Intent intent, boolean z) {
        ComponentName a = PluginClientHelper.a(context, intent.getComponent());
        int a2 = a(a);
        String str = "ws001";
        if (a2 == Integer.MAX_VALUE) {
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("PSS.stopService(): Call SystemAPI: in=");
                stringBuilder.append(intent);
                PluginServiceManager.a(str, stringBuilder.toString());
            }
            if (!z) {
                return context.stopService(intent);
            }
            throw new ShouldCallSystem();
        }
        intent.setComponent(a);
        IPluginServiceServer c = a.c(a2);
        z = false;
        if (c == null) {
            LogRelease.b(str, "psc.sts: pss n");
            return false;
        }
        try {
            if (c.stopService(intent, d) != 0) {
                z = true;
            }
            return z;
        } catch (Throwable th) {
            LogRelease.c(str, "psc.sts: pss e", th);
            return false;
        }
    }

    private static int a(ComponentName componentName) {
        if (componentName == null) {
            return Integer.MAX_VALUE;
        }
        String packageName = componentName.getPackageName();
        ComponentList queryPluginComponentList = Factory.queryPluginComponentList(packageName);
        String str = "PluginServiceClient";
        StringBuilder stringBuilder;
        if (queryPluginComponentList == null) {
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("getProcessByComponentName(): Fetch Component List Error! pn=");
                stringBuilder.append(packageName);
                Log.e(str, stringBuilder.toString());
            }
            return Integer.MAX_VALUE;
        }
        IBinder service = queryPluginComponentList.getService(componentName.getClassName());
        if (service == null) {
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("getProcessByComponentName(): Not register! pn=");
                stringBuilder.append(packageName);
                Log.e(str, stringBuilder.toString());
            }
            return Integer.MAX_VALUE;
        }
        int intValue = PluginStatusController.b(service.processName).intValue();
        if (LogDebug.a) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("getProcessByComponentName(): Okay! Process=");
            stringBuilder2.append(intValue);
            stringBuilder2.append("; pn=");
            stringBuilder2.append(packageName);
            Log.d(str, stringBuilder2.toString());
        }
        return intValue;
    }

    private static ComponentName b(Context context, Intent intent) {
        String fetchPluginName = Factory.fetchPluginName(context.getClassLoader());
        if (intent.getComponent() != null) {
            return PluginClientHelper.a(context, intent.getComponent());
        }
        if (!TextUtils.isEmpty(intent.getAction())) {
            ComponentList queryPluginComponentList = Factory.queryPluginComponentList(fetchPluginName);
            if (queryPluginComponentList != null) {
                Pair serviceAndPluginByIntent = queryPluginComponentList.getServiceAndPluginByIntent(context, intent);
                if (serviceAndPluginByIntent != null) {
                    return new Postcard((String) serviceAndPluginByIntent.second, ((ServiceInfo) serviceAndPluginByIntent.first).name);
                }
            }
        } else if (LogDebug.a) {
            PluginServiceManager.a("ws001", "PSS.startService(): No Component and no Action");
        }
        return null;
    }

    public static boolean unbindService(Context context, ServiceConnection serviceConnection, boolean z) {
        String str = "ws001";
        if (z) {
            try {
                if (LogDebug.a) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("PSS.unbindService(): First, We call SystemAPI: sc=");
                    stringBuilder.append(serviceConnection);
                    PluginServiceManager.a(str, stringBuilder.toString());
                }
                context.unbindService(serviceConnection);
            } catch (Throwable unused) {
            }
        }
        ServiceDispatcher a = b.a(context, serviceConnection);
        if (a == null) {
            LogRelease.b(str, "psc.us: sd n");
            return false;
        }
        IPluginServiceServer c = a.c(a.h());
        if (c == null) {
            LogRelease.b(str, "psc.us: pss n");
            return false;
        }
        try {
            return c.unbindService(a.g());
        } catch (Throwable th) {
            LogRelease.c(str, "psc.us: pss e", th);
            return false;
        }
    }

    public static void stopSelf(Service service) {
        try {
            PMF.j(new Intent(service, service.getClass()));
        } catch (Throwable th) {
            LogRelease.c("ws001", "pss.ss: pf f", th);
        }
    }

    public static boolean bindService(Context context, Intent intent, ServiceConnection serviceConnection, int i) {
        return bindService(context, intent, serviceConnection, i, false);
    }

    public static ComponentName startService(Context context, Intent intent) {
        return startService(context, intent, false);
    }

    public static boolean stopService(Context context, Intent intent) {
        return stopService(context, intent, false);
    }

    public static boolean unbindService(Context context, ServiceConnection serviceConnection) {
        return unbindService(context, serviceConnection, true);
    }
}