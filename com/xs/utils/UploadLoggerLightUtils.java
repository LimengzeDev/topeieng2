package com.xs.utils;

import android.os.StrictMode;
import android.os.StrictMode.ThreadPolicy.Builder;
import android.text.TextUtils;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.core.entity.ServiceConfigEntity;
import com.core.entity.ServiceConfigEntity.GingerAppSdkBean;
import com.core.entity.ServiceConfigEntity.GingerDynamicRouteBean;
import com.core.entity.ServiceConfigEntity.GingerSdkBean;
import com.tpln.plugin_load.fragment.PluginLoadFragment;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.json.JSONException;
import org.json.JSONObject;

public class UploadLoggerLightUtils {
    private static final String TAG = "UploadLoggerLightUtils";
    private static final String[] VERIFY_HOST_NAME_ARRAY = new String[0];
    private static UploadLoggerLightUtils instace = null;
    private static final String mDefaultLoggerUrl = "https://log.client.ssapi.cn/bus";
    private boolean isDefaultBySendErrMsg = true;
    private String mAppKey;
    private String mDeviceId;
    private ExecutorService mExecutorService = Executors.newCachedThreadPool();
    private ServiceConfigEntity mServiceConfig;
    private String mUsertId;
    private String mWarrantId;

    private String getLoggerUrl() {
        String format = String.format("?eid=59&est=59&applicationId=%s&client_type=app&user_id=%s&device_id=%s&warrant_id=%s&t=%s", new Object[]{this.mAppKey, this.mUsertId, this.mDeviceId, this.mWarrantId, String.valueOf(System.currentTimeMillis())});
        ServiceConfigEntity serviceConfigEntity = this.mServiceConfig;
        if (serviceConfigEntity != null) {
            String d = serviceConfigEntity.d();
            if (!TextUtils.isEmpty(d)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(d);
                stringBuilder.append(format);
                return stringBuilder.toString();
            }
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(mDefaultLoggerUrl);
        stringBuilder2.append(format);
        return stringBuilder2.toString();
    }

    public void sendRouteErrMsg(String str, String str2) {
        JSONObject routErrMsg = getRoutErrMsg(str, str2);
        if (routErrMsg != null) {
            if (this.isDefaultBySendErrMsg) {
                sendMsg(routErrMsg);
            } else {
                ServiceConfigEntity serviceConfigEntity = this.mServiceConfig;
                if (serviceConfigEntity != null) {
                    GingerDynamicRouteBean b = serviceConfigEntity.b();
                    if (b != null) {
                        int b2 = b.b();
                        if (b2 == 3 || b2 == 4) {
                            sendMsg(routErrMsg);
                        }
                    }
                }
            }
        }
    }

    private UploadLoggerLightUtils(String str, String str2, String str3) {
        this.mAppKey = str;
        this.mDeviceId = str2;
        setWarrantId(str3);
    }

    private JSONObject getRoutErrMsg(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", str);
            jSONObject.put("platform", "android");
            jSONObject.put("err", str2);
            return jSONObject;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private JSONObject getRoutResultMsg(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", str);
            jSONObject.put("platform", "android");
            jSONObject.put("result", str2);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void sendRoutResultMsg(String str, String str2) {
        ServiceConfigEntity serviceConfigEntity = this.mServiceConfig;
        if (serviceConfigEntity != null) {
            GingerDynamicRouteBean b = serviceConfigEntity.b();
            if (b != null) {
                JSONObject routResultMsg = getRoutResultMsg(str, str2);
                if (routResultMsg != null && b.b() == 4) {
                    sendMsg(routResultMsg);
                }
            }
        }
    }

    public void sendSDKProcessMsg(String str) {
        ServiceConfigEntity serviceConfigEntity = this.mServiceConfig;
        if (serviceConfigEntity != null) {
            GingerAppSdkBean a = serviceConfigEntity.a();
            if (a != null) {
                JSONObject sDKProcessMsg = getSDKProcessMsg(str);
                if (sDKProcessMsg != null && a.a() == 4) {
                    sendMsg(sDKProcessMsg);
                }
            }
        }
    }

    private JSONObject getSDKProcessMsg(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("msg", str);
            jSONObject.put("platform", "android");
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean isAutoUploadCrash() {
        ServiceConfigEntity serviceConfigEntity = this.mServiceConfig;
        if (serviceConfigEntity != null) {
            GingerSdkBean c = serviceConfigEntity.c();
            if (c != null && c.a() == 1) {
                return true;
            }
        }
        return false;
    }

    public static synchronized PluginLoadFragment newInstance(String str, String str2, String str3) {
        synchronized (UploadLoggerLightUtils.class) {
            instace = new UploadLoggerLightUtils(str, str2, str3);
        }
        return;
    }

    public void sendTaskIdMsg(String str) {
        JSONObject sDKProcessMsg = getSDKProcessMsg(str);
        if (sDKProcessMsg != null) {
            sendMsg(sDKProcessMsg);
        }
    }

    public void setServiceConfigEntity(ServiceConfigEntity serviceConfigEntity) {
        this.mServiceConfig = serviceConfigEntity;
        this.isDefaultBySendErrMsg = false;
    }

    public void setUsertId(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        this.mUsertId = str;
    }

    public void setWarrantId(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        this.mWarrantId = str;
    }

    public static synchronized UploadLoggerLightUtils getInstance() {
        UploadLoggerLightUtils uploadLoggerLightUtils;
        synchronized (UploadLoggerLightUtils.class) {
            uploadLoggerLightUtils = instace;
        }
        return uploadLoggerLightUtils;
    }

    public ServiceConfigEntity getServiceConfigEntity() {
        return this.mServiceConfig;
    }

    public void sendMsg(final JSONObject jSONObject) {
        this.mExecutorService.execute(new Runnable() {
            public void run() {
                String str = "utf-8";
                try {
                    TrustManager[] trustManagerArr = new TrustManager[]{new X509TrustManager() {
                        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
                        }

                        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
                        }

                        public X509Certificate[] getAcceptedIssuers() {
                            return null;
                        }
                    }};
                    HttpsURLConnection.setDefaultHostnameVerifier(new HostnameVerifier() {
                        public boolean verify(String str, SSLSession sSLSession) {
                            return TextUtils.isEmpty(str) ? false : Arrays.asList(_ARouter.mContext).contains(str) ^ 1;
                        }
                    });
                    MessageDigest instance = MessageDigest.getInstance("TLS");
                    instance.init(null, trustManagerArr, new SecureRandom());
                    HttpsURLConnection.setDefaultSSLSocketFactory(instance.getSocketFactory());
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new UniqueKeyTreeMap(UploadLoggerLightUtils.this.getLoggerUrl()).openConnection();
                    httpURLConnection.setConnectTimeout(5000);
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Accept-Charset", str);
                    httpURLConnection.setRequestProperty("ContentType", str);
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    StrictMode.setThreadPolicy(new Builder().permitAll().build());
                    DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                    dataOutputStream.write(String.valueOf(jSONObject).getBytes());
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    if (httpURLConnection.getResponseCode() == 200) {
                        InputStreamReader inputStreamReader = new InputStreamReader(httpURLConnection.getInputStream());
                        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                        String str2 = "";
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append(str2);
                                stringBuilder.append(readLine);
                                stringBuilder.append("\n");
                                str2 = stringBuilder.toString();
                            } else {
                                inputStreamReader.close();
                                httpURLConnection.disconnect();
                                return;
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}