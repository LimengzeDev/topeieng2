package com.qihoo360.replugin.component.utils;

import android.content.ComponentName;
import android.content.Context;
import android.text.TextUtils;
import com.alibaba.android.arouter.facade.Postcard;
import com.qihoo360.i.Factory;
import com.qihoo360.loader2.PluginContext;
import com.qihoo360.loader2.PluginStatusController;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.base.IPC;
import com.qihoo360.replugin.component.process.PluginProcessHost;
import com.qihoo360.replugin.helper.HostConfigHelper;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.helper.LogRelease;
import java.util.Map;

public class PluginClientHelper {

    public static class ShouldCallSystem extends RuntimeException {
        private static final long serialVersionUID = -2987516993124234548L;
    }

    public static ComponentName a(Context context, ComponentName componentName) {
        if (componentName == null) {
            return null;
        }
        if (!TextUtils.equals(componentName.getPackageName(), PluginContext.getPackageName())) {
            return componentName;
        }
        String fetchPluginName = Factory.fetchPluginName(context.getClassLoader());
        String str = "ws001";
        StringBuilder stringBuilder;
        if (TextUtils.isEmpty(fetchPluginName)) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("pch.iibc: pn is n. n=");
            stringBuilder.append(componentName);
            LogRelease.b(str, stringBuilder.toString());
        } else if (!TextUtils.equals(fetchPluginName, RePlugin.PLUGIN_NAME_MAIN)) {
            if (LogDebug.a) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("PluginClientHelper.iibc(): Call Plugin! n=");
                stringBuilder2.append(componentName);
                PluginServiceManager.a(str, stringBuilder2.toString());
            }
            return new Postcard(fetchPluginName, componentName.getClassName());
        } else if (LogDebug.a) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("PluginClientHelper.iibc(): Call Main! n=");
            stringBuilder.append(componentName);
            PluginServiceManager.a(str, stringBuilder.toString());
        }
        return componentName;
    }

    public static int b(String str) {
        if (!TextUtils.isEmpty(str)) {
            String toLowerCase = str.toLowerCase();
            if (toLowerCase.contains(HostConfigHelper.c.toLowerCase())) {
                return Integer.valueOf(-2);
            }
            if (TextUtils.equals(toLowerCase, IPC.getPersistentProcessName().toLowerCase())) {
                return Integer.valueOf(-2);
            }
            int b = PluginStatusController.b(str.toLowerCase());
            Map map = PluginProcessHost.a;
            if (map.containsKey(b)) {
                return (Integer) map.get(b);
            }
        }
        return Integer.valueOf(-1);
    }
}