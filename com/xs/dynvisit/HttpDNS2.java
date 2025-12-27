package com.xs.dynvisit;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.core.HttpDnsListener;
import com.core.ResponseCallback;
import com.core.entity.BasicUrlsEntity;
import com.core.entity.GingerEndpointsEntity;
import com.core.entity.ServiceConfigEntity;
import com.core.entity.ServiceConfigEntity.GingerDynamicRouteBean;
import com.core.entity.StaticGingerEndpointsEntity;
import com.qihoo360.loader2.PluginManager;
import com.qihoo360.replugin.utils.basic.SimpleArrayMap;
import com.tpln.plugin_load.fragment.PluginLoadFragment.Companion;
import com.xs.utils.IpUtils;
import com.xs.utils.JsonUtils;
import com.xs.utils.LocalLog;
import com.xs.utils.UploadLoggerLightUtils;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.json.JSONArray;

/*  JADX ERROR: NullPointerException in pass: ReSugarCode
    java.lang.NullPointerException: Attempt to invoke interface method 'java.util.Iterator java.util.List.iterator()' on a null object reference
    	at jadx.core.dex.visitors.ReSugarCode.initClsEnumMap(Unknown Source:22)
    	at jadx.core.dex.visitors.ReSugarCode.visit(Unknown Source:0)
    	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:0)
    	at jadx.core.ProcessClass.process(Unknown Source:54)
    	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
    	at jadx.core.ProcessClass.process(Unknown Source:68)
    	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
    	at jadx.api.JavaClass.decompile(Unknown Source:19)
    */
/*  JADX ERROR: NullPointerException in pass: ExtractFieldInit
    java.lang.NullPointerException: Attempt to invoke interface method 'java.util.Iterator java.util.List.iterator()' on a null object reference
    	at jadx.core.dex.visitors.ExtractFieldInit.checkStaticFieldsInit(Unknown Source:27)
    	at jadx.core.dex.visitors.ExtractFieldInit.visit(Unknown Source:22)
    	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:0)
    	at jadx.core.ProcessClass.process(Unknown Source:54)
    	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
    	at jadx.core.ProcessClass.process(Unknown Source:68)
    	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
    	at jadx.api.JavaClass.decompile(Unknown Source:19)
    */
public class HttpDNS2 {
    public static final String[] CONTROL_NATIVE_URLS_DEBUG = null;
    public static final String[] CONTROL_NATIVE_URLS_RELEASE = null;
    private static final long COUNT_DOWN_TIME = 10000;
    private static final boolean IS_DEBUG = false;
    public static final String[] NATIVE_URLS_DEBUG = null;
    private static final String[] NATIVE_URLS_RELEASE = null;
    private static final String[] SERVER_IP = null;
    private static final String SPLIT = "_SSound_";
    private static final String TAG = "HttpDns2";
    private static final String[] VERIFY_HOST_NAME_ARRAY = null;
    private AtomicBoolean isReturnIp;
    private String mAccountId;
    private String mAppKey;
    private Context mContext;
    private int mCurrentDomainNameIndex;
    private int mCurrentIpIndex;
    private String mDeviceId;
    private String[] mDomainNameArr;
    private ExecutorService mExecutorService;
    private HttpDnsListener mHttpDnsListener;
    private boolean mIsControlDevice;
    private boolean mIsHttpsDNSRequest;
    private String mWarrantId;
    private ArrayList<String> mWssList;
    private String userId;

