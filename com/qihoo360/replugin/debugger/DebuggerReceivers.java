package com.qihoo360.replugin.debugger;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.i.IPluginManager;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.component.provider.PluginProviderHelper;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.model.PluginInfo;

public class DebuggerReceivers {
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private BroadcastReceiver f;

    class DebugerReceiver extends BroadcastReceiver {
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action) && RePlugin.isCurrentPersistentProcess()) {
                if (action.equals(DebuggerReceivers.this.b)) {
                    a(context, intent);
                } else if (action.equals(DebuggerReceivers.this.c)) {
                    d(context, intent);
                } else if (action.equals(DebuggerReceivers.this.d)) {
                    b(context, intent);
                } else if (action.equals(DebuggerReceivers.this.e)) {
                    c(context, intent);
                }
            }
        }

        private boolean e(String str, boolean z) {
            PluginInfo install = RePlugin.install(str);
            String str2 = "DebugReceivers";
            if (install != null) {
                boolean z2 = LogDebug.a;
                if (z2) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("onInstall: Install Success! cur=");
                    stringBuilder.append(RePlugin.getPluginInfo(install.getName()));
                    LogDebug.e(str2, stringBuilder.toString());
                }
                if (z) {
                    StringBuilder stringBuilder2;
                    if (RePlugin.preload(install)) {
                        if (z2) {
                            stringBuilder2 = new StringBuilder();
                            stringBuilder2.append("onInstall: Preload Success! pn=");
                            stringBuilder2.append(install.getName());
                            LogDebug.e(str2, stringBuilder2.toString());
                        }
                        return true;
                    } else if (z2) {
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("onInstall: Preload Error! pn=");
                        stringBuilder2.append(install.getName());
                        PluginProviderHelper.c(str2, stringBuilder2.toString());
                    }
                }
            } else if (LogDebug.a) {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("onInstall: Install Error! path=");
                stringBuilder3.append(str);
                PluginProviderHelper.c(str2, stringBuilder3.toString());
            }
            return false;
        }

        private boolean g(String str, boolean z) {
            str = RePlugin.convertToPnFile(str);
            if (!TextUtils.isEmpty(str)) {
                return e(str, z);
            }
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onInstallByPn: Error! path=");
                stringBuilder.append(str);
                PluginProviderHelper.c("DebugReceivers", stringBuilder.toString());
            }
            return false;
        }

        private boolean h(Context context, String str, String str2) {
            if (!TextUtils.isEmpty(str2)) {
                return RePlugin.startActivity(context, RePlugin.createIntent(str, str2));
            }
            Intent uniqueKeyTreeMap = new UniqueKeyTreeMap("android.intent.action.MAIN");
            uniqueKeyTreeMap.addFlags(268435456);
            return RePlugin.startActivity(context, uniqueKeyTreeMap, str, null);
        }

        private boolean a(Context context, Intent intent) {
            f(intent.getStringExtra(PluginInfo.PI_PATH), TextUtils.equals(intent.getStringExtra("immediately"), "true"));
            return true;
        }

        private ComponentName b(Context context, Intent intent) {
            g(intent.getStringExtra(PluginInfo.PI_PATH), TextUtils.equals(intent.getStringExtra("immediately"), "true"));
            return 1;
        }

        private boolean c(Context context, Intent intent) {
            String stringExtra = intent.getStringExtra(IPluginManager.KEY_PLUGIN);
            return TextUtils.isEmpty(stringExtra) ? false : h(context, stringExtra, intent.getStringExtra(IPluginManager.KEY_ACTIVITY));
        }

        private boolean d(Context context, Intent intent) {
            String stringExtra = intent.getStringExtra(IPluginManager.KEY_PLUGIN);
            return TextUtils.isEmpty(stringExtra) ? false : RePlugin.uninstall(stringExtra);
        }

        DebugerReceiver() {
        }

        private boolean f(String str, boolean z) {
            return e(str, z);
        }
    }

    public boolean e(Context context) {
        if (this.f != null) {
            return true;
        }
        if (context == null) {
            return false;
        }
        this.a = context.getPackageName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.a);
        String str = ".replugin";
        stringBuilder.append(str);
        stringBuilder.append(".install");
        this.b = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(this.a);
        stringBuilder.append(str);
        stringBuilder.append(".uninstall");
        this.c = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(this.a);
        stringBuilder.append(str);
        stringBuilder.append(".install_with_pn");
        this.d = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(this.a);
        stringBuilder.append(str);
        stringBuilder.append(".start_activity");
        this.e = stringBuilder.toString();
        this.f = new DebugerReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(this.b);
        intentFilter.addAction(this.c);
        intentFilter.addAction(this.d);
        intentFilter.addAction(this.e);
        context.registerReceiver(this.f, intentFilter);
        return true;
    }
}