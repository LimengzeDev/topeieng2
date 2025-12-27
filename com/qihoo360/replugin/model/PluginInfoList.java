package com.qihoo360.replugin.model;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.component.provider.PluginProviderHelper;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.utils.Charsets;
import com.qihoo360.replugin.utils.FileUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class PluginInfoList implements Iterable<PluginInfo> {
    private final ConcurrentHashMap<String, PluginInfo> a = new ConcurrentHashMap();

    public boolean h(Context context) {
        String str = "PluginInfoList";
        try {
            String u = FileUtils.u(g(context), Charsets.a);
            if (TextUtils.isEmpty(u)) {
                if (LogDebug.a) {
                    PluginProviderHelper.c(str, "load: Read Json error!");
                }
                return false;
            }
            JSONArray uniqueKeyTreeMap = new UniqueKeyTreeMap(u);
            for (int i = 0; i < uniqueKeyTreeMap.length(); i++) {
                JSONObject optJSONObject = uniqueKeyTreeMap.optJSONObject(i);
                PluginInfo createByJO = PluginInfo.createByJO(optJSONObject);
                if (createByJO == null) {
                    if (LogDebug.a) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("load: PluginInfo Invalid. Ignore! jo=");
                        stringBuilder.append(optJSONObject);
                        PluginProviderHelper.c(str, stringBuilder.toString());
                    }
                } else if (!RePlugin.getConfig().b().isPluginBlocked(createByJO)) {
                    c(createByJO);
                }
            }
            return true;
        } catch (IOException e) {
            if (LogDebug.a) {
                LogDebug.d(str, "load: Load error!", e);
            }
            return false;
        } catch (JSONException e2) {
            if (LogDebug.a) {
                LogDebug.d(str, "load: Parse Json Error!", e2);
            }
            return false;
        }
    }

    private void k(String str, PluginInfo pluginInfo) {
        if (!this.a.contains(pluginInfo)) {
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("updateMap=");
                stringBuilder.append(pluginInfo);
                stringBuilder.append(",address=");
                stringBuilder.append(System.identityHashCode(pluginInfo));
                Log.d("PluginInfoList", stringBuilder.toString());
            }
            if (this.a.containsKey(str)) {
                PluginInfo pluginInfo2 = (PluginInfo) this.a.get(str);
                if (pluginInfo2 != null) {
                    pluginInfo2.updateAll(pluginInfo);
                    this.a.put(str, pluginInfo2);
                } else {
                    this.a.put(str, pluginInfo);
                }
            } else {
                this.a.put(str, pluginInfo);
            }
        }
    }

    public boolean j(Context context) {
        try {
            void g = g(context);
            JSONArray jSONArray = new JSONArray();
            for (PluginInfo json : f()) {
                jSONArray.put(json.getJSON());
            }
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("save json into p.l=");
                stringBuilder.append(jSONArray.toString());
                Log.d("nopn", stringBuilder.toString());
            }
            FileUtils.z(g, jSONArray.toString(), Charsets.a);
            return true;
        } catch (IOException e) {
            if (LogDebug.a) {
                e.printStackTrace();
            }
            return false;
        }
    }

    private void c(PluginInfo pluginInfo) {
        if (pluginInfo != null) {
            if (!TextUtils.isEmpty(pluginInfo.getName())) {
                k(pluginInfo.getName(), pluginInfo);
            }
            if (!TextUtils.isEmpty(pluginInfo.getAlias())) {
                k(pluginInfo.getAlias(), pluginInfo);
            }
        }
    }

    private void g(Context context) {
    }

    public void b(PluginInfo pluginInfo) {
        if (pluginInfo != null) {
            if (!TextUtils.isEmpty(pluginInfo.getName())) {
                this.a.put(pluginInfo.getName(), pluginInfo);
            }
            if (!TextUtils.isEmpty(pluginInfo.getAlias())) {
                this.a.put(pluginInfo.getAlias(), pluginInfo);
            }
        }
    }

    private Collection<PluginInfo> f() {
        return new HashSet(this.a.values());
    }

    public void a(PluginInfo pluginInfo) {
        c(pluginInfo);
    }

    public List<PluginInfo> d() {
        return new ArrayList(f());
    }

    public PluginInfo e(String str) {
        return str != null ? (PluginInfo) this.a.get(str) : null;
    }

    public void i(String str) {
        this.a.remove(str);
    }

    public Iterator<PluginInfo> iterator() {
        return f().iterator();
    }
}