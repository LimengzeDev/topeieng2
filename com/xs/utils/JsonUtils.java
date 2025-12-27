package com.xs.utils;

import android.text.TextUtils;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.core.entity.BasicUrlsEntity;
import com.core.entity.GingerEndpointsEntity;
import com.core.entity.ServiceConfigEntity;
import com.core.entity.ServiceConfigEntity.GingerAppSdkBean;
import com.core.entity.ServiceConfigEntity.GingerDynamicRouteBean;
import com.core.entity.ServiceConfigEntity.GingerSdkBean;
import com.core.entity.StaticGingerEndpointsEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class JsonUtils {
    public static String getSignature(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        String str = "";
        try {
            String str2;
            JSONObject jSONObject4 = new JSONObject();
            ArrayList arrayList = new ArrayList();
            Iterator keys = jSONObject.keys();
            while (keys.hasNext()) {
                String str3 = (String) keys.next();
                jSONObject4.put(str3, jSONObject.optString(str3));
                arrayList.add(str3);
            }
            Iterator keys2 = jSONObject2.keys();
            while (keys2.hasNext()) {
                str2 = (String) keys2.next();
                jSONObject4.put(str2, jSONObject2.optString(str2));
                arrayList.add(str2);
            }
            keys2 = jSONObject3.keys();
            while (keys2.hasNext()) {
                String str4 = (String) keys2.next();
                jSONObject4.put(str4, jSONObject3.optString(str4));
                arrayList.add(str4);
            }
            StringBuilder stringBuilder = new StringBuilder();
            Collections.sort(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                str2 = (String) arrayList.get(i);
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(str2);
                stringBuilder2.append("=");
                stringBuilder2.append(jSONObject4.get(str2).toString());
                stringBuilder2.append("&");
                stringBuilder.append(stringBuilder2.toString());
            }
            str = stringBuilder.toString().substring(0, stringBuilder.toString().length() - 1);
            stringBuilder = new StringBuilder();
            stringBuilder.append("param_ordered_string: ");
            stringBuilder.append(str);
            LocalLog.w(stringBuilder.toString());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return AiUtil.getMd5ByString(str);
    }

    public static ServiceConfigEntity parseServiceConfigJson(String str) {
        ServiceConfigEntity serviceConfigEntity = new ServiceConfigEntity();
        try {
            JSONObject optJSONObject = new UniqueKeyTreeMap(str).optJSONObject("app_config");
            if (optJSONObject != null) {
                JSONObject optJSONObject2 = optJSONObject.optJSONObject("ginger_dynamic_route");
                String str2 = "log_level";
                if (optJSONObject2 != null) {
                    GingerDynamicRouteBean gingerDynamicRouteBean = new GingerDynamicRouteBean();
                    gingerDynamicRouteBean.d(optJSONObject2.optInt(str2));
                    gingerDynamicRouteBean.c(optJSONObject2.optInt("force_renew"));
                    serviceConfigEntity.f(gingerDynamicRouteBean);
                }
                optJSONObject2 = optJSONObject.optJSONObject("ginger_sdk");
                if (optJSONObject2 != null) {
                    GingerSdkBean gingerSdkBean = new GingerSdkBean();
                    gingerSdkBean.c(optJSONObject2.optInt("is_auto_upload_crash_log"));
                    gingerSdkBean.d(optJSONObject2.optInt(str2));
                    serviceConfigEntity.g(gingerSdkBean);
                }
                if (optJSONObject.optJSONObject("ginger_app_sdk") != null) {
                    GingerAppSdkBean gingerAppSdkBean = new GingerAppSdkBean();
                    gingerAppSdkBean.b(optJSONObject2.optInt(str2));
                    serviceConfigEntity.e(gingerAppSdkBean);
                }
                ArrayList basicJson = getBasicJson(optJSONObject.optJSONObject("logger_endpoints"), "https");
                if (!(basicJson == null || basicJson.isEmpty())) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("https://");
                    stringBuilder.append((String) basicJson.get(0));
                    serviceConfigEntity.h(stringBuilder.toString());
                }
            }
            return serviceConfigEntity;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static BasicUrlsEntity parseBasicJson(String str, boolean z) {
        String str2 = "https";
        String str3 = "http";
        String str4 = "wss";
        String str5 = "ws";
        BasicUrlsEntity basicUrlsEntity = new BasicUrlsEntity();
        try {
            JSONObject uniqueKeyTreeMap = new UniqueKeyTreeMap(str);
            JSONObject optJSONObject = uniqueKeyTreeMap.optJSONObject("ginger_endpoints");
            GingerEndpointsEntity gingerEndpointsEntity = new GingerEndpointsEntity();
            gingerEndpointsEntity.d(getBasicJson(optJSONObject, str5));
            gingerEndpointsEntity.e(getBasicJson(optJSONObject, str4));
            gingerEndpointsEntity.b(getBasicJson(optJSONObject, str3));
            gingerEndpointsEntity.c(getBasicJson(optJSONObject, str2));
            basicUrlsEntity.c(gingerEndpointsEntity);
            if (z) {
                optJSONObject = uniqueKeyTreeMap.optJSONObject("static_ginger_endpoints");
                StaticGingerEndpointsEntity staticGingerEndpointsEntity = new StaticGingerEndpointsEntity();
                staticGingerEndpointsEntity.d(getBasicJson(optJSONObject, str5));
                staticGingerEndpointsEntity.e(getBasicJson(optJSONObject, str4));
                staticGingerEndpointsEntity.b(getBasicJson(optJSONObject, str3));
                staticGingerEndpointsEntity.c(getBasicJson(optJSONObject, str2));
                basicUrlsEntity.d(staticGingerEndpointsEntity);
            }
            return basicUrlsEntity;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    private static ArrayList<String> getBasicJson(JSONObject jSONObject, String str) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray(str);
            if (optJSONArray == null) {
                return new ArrayList();
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < optJSONArray.length(); i++) {
                try {
                    arrayList.add(optJSONArray.getString(i));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return new ArrayList();
        }
    }
}