    private void getNewUrls(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("getNewUrls: ");
        stringBuilder.append(str);
        LocalLog.w(TAG, stringBuilder.toString());
        if (TextUtils.isEmpty(str)) {
            pollingDomainNameUrl();
        } else {
            BasicUrlsEntity parseBasicJson = JsonUtils.parseBasicJson(str, this.mIsControlDevice);
            ServiceConfigEntity parseServiceConfigJson = JsonUtils.parseServiceConfigJson(str);
            UploadLoggerLightUtils instance = UploadLoggerLightUtils.getInstance();
            if (instance != null) {
                instance.setServiceConfigEntity(parseServiceConfigJson);
            }
            if (parseBasicJson == null) {
                pollingDomainNameUrl();
                return;
            }
            SimpleArrayMap a;
            if (this.mIsControlDevice) {
                StaticGingerEndpointsEntity b = parseBasicJson.b();
                if (b == null) {
                    httpDNSDataFail();
                    return;
                }
                a = b.a();
            } else {
                GingerEndpointsEntity a2 = parseBasicJson.a();
                if (a2 == null) {
                    pollingDomainNameUrl();
                    return;
                }
                a = a2.a();
            }
            if (a != null) {
                if (!a.isEmpty()) {
                    this.mCurrentIpIndex = 0;
                    this.mWssList = a;
                    updateWssUrl();
                }
            }
            pollingDomainNameUrl();
        }
    }

