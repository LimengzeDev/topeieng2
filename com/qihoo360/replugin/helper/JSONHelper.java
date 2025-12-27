package com.qihoo360.replugin.helper;

import com.qihoo360.replugin.RePluginInternal;
import org.json.JSONException;
import org.json.JSONObject;

public class JSONHelper {
    private static final boolean a = RePluginInternal.a;

    public static <T> void a(JSONObject jSONObject, String str, T t) {
        try {
            jSONObject.put(str, t);
        } catch (JSONException e) {
            if (a) {
                e.printStackTrace();
            }
        }
    }
}