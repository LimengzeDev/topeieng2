package com.qihoo360.loader2;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.replugin.component.provider.PluginProviderHelper;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.model.PluginInfo;
import com.qihoo360.replugin.utils.Charsets;
import com.qihoo360.replugin.utils.CloseableUtils;
import com.qihoo360.replugin.utils.IOUtils;
import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class FinderBuiltin {
    private static final void b(InputStream inputStream, PxAll pxAll) throws IOException, JSONException {
        JSONArray uniqueKeyTreeMap = new UniqueKeyTreeMap(IOUtils.i(inputStream, Charsets.a));
        for (int i = 0; i < uniqueKeyTreeMap.length(); i++) {
            JSONObject jSONObject = uniqueKeyTreeMap.getJSONObject(i);
            if (jSONObject != null) {
                String str = "ws001";
                StringBuilder stringBuilder;
                if (!TextUtils.isEmpty(jSONObject.getString(PluginInfo.PI_NAME))) {
                    PluginInfo buildFromBuiltInJson = PluginInfo.buildFromBuiltInJson(jSONObject);
                    if (buildFromBuiltInJson.match()) {
                        boolean z = LogDebug.a;
                        if (z) {
                            StringBuilder stringBuilder2 = new StringBuilder();
                            stringBuilder2.append("built-in plugins config: item: ");
                            stringBuilder2.append(buildFromBuiltInJson);
                            PluginServiceManager.a(str, stringBuilder2.toString());
                        }
                        if (z) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("add builtin plugin=");
                            stringBuilder.append(buildFromBuiltInJson);
                            Log.d("nopn", stringBuilder.toString());
                        }
                        pxAll.a(buildFromBuiltInJson);
                    } else if (LogDebug.a) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("built-in plugins config: mismatch item: ");
                        stringBuilder.append(buildFromBuiltInJson);
                        PluginProviderHelper.c(str, stringBuilder.toString());
                    }
                } else if (LogDebug.a) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("built-in plugins config: invalid item: name is empty, json=");
                    stringBuilder.append(jSONObject);
                    PluginServiceManager.a(str, stringBuilder.toString());
                }
            }
        }
    }

    static final void a(Context context, PxAll pxAll) {
        String str = "ws001";
        Closeable closeable = null;
        try {
            closeable = context.getAssets().open("plugins-builtin.json");
            b(closeable, pxAll);
        } catch (FileNotFoundException unused) {
            if (LogDebug.a) {
                PluginProviderHelper.c(str, "plugins-builtin.json not found");
            }
        } catch (Throwable th) {
            if (LogDebug.a) {
                LogDebug.b(str, th.getMessage(), th);
            }
        }
        CloseableUtils.b(closeable);
    }
}