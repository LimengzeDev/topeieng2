package com.qihoo360.replugin.component.utils;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.net.Uri;
import com.qihoo360.i.Factory;
import com.qihoo360.mobilesafe.parser.manifest.ManifestParser;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.model.PluginInfo;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class IntentMatcherHelper {
    public static String a(Context context, Intent intent, Map<String, List<IntentFilter>> map) {
        if (map == null) {
            return null;
        }
        String action = intent.getAction();
        String resolveTypeIfNeeded = intent.resolveTypeIfNeeded(context.getContentResolver());
        Uri data = intent.getData();
        String scheme = intent.getScheme();
        Set categories = intent.getCategories();
        for (Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            List<IntentFilter> list = (List) entry.getValue();
            if (list != null) {
                for (IntentFilter match : list) {
                    int match2 = match.match(action, resolveTypeIfNeeded, scheme, data, categories, "ComponentList");
                    String str2 = ManifestParser.TAG;
                    if (match2 >= 0) {
                        if (LogDebug.a) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("IntentFilter 匹配成功: ");
                            stringBuilder.append((String) entry.getKey());
                            PluginServiceManager.a(str2, stringBuilder.toString());
                        }
                        return str;
                    } else if (LogDebug.a) {
                        String str3 = match2 != -4 ? match2 != -3 ? match2 != -2 ? match2 != -1 ? "unknown reason" : PluginInfo.PI_TYPE : "data" : "action" : "category";
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("  Filter did not match: ");
                        stringBuilder2.append(str3);
                        PluginServiceManager.a(str2, stringBuilder2.toString());
                    }
                }
                continue;
            }
        }
        return "";
    }

    public static ActivityInfo b(Context context, String str, Intent intent) {
        return str == null ? null : Factory.queryActivityInfo(str, a(context, intent, ManifestParser.INS.getActivityFilterMap(str)));
    }
}