package com.qihoo360.replugin.component.provider;

import android.content.ContentProvider;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.arouter.facade.enums.RouteType;
import com.qihoo360.i.Factory;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.component.ComponentList;
import com.qihoo360.replugin.helper.LogDebug;
import com.xs.utils.LocalLog;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PluginProviderHelper {
    private final String a;
    Map<String, ContentProvider> b = new HashMap();

    static class PluginUri {
        Uri a;
        String b;

        PluginUri() {
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.a);
            stringBuilder.append(" [");
            stringBuilder.append(this.b);
            stringBuilder.append("]");
            return stringBuilder.toString();
        }
    }

    private ContentProvider b(PluginUri pluginUri, String str) {
        ComponentList queryPluginComponentList = Factory.queryPluginComponentList(pluginUri.b);
        String str2 = "PluginProviderHelper";
        StringBuilder stringBuilder;
        if (queryPluginComponentList == null) {
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("installProvider(): Fetch Component List Error! auth=");
                stringBuilder.append(str);
                Log.e(str2, stringBuilder.toString());
            }
            return null;
        }
        ProviderInfo providerByAuthority = queryPluginComponentList.getProviderByAuthority(str);
        if (providerByAuthority == null) {
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("installProvider(): Not register! auth=");
                stringBuilder.append(str);
                Log.e(str2, stringBuilder.toString());
            }
            return null;
        }
        Context queryPluginContext = Factory.queryPluginContext(pluginUri.b);
        if (queryPluginContext == null) {
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("installProvider(): Fetch Context Error! auth=");
                stringBuilder.append(str);
                Log.e(str2, stringBuilder.toString());
            }
            return null;
        }
        ClassLoader classLoader = queryPluginContext.getClassLoader();
        if (classLoader == null) {
            if (LogDebug.a) {
                Log.e(str2, "installProvider(): ClassLoader is Null!");
            }
            return null;
        }
        try {
            ContentProvider contentProvider = (ContentProvider) classLoader.loadClass(providerByAuthority.name).newInstance();
            try {
                contentProvider.attachInfo(queryPluginContext, providerByAuthority);
                return contentProvider;
            } catch (Throwable th) {
                if (LogDebug.a) {
                    Log.e(str2, "installProvider(): Attach info fail!", th);
                }
                return null;
            }
        } catch (Throwable th2) {
            if (LogDebug.a) {
                Log.e(str2, "installProvider(): New instance fail!", th2);
            }
            return null;
        }
    }

    public PluginUri d(Uri uri) {
        boolean z = LogDebug.a;
        String str = "PluginProviderHelper";
        if (z) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("toPluginUri(): Start... Uri=");
            stringBuilder.append(uri);
            LocalLog.i(str, stringBuilder.toString());
        }
        if (TextUtils.equals(uri.getAuthority(), this.a)) {
            List pathSegments = uri.getPathSegments();
            StringBuilder stringBuilder2;
            if (pathSegments.size() < 2) {
                if (z) {
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("toPluginUri(): Less than 2 fragments, size=");
                    stringBuilder2.append(pathSegments.size());
                    Log.e(str, stringBuilder2.toString());
                }
                return null;
            }
            String str2 = (String) pathSegments.get(0);
            if (RePlugin.isPluginInstalled(str2)) {
                String c = c(uri.toString(), str2);
                PluginUri pluginUri = new PluginUri();
                pluginUri.b = str2;
                pluginUri.a = RouteType.parse(c);
                if (z) {
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("toPluginUri(): End! t-uri=");
                    stringBuilder2.append(pluginUri);
                    LocalLog.i(str, stringBuilder2.toString());
                }
                return pluginUri;
            }
            if (z) {
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("toPluginUri(): Plugin not exists! pn=");
                stringBuilder2.append(str2);
                Log.e(str, stringBuilder2.toString());
            }
            return null;
        }
        if (z) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("toPluginUri(): Authority error! auth=");
            stringBuilder3.append(uri.getAuthority());
            Log.e(str, stringBuilder3.toString());
        }
        return null;
    }

    public ContentProvider a(PluginUri pluginUri) {
        boolean z = LogDebug.a;
        String str = "PluginProviderHelper";
        if (z) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("getProvider(): Start... pu=");
            stringBuilder.append(pluginUri);
            LocalLog.i(str, stringBuilder.toString());
        }
        String authority = pluginUri.a.getAuthority();
        ContentProvider contentProvider = (ContentProvider) this.b.get(authority);
        if (contentProvider != null) {
            if (z) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("getProvider(): Exists! Return now. cp=");
                stringBuilder2.append(contentProvider);
                LocalLog.i(str, stringBuilder2.toString());
            }
            return contentProvider;
        }
        contentProvider = b(pluginUri, authority);
        if (contentProvider == null) {
            if (z) {
                Log.e(str, "getProvider(): Install fail!");
            }
            return null;
        }
        this.b.put(authority, contentProvider);
        if (z) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("getProvider(): Okay! pu=");
            stringBuilder3.append(pluginUri);
            stringBuilder3.append("; cp=");
            stringBuilder3.append(contentProvider);
            LocalLog.i(str, stringBuilder3.toString());
        }
        return contentProvider;
    }

    PluginProviderHelper(String str) {
        this.a = str;
    }

    private String c(String str, String str2) {
        int length = (((10 + this.a.length()) + 1) + str2.length()) + 1;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("content://");
        stringBuilder.append(str.substring(length, str.length()));
        return stringBuilder.toString();
    }
}