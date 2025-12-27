package com.qihoo360.replugin.component.activity;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.android.arouter.facade.Postcard;
import com.qihoo360.i.Factory2;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.helper.LogDebug;

public class DynamicClassProxyActivity extends Activity {
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ComponentName component = getIntent().getComponent();
        if (component != null) {
            String className = component.getClassName();
            String pluginByDynamicClass = Factory2.getPluginByDynamicClass(className);
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("DynamicClassProxyActivity.onCreate(), plugin = ");
                stringBuilder.append(pluginByDynamicClass);
                stringBuilder.append(", class = ");
                stringBuilder.append(className);
                PluginServiceManager.a("loadClass", stringBuilder.toString());
            }
            if (!(TextUtils.isEmpty(pluginByDynamicClass) || RePlugin.isPluginInstalled(pluginByDynamicClass))) {
                Intent intent = new Intent();
                intent.setComponent(new Postcard(pluginByDynamicClass, className));
                RePlugin.getConfig().b().onPluginNotExistsForActivity(this, pluginByDynamicClass, intent, -1);
            }
        }
        finish();
    }
}