    private void updateWssUrl() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("mCurrentIpIndex: ");
        stringBuilder.append(this.mCurrentIpIndex);
        stringBuilder.append("  mWssList size: ");
        stringBuilder.append(this.mWssList.size());
        String stringBuilder2 = stringBuilder.toString();
        String str = TAG;
        LocalLog.w(str, stringBuilder2);
        ArrayList arrayList = this.mWssList;
        if (arrayList == null || arrayList.isEmpty()) {
            PluginManager.b(this.mContext).a();
            pollingDomainNameUrl();
        } else if (this.mCurrentIpIndex >= this.mWssList.size()) {
            this.mCurrentIpIndex = 0;
            pollingDomainNameUrl();
        } else {
            stringBuilder2 = (String) this.mWssList.get(this.mCurrentIpIndex);
            if (IpUtils.isIp(stringBuilder2)) {
                LocalLog.d(str, "is ip yes");
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(stringBuilder2);
                ipHealthyCheck(0, jSONArray, "api.cloud.ssapi.cn");
            } else {
                LocalLog.d(str, "is ip no");
                httpDnsReqeust(0, stringBuilder2);
            }
            this.mCurrentIpIndex++;
        }
    }

    public HttpDNS2(Context context, String str, String str2, String str3, String str4, String str5, boolean z, boolean z2) {
        this.isReturnIp = new AtomicBoolean(false);
        this.mWssList = new ArrayList();
        this.mExecutorService = Executors.newFixedThreadPool(2);
        this.mContext = context;
        this.mAppKey = str;
        this.mAccountId = str3;
        this.mDeviceId = str4;
        this.mWarrantId = str5;
        this.mIsControlDevice = z;
        this.mIsHttpsDNSRequest = z2;
        this.mDomainNameArr = z ? CONTROL_NATIVE_URLS_RELEASE : NATIVE_URLS_RELEASE;
        this.mCurrentDomainNameIndex = 0;
        this.mCurrentIpIndex = 0;
        Companion.newInstance(str, str4, str5);
    }

    public void getCurrentUsableIp() {
        startTimer();
        if (isHaveUsableIp()) {
            String[] split = PluginManager.b(this.mContext).d().split(SPLIT);
            if (split.length >= 2) {
                String str = split[0];
                String str2 = split[1];
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("domainName: ");
                stringBuilder.append(str);
                stringBuilder.append("   ip: ");
                stringBuilder.append(str2);
                LocalLog.w(TAG, stringBuilder.toString());
                recursionGetEvaluatingUrlsByIp(str2, str);
                return;
            }
            pollingDomainNameUrl();
            PluginManager.b(this.mContext).a();
            return;
        }
        pollingDomainNameUrl();
    }

    private void basicReqeust(String str, String str2, ResponseCallback responseCallback) {
        if (TextUtils.isEmpty(str2)) {
            httpDNSDataFail();
        }
        if (str2.contains("https")) {
            httpsReqeust(str, str2, responseCallback);
        } else if (str2.contains("http")) {
            httpReqeust(str2, responseCallback);
        } else {
            httpDNSDataFail();
        }
    }

    private void pollingDomainNameUrl() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("mCurrentDomainNameIndex: ");
        stringBuilder.append(this.mCurrentDomainNameIndex);
        stringBuilder.append("  mDomainNameArr size: ");
        stringBuilder.append(this.mDomainNameArr.length);
        LocalLog.w(TAG, stringBuilder.toString());
        if (this.mCurrentDomainNameIndex >= this.mDomainNameArr.length) {
            this.mCurrentDomainNameIndex = 0;
            httpDNSDataFail();
            return;
        }
        getNewEvaluatingUrls();
        this.mCurrentDomainNameIndex++;
    }

    private void httpDNSDataFail() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("httpDNSDataFail,  isReturnIp: ");
        stringBuilder.append(this.isReturnIp.get());
        LocalLog.w(TAG, stringBuilder.toString());
        if (!this.isReturnIp.compareAndSet(true, false)) {
            this.isReturnIp.set(true);
            HttpDnsListener httpDnsListener = this.mHttpDnsListener;
            if (httpDnsListener != null) {
                httpDnsListener.httpDNSDataFail();
            }
        }
    }

    private void ipHealthyCheck(int i, JSONArray jSONArray, String str) {
        final int[] iArr = new int[1];
        iArr[0] = i;
        if (iArr[0] >= jSONArray.length()) {
            updateWssUrl();
            return;
        }
        final String optString = jSONArray.optString(iArr[0]);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("https://");
        stringBuilder.append(optString);
        stringBuilder.append("/healthy_check");
        final String str2 = str;
        final JSONArray jSONArray2 = jSONArray;
        basicReqeust(str, stringBuilder.toString(), new ResponseCallback() {
            public void responseSuccess(String str) {
                String str2 = HttpDNS2.TAG;
                LocalLog.w(str2, "OkReqeust responseSuccess");
                if (!"OK".equals(str) || TextUtils.isEmpty(optString)) {
                    responseFail();
                    return;
                }
                StringBuilder stringBuilder;
                if (!HttpDNS2.this.isHaveUsableIp()) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str2);
                    stringBuilder.append(HttpDNS2.SPLIT);
                    stringBuilder.append(optString);
                    PluginManager.b(HttpDNS2.this.mContext).f(stringBuilder.toString());
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("ipHealthyCheck  isReturnIp: ");
                stringBuilder.append(HttpDNS2.this.isReturnIp.get());
                LocalLog.w(str2, stringBuilder.toString());
                if (!HttpDNS2.this.isReturnIp.compareAndSet(true, false)) {
                    HttpDNS2.this.isReturnIp.set(true);
                    if (HttpDNS2.this.mHttpDnsListener != null) {
                        HttpDNS2.this.mHttpDnsListener.httpDNSDataSuccess(optString);
                    }
                }
            }

            public void responseFail() {
                LocalLog.w(HttpDNS2.TAG, "OkReqeust responseFail");
                int[] iArr = iArr;
                iArr[0] = iArr[0] + 1;
                HttpDNS2.this.ipHealthyCheck(iArr[0], jSONArray2, str2);
            }
        });
    }

    private void recursionGetEvaluatingUrls(final ResponseCallback responseCallback) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("mCurrentDomainNameIndex: ");
        stringBuilder.append(this.mCurrentDomainNameIndex);
        stringBuilder.append(" urls: ");
        stringBuilder.append(Arrays.toString(this.mDomainNameArr));
        Log.w(TAG, stringBuilder.toString());
        try {
            stringBuilder = new StringBuilder();
            stringBuilder.append("https://");
            stringBuilder.append(this.mDomainNameArr[this.mCurrentDomainNameIndex]);
            stringBuilder.append("/entry_param_config?application_id=");
            stringBuilder.append(this.mAppKey);
            stringBuilder.append("&client_type=app");
            stringBuilder.append(this.mIsControlDevice ? "&init_servers=static" : "");
            stringBuilder.append("&device_id");
            stringBuilder.append(this.mDeviceId);
            stringBuilder.append("&warrant_id=");
            stringBuilder.append(this.mWarrantId);
            stringBuilder.append("&userid=");
            stringBuilder.append(this.userId);
            basicReqeust(null, stringBuilder.toString(), new ResponseCallback() {
                public void responseSuccess(String str) {
                    ResponseCallback responseCallback = responseCallback;
                    if (responseCallback != null) {
                        responseCallback.responseSuccess(str);
                    }
                }

                public void responseFail() {
                    HttpDNS2.this.pollingDomainNameUrl();
                }
            });
        } catch (Exception unused) {
            pollingDomainNameUrl();
        }
    }

    private void httpDnsReqeust(int i, final String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("httpDnsReqeust originalUrl: ");
        stringBuilder.append(str);
        LocalLog.d(TAG, stringBuilder.toString());
        final int[] iArr = new int[1];
        iArr[0] = i;
        if (iArr[0] >= SERVER_IP.length) {
            httpDNSDataFail();
        } else {
            this.mExecutorService.execute(new Runnable() {
                public void run() {
                    String str = "parse ip failed";
                    String str2 = HttpDNS2.TAG;
                    int[] iArr;
                    try {
                        String str3 = HttpDNS2.SERVER_IP[iArr[0]];
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("ali server ip: ");
                        stringBuilder.append(str3);
                        LocalLog.w(str2, stringBuilder.toString());
                        String str4 = "/d?host=";
                        String str5 = "/";
                        if (HttpDNS2.this.mIsHttpsDNSRequest) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("https://");
                            stringBuilder.append(str3);
                            stringBuilder.append(str5);
                            stringBuilder.append(HttpDNS2.this.mAccountId);
                            stringBuilder.append(str4);
                            stringBuilder.append(str);
                            str3 = stringBuilder.toString();
                        } else {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("http://");
                            stringBuilder.append(str3);
                            stringBuilder.append(str5);
                            stringBuilder.append(HttpDNS2.this.mAccountId);
                            stringBuilder.append(str4);
                            stringBuilder.append(str);
                            str3 = stringBuilder.toString();
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("resolveUrl: ");
                        stringBuilder.append(str3);
                        LocalLog.d(str2, stringBuilder.toString());
                        HttpURLConnection httpURLConnection = (HttpURLConnection) new UniqueKeyTreeMap(str3).openConnection();
                        httpURLConnection.setConnectTimeout(1000);
                        httpURLConnection.setReadTimeout(1000);
                        if (httpURLConnection.getResponseCode() != 200) {
                            iArr = iArr;
                            iArr[0] = iArr[0] + 1;
                            HttpDNS2.this.httpDnsReqeust(iArr[0], str);
                            LocalLog.w(str2, str);
                            return;
                        }
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), "UTF-8"));
                        StringBuilder stringBuilder2 = new StringBuilder();
                        while (true) {
                            str4 = bufferedReader.readLine();
                            if (str4 == null) {
                                break;
                            }
                            stringBuilder2.append(str4);
                        }
                        JSONArray jSONArray = new UniqueKeyTreeMap(stringBuilder2.toString()).getJSONArray("ips");
                        if (jSONArray != null) {
                            if (jSONArray.length() != 0) {
                                stringBuilder = new StringBuilder();
                                stringBuilder.append("httpDns ip: ");
                                stringBuilder.append(jSONArray.toString());
                                LocalLog.d(str2, stringBuilder.toString());
                                HttpDNS2.this.ipHealthyCheck(0, jSONArray, str);
                                return;
                            }
                        }
                        LocalLog.e(str2, "ips.length() is 0...");
                        HttpDNS2.this.updateWssUrl();
                    } catch (Exception e) {
                        e.printStackTrace();
                        iArr = iArr;
                        iArr[0] = iArr[0] + 1;
                        HttpDNS2.this.httpDnsReqeust(iArr[0], str);
                        LocalLog.e(str2, str);
                    }
                }
            });
        }
    }

    private void recursionGetEvaluatingUrlsByIp(final String str, final String str2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("https://");
        stringBuilder.append(str);
        stringBuilder.append("/entry_param_config?application_id=");
        stringBuilder.append(this.mAppKey);
        stringBuilder.append("&client_type=app");
        stringBuilder.append(this.mIsControlDevice ? "&init_servers=static" : "");
        stringBuilder.append("&device_id=");
        stringBuilder.append(this.mDeviceId);
        stringBuilder.append("&warrant_id=");
        stringBuilder.append(this.mWarrantId);
        stringBuilder.append("&userid=");
        stringBuilder.append(this.userId);
        String stringBuilder2 = stringBuilder.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("recursionGetEvaluatingUrlsByIp，currentNativeUrl：");
        stringBuilder3.append(stringBuilder2);
        LocalLog.d(TAG, stringBuilder3.toString());
        basicReqeust(null, stringBuilder2, new ResponseCallback() {
            public void responseSuccess(String str) {
                if (TextUtils.isEmpty(str)) {
                    HttpDNS2.this.pollingDomainNameUrl();
                    PluginManager.b(HttpDNS2.this.mContext).a();
                } else {
                    ServiceConfigEntity parseServiceConfigJson = JsonUtils.parseServiceConfigJson(str);
                    UploadLoggerLightUtils instance = UploadLoggerLightUtils.getInstance();
                    if (instance != null) {
                        instance.setServiceConfigEntity(parseServiceConfigJson);
                    }
                    if (parseServiceConfigJson == null) {
                        HttpDNS2.this.checkIpByLocalInfo(str, str2);
                        return;
                    }
                    GingerDynamicRouteBean b = parseServiceConfigJson.b();
                    if (b == null) {
                        HttpDNS2.this.checkIpByLocalInfo(str, str2);
                    } else if (b.a() != 1) {
                        HttpDNS2.this.checkIpByLocalInfo(str, str2);
                    } else {
                        HttpDNS2.this.pollingDomainNameUrl();
                        PluginManager.b(HttpDNS2.this.mContext).a();
                    }
                }
            }

            public void responseFail() {
                HttpDNS2.this.pollingDomainNameUrl();
                PluginManager.b(HttpDNS2.this.mContext).a();
            }
        });
    }

    private void checkIpByLocalInfo(String str, String str2) {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(str);
        ipHealthyCheck(0, jSONArray, str2);
    }

    public void updateWssUrlWithTimer() {
        LocalLog.w(TAG, "updateWssUrlWithTimer");
        startTimer();
        updateWssUrl();
    }

    private boolean isHaveUsableIp() {
        int isEmpty = TextUtils.isEmpty(PluginManager.b(this.mContext).d()) ^ 1;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("isHaveUsefulIp: ");
        stringBuilder.append(isEmpty);
        LocalLog.w(TAG, stringBuilder.toString());
        return isEmpty;
    }

    private void getNewEvaluatingUrls() {
        recursionGetEvaluatingUrls(new ResponseCallback() {
            public void responseFail() {
                HttpDNS2.this.getNewUrls("");
            }

            public void responseSuccess(String str) {
                HttpDNS2.this.getNewUrls(str);
            }
        });
    }

    private void httpReqeust(final String str, final ResponseCallback responseCallback) {
        this.mExecutorService.execute(new Runnable() {
            public void run() {
                String str = HttpDNS2.TAG;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new UniqueKeyTreeMap(str).openConnection();
                    httpURLConnection.setConnectTimeout(1000);
                    httpURLConnection.setReadTimeout(1000);
                    DataInputStream dataInputStream = new DataInputStream(httpURLConnection.getInputStream());
                    byte[] bArr = new byte[4096];
                    StringBuilder stringBuilder = new StringBuilder();
                    while (true) {
                        int read = dataInputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        stringBuilder.append(new String(bArr, 0, read));
                    }
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Response: ");
                    stringBuilder2.append(stringBuilder.toString());
                    LocalLog.w(str, stringBuilder2.toString());
                    ResponseCallback responseCallback = responseCallback;
                    if (responseCallback != null) {
                        responseCallback.responseSuccess(stringBuilder.toString());
                    }
                } catch (Throwable th) {
                    Log.w(str, "normal request failed.", th);
                    ResponseCallback responseCallback2 = responseCallback;
                    if (responseCallback2 != null) {
                        responseCallback2.responseFail();
                    }
                }
            }
        });
    }

    private void httpsReqeust(final String str, final String str2, final ResponseCallback responseCallback) {
        this.mExecutorService.execute(new Runnable() {
            public void run() {
                String str = HttpDNS2.TAG;
                try {
                    TrustManager[] trustManagerArr = new TrustManager[1];
                    trustManagerArr[0] = new X509TrustManager() {
                        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
                        }

                        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
                        }

                        public X509Certificate[] getAcceptedIssuers() {
                            return null;
                        }
                    };
                    HttpsURLConnection.setDefaultHostnameVerifier(/* anonymous class already generated */);
                    MessageDigest instance = MessageDigest.getInstance("TLS");
                    instance.init(null, trustManagerArr, new SecureRandom());
                    HttpsURLConnection.setDefaultSSLSocketFactory(instance.getSocketFactory());
                    HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new UniqueKeyTreeMap(str2).openConnection();
                    httpsURLConnection.setConnectTimeout(1000);
                    httpsURLConnection.setReadTimeout(1000);
                    if (!TextUtils.isEmpty(str)) {
                        httpsURLConnection.setRequestProperty("Host", str);
                    }
                    httpsURLConnection.disconnect();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("originalUrl: ");
                    stringBuilder.append(str2);
                    LocalLog.w(str, stringBuilder.toString());
                    DataInputStream dataInputStream = new DataInputStream(httpsURLConnection.getInputStream());
                    byte[] bArr = new byte[4096];
                    StringBuilder stringBuilder2 = new StringBuilder();
                    while (true) {
                        int read = dataInputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        stringBuilder2.append(new String(bArr, 0, read));
                    }
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("Response: ");
                    stringBuilder3.append(stringBuilder2.toString());
                    LocalLog.w(str, stringBuilder3.toString());
                    ResponseCallback responseCallback = responseCallback;
                    if (responseCallback != null) {
                        responseCallback.responseSuccess(stringBuilder2.toString());
                    }
                    UploadLoggerLightUtils instance2 = UploadLoggerLightUtils.getInstance();
                    if (instance2 != null) {
                        instance2.sendRoutResultMsg(str2, stringBuilder2.toString());
                    }
                } catch (Throwable th) {
                    Log.w(str, "normal request failed.", th);
                    ResponseCallback responseCallback2 = responseCallback;
                    if (responseCallback2 != null) {
                        responseCallback2.responseFail();
                    }
                    UploadLoggerLightUtils instance3 = UploadLoggerLightUtils.getInstance();
                    if (instance3 != null) {
                        instance3.sendRouteErrMsg(str2, th.getLocalizedMessage());
                    }
                }
            }
        });
    }

    private void startTimer() {
        this.mExecutorService.execute(/* anonymous class already generated */);
    }

    public void setHttpDnsListener(HttpDnsListener httpDnsListener) {
        this.mHttpDnsListener = httpDnsListener;
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: android.s.ￛﾦￛﾢￛﾨￛﾠ cannot be cast to android.s.im in method: com.xs.dynvisit.HttpDNS2.<clinit>():void, dex: 
        	at jadx.core.dex.nodes.MethodNode.load(Unknown Source:89)
        	at jadx.core.dex.nodes.ClassNode.load(Unknown Source:45)
        	at jadx.core.ProcessClass.process(Unknown Source:24)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        Caused by: java.lang.ClassCastException: android.s.ￛﾦￛﾢￛﾨￛﾠ cannot be cast to android.s.im
        	at jadx.core.dex.instructions.InsnDecoder.filledNewArray(Unknown Source:1)
        	at jadx.core.dex.instructions.InsnDecoder.decode(Unknown Source:1108)
        	at jadx.core.dex.instructions.InsnDecoder.process(Unknown Source:19)
        	at jadx.core.dex.nodes.MethodNode.load(Unknown Source:36)
        	... 6 more
        */
    static {
        /*
        // Can't load method instructions: Load method exception: android.s.ۦۢۨ۠ cannot be cast to android.s.im in method: com.xs.dynvisit.HttpDNS2.<clinit>():void, dex: 
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xs.dynvisit.HttpDNS2.<clinit>():void");
    }
}