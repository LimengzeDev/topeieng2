package com.xs;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.alibaba.android.arouter.utils.Consts;
import com.constraint.AudioTypeEnum;
import com.constraint.AudioTypeForEvaEnum;
import com.constraint.CoreProvideTypeEnum;
import com.constraint.ErrorCode;
import com.constraint.OffLineSourceEnum;
import com.constraint.QuestionTypeEnum;
import com.constraint.ResultBody;
import com.core.HttpDnsListener;
import com.core.entity.ServiceConfigEntity;
import com.core.entity.ServiceConfigEntity.GingerSdkBean;
import com.qihoo360.loader2.PluginManager;
import com.tt.SSound;
import com.tt.SSound.ssound_callback;
import com.xs.ZipMD5Manager.DecErrorCallback;
import com.xs.ZipMD5Manager.OnUnzipError;
import com.xs.dynvisit.HttpDNS2;
import com.xs.impl.AudioCreateCallback;
import com.xs.impl.AudioErrorCallback;
import com.xs.impl.EvalReturnRequestIdCallback;
import com.xs.impl.EvalReturnTokenIdCallback;
import com.xs.impl.OnCompressAudioStreamCallback;
import com.xs.impl.OnRealTimeResultListener;
import com.xs.impl.ResultListener;
import com.xs.impl.SEIpCallback;
import com.xs.impl.UploadLogListener;
import com.xs.impl.WarrantIdNeedUpdateCallback;
import com.xs.record.StreamAudioPlayer;
import com.xs.record.StreamAudioPlayer.AudioPlayCompeletedCallback;
import com.xs.record.XSAudioRecorder;
import com.xs.record.XSAudioRecorder.OnAudioDataCallback;
import com.xs.res.NativeResource;
import com.xs.utils.AiUtil;
import com.xs.utils.AuthorityUtils;
import com.xs.utils.LocalLog;
import com.xs.utils.LogUtil;
import com.xs.utils.MD5Utils;
import com.xs.utils.MuteUtils;
import com.xs.utils.NetWorkUtil;
import com.xs.utils.UploadLogUtil;
import com.xs.utils.UploadLoggerLightUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class BaseSingEngine implements HttpDnsListener {
    protected static final String TAG = "BaseSingEngine";
    private final String VERSIONNAME = "2.2.1";
    protected String authenServer;
    protected int enableAsync;
    protected int enableContonative;
    protected int enableRetry;
    protected boolean isHttpsDNSRequest = false;
    protected String mAppKey;
    protected AudioCreateCallback mAudioCreate;
    protected AudioErrorCallback mAudioErrorCallback;
    protected String mAudioPath;
    protected int mAudioSource;
    protected AudioTypeEnum mAudioType;
    protected AudioTypeForEvaEnum mAudioTypeForEva;
    protected long mAuthTimeOutTime;
    protected long mAuthTimeout;
    protected long mAuthTipTime;
    protected String mAvdLocalPath;
    protected long mBackVadTime;
    protected int mChannel;
    protected String mCompress;
    protected Context mContext;
    protected final String mControlServerAPI;
    protected final String mControlTestServerAPI;
    protected CoreProvideTypeEnum mCoreProvideTypeEnum;
    protected long mDefaultConnectTimeout;
    protected long mDefaultServerTimeout;
    protected long mEngineState;
    protected EvalReturnRequestIdCallback mEvalReturnRequestId;
    protected EvalReturnTokenIdCallback mEvalReturnTokenId;
    protected boolean mEvalStability;
    protected ExecutorService mExecutorService;
    protected long mFrontVadTime;
    protected HttpDNS2 mHttpDNS;
    protected boolean mINeedStopEngine;
    protected boolean mIsControlDevice;
    protected boolean mIsEnableWS;
    protected boolean mIsEngineInitSuccess;
    protected boolean mIsInitEngineByNetError;
    protected volatile boolean mIsRecording;
    protected boolean mIsUseNewEngine;
    protected String mLastRecordPath;
    protected long mLocalEvalBlankSleepTime;
    protected String mLocalResourcePath;
    protected long mLogEnable;
    protected long mLogLevel;
    protected boolean mNeedCheckResource;
    protected JSONObject mNewCfg;
    protected OffLineSourceEnum mOffLineEnum;
    protected long mRecordInterval;
    protected ResultListener mResultListener;
    protected String mResultTag;
    protected SEIpCallback mSEIpCallback;
    protected int mSampleBytes;
    protected long mSampleRate;
    protected int mSaveAudio;
    protected String mServerAPI;
    protected JSONObject mStartCfg;
    protected long mStartRecordTimeStamp;
    protected long mStopRecordTimeStamp;
    protected StreamAudioPlayer mStreamAudioPlayer;
    protected String mTestServerAPI;
    protected boolean mUseVad;
    private String mUserId;
    protected String mUserNativeUnZipPath;
    protected String mUserNativeZipPath;
    protected int mVadEnable;
    protected int mVolume;
    protected String mWarrantId;
    protected WarrantIdNeedUpdateCallback mWarrantIdNeedUpdateCallback;
    protected ZipMD5Manager mZipMD5Manager;
    protected String mZipResourceName;
    protected OnCompressAudioStreamCallback onCompressAudioStreamCallback;

    /* renamed from: com.xs.BaseSingEngine$10 */
    static /* synthetic */ class AnonymousClass10 {
        static final /* synthetic */ int[] $SwitchMap$com$constraint$AudioTypeEnum;
        static final /* synthetic */ int[] $SwitchMap$com$constraint$OffLineSourceEnum;

        /*  JADX ERROR: NullPointerException in pass: BlockSplitter
            java.lang.NullPointerException: Attempt to invoke virtual method 'boolean jadx.core.dex.attributes.AttrNode.contains(jadx.core.dex.attributes.AType)' on a null object reference
            	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.connectExceptionHandlers(Unknown Source:64)
            	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.setupConnections(Unknown Source:58)
            	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.splitBasicBlocks(Unknown Source:22)
            	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.visit(Unknown Source:13)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:51)
            	at jadx.core.ProcessClass.process(Unknown Source:54)
            	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
            	at jadx.core.ProcessClass.process(Unknown Source:68)
            	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
            	at jadx.api.JavaClass.decompile(Unknown Source:19)
            */
        static {
            /*
            r0 = com.constraint.AudioTypeEnum.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$constraint$AudioTypeEnum = r0;
            r1 = 1;
            r2 = com.constraint.AudioTypeEnum.PCM;	 Catch:{ NoSuchFieldError -> 0x0012 }
            r2 = r2.ordinal();	 Catch:{ NoSuchFieldError -> 0x0012 }
            r0[r2] = r1;	 Catch:{ NoSuchFieldError -> 0x0012 }
            r0 = 2;
            r2 = $SwitchMap$com$constraint$AudioTypeEnum;	 Catch:{ NoSuchFieldError -> 0x001d }
            r3 = com.constraint.AudioTypeEnum.WAV;	 Catch:{ NoSuchFieldError -> 0x001d }
            r3 = r3.ordinal();	 Catch:{ NoSuchFieldError -> 0x001d }
            r2[r3] = r0;	 Catch:{ NoSuchFieldError -> 0x001d }
            r2 = 3;
            r3 = $SwitchMap$com$constraint$AudioTypeEnum;	 Catch:{ NoSuchFieldError -> 0x0028 }
            r4 = com.constraint.AudioTypeEnum.MP3;	 Catch:{ NoSuchFieldError -> 0x0028 }
            r4 = r4.ordinal();	 Catch:{ NoSuchFieldError -> 0x0028 }
            r3[r4] = r2;	 Catch:{ NoSuchFieldError -> 0x0028 }
            r3 = com.constraint.OffLineSourceEnum.values();
            r3 = r3.length;
            r3 = new int[r3];
            $SwitchMap$com$constraint$OffLineSourceEnum = r3;
            r4 = com.constraint.OffLineSourceEnum.SOURCE_BOTN;	 Catch:{ NoSuchFieldError -> 0x0039 }
            r4 = r4.ordinal();	 Catch:{ NoSuchFieldError -> 0x0039 }
            r3[r4] = r1;	 Catch:{ NoSuchFieldError -> 0x0039 }
        L_0x0039:
            r1 = $SwitchMap$com$constraint$OffLineSourceEnum;	 Catch:{ NoSuchFieldError -> 0x0043 }
            r3 = com.constraint.OffLineSourceEnum.SOURCE_CH;	 Catch:{ NoSuchFieldError -> 0x0043 }
            r3 = r3.ordinal();	 Catch:{ NoSuchFieldError -> 0x0043 }
            r1[r3] = r0;	 Catch:{ NoSuchFieldError -> 0x0043 }
        L_0x0043:
            r0 = $SwitchMap$com$constraint$OffLineSourceEnum;	 Catch:{ NoSuchFieldError -> 0x004d }
            r1 = com.constraint.OffLineSourceEnum.SOURCE_EN;	 Catch:{ NoSuchFieldError -> 0x004d }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x004d }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x004d }
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xs.BaseSingEngine.10.<clinit>():void");
        }
    }

    protected BaseSingEngine(Context context) {
        StringBuilder stringBuilder = new StringBuilder();
        String str = "wss://";
        stringBuilder.append(str);
        stringBuilder.append(HttpDNS2.CONTROL_NATIVE_URLS_DEBUG[0]);
        this.mControlTestServerAPI = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(HttpDNS2.CONTROL_NATIVE_URLS_RELEASE[0]);
        this.mControlServerAPI = stringBuilder.toString();
        this.mIsUseNewEngine = false;
        this.mLocalResourcePath = null;
        this.mAvdLocalPath = null;
        this.mEngineState = 0;
        this.mStreamAudioPlayer = null;
        this.mIsEngineInitSuccess = false;
        this.mAuthTipTime = 900;
        this.mAuthTimeOutTime = 10;
        this.mIsRecording = false;
        this.mINeedStopEngine = false;
        this.mCoreProvideTypeEnum = CoreProvideTypeEnum.CLOUD;
        this.mOffLineEnum = OffLineSourceEnum.SOURCE_EN;
        this.mUserNativeUnZipPath = null;
        this.mUserNativeZipPath = null;
        this.mSampleRate = 16000;
        this.mSampleBytes = 2;
        this.mChannel = 1;
        this.mSaveAudio = 0;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str);
        String[] strArr = HttpDNS2.NATIVE_URLS_DEBUG;
        stringBuilder2.append(strArr[0]);
        this.mServerAPI = stringBuilder2.toString();
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str);
        stringBuilder2.append(strArr[6]);
        this.mTestServerAPI = stringBuilder2.toString();
        this.mVolume = 1;
        this.mDefaultServerTimeout = 60;
        this.mDefaultConnectTimeout = 20;
        this.enableAsync = 0;
        this.enableContonative = 0;
        this.mIsEnableWS = false;
        this.mLogEnable = 1;
        this.mLogLevel = 3;
        this.mVadEnable = 1;
        this.mUseVad = false;
        this.mEvalStability = false;
        this.mIsInitEngineByNetError = true;
        this.mIsControlDevice = false;
        this.enableRetry = 1;
        this.mFrontVadTime = 2000;
        this.mBackVadTime = 2000;
        this.mAudioType = AudioTypeEnum.WAV;
        this.mAudioTypeForEva = AudioTypeForEvaEnum.WAV;
        this.mLocalEvalBlankSleepTime = 10;
        this.mRecordInterval = 60;
        this.mAudioSource = 1;
        this.mNeedCheckResource = false;
        this.mNewCfg = null;
        this.mStartCfg = null;
        LocalLog.w(TAG, "BaseSingEngine Structure");
        this.mContext = context.getApplicationContext();
        initLocalLog(context);
        setWavPath(getWavDefaultPath(context));
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(AiUtil.getFilesDir(context.getApplicationContext()).getPath());
        stringBuilder3.append("/crash.txt");
        AiUtil.createFile(stringBuilder3.toString());
        ZipMD5Manager zipMD5Manager = new ZipMD5Manager(this.mContext);
        this.mZipMD5Manager = zipMD5Manager;
        zipMD5Manager.setOnUzipErrorListener(new OnUnzipError() {
            public void unZipError() {
                BaseSingEngine.this.buildEndResult(70013, "space is not enough");
            }
        });
        this.mExecutorService = Executors.newSingleThreadExecutor();
    }

    private void playR(byte[] bArr, int i) {
        LocalLog.w(TAG, "playR");
        String str = this.mResultTag;
        if (str == null || !str.equals(CoreProvideTypeEnum.CLOUD.getValue())) {
            ssoundFeed(bArr, i);
            return;
        }
        str = this.mStartCfg.optJSONObject("request").optString("coreType");
        long currentTimeMillis = System.currentTimeMillis();
        this.mStopRecordTimeStamp = currentTimeMillis;
        currentTimeMillis -= this.mStartRecordTimeStamp;
        if (str != null && str.equals(QuestionTypeEnum.EN_WORD_SCORE.getValue())) {
            ssoundFeed(bArr, i);
            if (currentTimeMillis >= 18000) {
                log("record timeout : en word");
                notifyRecordLengthOut();
            }
        } else if (str != null && str.equals(QuestionTypeEnum.EN_SENT_SCORE.getValue())) {
            ssoundFeed(bArr, i);
            if (currentTimeMillis >= 38000) {
                log("record timeout : en sent");
                notifyRecordLengthOut();
            }
        } else if (str != null && str.equals(QuestionTypeEnum.EN_PRED_SCORE.getValue())) {
            ssoundFeed(bArr, i);
            if (currentTimeMillis >= 295000) {
                log("record timeout : en pred");
                notifyRecordLengthOut();
            }
        } else if (str != null && str.equals(QuestionTypeEnum.CN_WORD_SCORE.getValue())) {
            ssoundFeed(bArr, i);
            if (currentTimeMillis >= 18000) {
                log("record timeout : cn word");
                notifyRecordLengthOut();
            }
        } else if (str != null && str.equals(QuestionTypeEnum.CN_SENT_SCORE.getValue())) {
            ssoundFeed(bArr, i);
            if (currentTimeMillis >= 295000) {
                log("record timeout : cn sent");
                notifyRecordLengthOut();
            }
        } else if (str == null || !str.equals(QuestionTypeEnum.CN_PRED_SCORE.getValue())) {
            ssoundFeed(bArr, i);
        } else {
            ssoundFeed(bArr, i);
            if (currentTimeMillis >= 295000) {
                log("record timeout : cn pred");
                notifyRecordLengthOut();
            }
        }
    }

    public void startWithPCM(String str) {
        String str2 = "warrantId timeout";
        String str3 = "Please try again later.";
        String str4 = "Engine is reIniting.";
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("startWithPCM: ");
        stringBuilder.append(str);
        String stringBuilder2 = stringBuilder.toString();
        String str5 = TAG;
        LocalLog.w(str5, stringBuilder2);
        try {
            if (!TextUtils.isEmpty(str)) {
                if (!this.mIsEngineInitSuccess) {
                    LocalLog.w(str5, str4);
                    buildEndResult(60002, str4);
                } else if (this.mIsRecording) {
                    LocalLog.w(str5, str3);
                    buildEndResult(70012, str3);
                } else if (isTipWarrantTimeout(true)) {
                    LocalLog.w(str5, str2);
                    buildEndResult(70017, str2);
                } else {
                    if (isTipWarrantTimeout(false)) {
                        WarrantIdNeedUpdateCallback warrantIdNeedUpdateCallback = this.mWarrantIdNeedUpdateCallback;
                        if (warrantIdNeedUpdateCallback != null) {
                            warrantIdNeedUpdateCallback.onWarrantIdNeedUpdate();
                        }
                    }
                    selectServerTypeWhenAuto();
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("StartCfg");
                    stringBuilder3.append(this.mStartCfg.toString());
                    log(stringBuilder3.toString());
                    byte[] bArr = new byte[64];
                    if (SSoundStart(bArr) == 0) {
                        notifyEvalTokenId(new String(bArr).trim());
                        notifyEvalRequestId(new String(bArr).trim());
                        bArr = new byte[4096];
                        try {
                            FileInputStream uniqueKeyTreeMap = new UniqueKeyTreeMap(str);
                            addMute();
                            while (true) {
                                int read = uniqueKeyTreeMap.read(bArr, 0, 3072);
                                if (read <= 0) {
                                    break;
                                } else if (SSound.ssound_feed(this.mEngineState, bArr, read) != 0) {
                                    break;
                                } else {
                                    Thread.sleep(this.mLocalEvalBlankSleepTime);
                                }
                            }
                            uniqueKeyTreeMap.close();
                        } catch (IOException unused) {
                            buildEndResult(70011, "feed audio data fail");
                        }
                        stopNative();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public JSONObject buildStartJson(String str, JSONObject jSONObject) throws JSONException {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("buildStartJson UserId: ");
        stringBuilder.append(str);
        stringBuilder.append("  request: ");
        stringBuilder.append(jSONObject);
        LocalLog.w(TAG, stringBuilder.toString());
        if (str == null) {
            str = "guest";
        }
        UploadLoggerLightUtils instance = UploadLoggerLightUtils.getInstance();
        if (instance != null) {
            instance.setUsertId(str);
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        str = str.trim();
        this.mUserId = str;
        jSONObject4.put("userId", str);
        jSONObject4.put("deviceId", getUid());
        if (jSONObject != null) {
            jSONObject.put("attachAudioUrl", 1);
        }
        String str2 = "audioType";
        String str3 = "sampleRate";
        str2 = "sampleBytes";
        str2 = "channel";
        jSONObject3.put("saveAudio", this.mSaveAudio).put(str2, this.mAudioTypeForEva.getValue()).put(str3, this.mSampleRate).put(str2, this.mSampleBytes).put(str2, this.mChannel);
        if (!TextUtils.isEmpty(this.mCompress)) {
            jSONObject3.put("compress", this.mCompress);
        }
        if (!TextUtils.isEmpty(this.mWarrantId)) {
            jSONObject4.put("warrantId", this.mWarrantId);
        }
        str2 = "soundIntensityEnable";
        str2 = "enableRetry";
        str2 = "enableContonative";
        jSONObject2.put("coreProvideType", this.mCoreProvideTypeEnum.getValue()).put(str2, this.mVolume).put(str2, this.enableRetry).put(str2, this.enableContonative).put("app", jSONObject4).put("audio", jSONObject3).put("request", jSONObject);
        return jSONObject2;
    }

    public void startWithCustomAudio() {
        String str = TAG;
        LocalLog.w(str, "startWithCustomAudio");
        String str2;
        if (!this.mIsEngineInitSuccess) {
            str2 = "Engine is reIniting.";
            LocalLog.w(str, str2);
            buildEndResult(60002, str2);
        } else if (this.mIsRecording) {
            str2 = "Please try again later.";
            LocalLog.w(str, str2);
            buildEndResult(70012, str2);
        } else if (isTipWarrantTimeout(true)) {
            str2 = "warrantId timeout";
            LocalLog.w(str, str2);
            buildEndResult(70017, str2);
        } else {
            if (isTipWarrantTimeout(false)) {
                WarrantIdNeedUpdateCallback warrantIdNeedUpdateCallback = this.mWarrantIdNeedUpdateCallback;
                if (warrantIdNeedUpdateCallback != null) {
                    warrantIdNeedUpdateCallback.onWarrantIdNeedUpdate();
                }
            }
            buildAvdStartJson();
            selectServerTypeWhenAuto();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("StartCfg");
            stringBuilder.append(this.mStartCfg.toString());
            log(stringBuilder.toString());
            byte[] bArr = new byte[64];
            if (SSoundStart(bArr) == 0) {
                notifyEvalTokenId(new String(bArr).trim());
                notifyEvalRequestId(new String(bArr).trim());
                this.mStartRecordTimeStamp = System.currentTimeMillis();
                this.mIsRecording = true;
                notifyBegin();
                addMute();
            }
        }
    }

    private void addResourcePathForCHN(JSONObject jSONObject, String str) {
        String str2 = TAG;
        LocalLog.w(str2, "addResourcePathForCHN");
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append("/eval/bin");
            File[] listFiles = new UniqueKeyTreeMap(stringBuilder.toString()).listFiles();
            if (listFiles == null) {
                LocalLog.e(str2, "chn resource, bin file is empty");
                return;
            }
            for (File name : listFiles) {
                String name2 = name.getName();
                if (name2.startsWith("chn")) {
                    String[] split = name2.split("\\.");
                    if (split.length >= 2) {
                        String str3;
                        StringBuilder stringBuilder2;
                        CharSequence charSequence = split[1];
                        if (TextUtils.equals("wrd", charSequence)) {
                            str3 = "cn.word.score";
                        } else if (TextUtils.equals("snt", charSequence)) {
                            str3 = "cn.sent.score";
                        } else {
                            stringBuilder2 = new StringBuilder();
                            stringBuilder2.append("cn.");
                            stringBuilder2.append(charSequence);
                            stringBuilder2.append(".score");
                            str3 = stringBuilder2.toString();
                        }
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(str);
                        stringBuilder2.append("/eval/bin/");
                        stringBuilder2.append(name2);
                        jSONObject.put(str3, buildJsonObject(stringBuilder2.toString()));
                    } else {
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append("chn resource, arr.length < 2, fileName: ");
                        stringBuilder3.append(name2);
                        LocalLog.e(str2, stringBuilder3.toString());
                    }
                }
            }
        } catch (JSONException e) {
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("addResourcePathForCHN exception, msg: ");
            stringBuilder4.append(e.getLocalizedMessage());
            LocalLog.e(str2, stringBuilder4.toString());
            e.printStackTrace();
        }
    }

    private void addResourcePathForENG(JSONObject jSONObject, String str) {
        String str2 = TAG;
        LocalLog.w(str2, "addResourcePathForENG");
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append("/eval/bin");
            File[] listFiles = new UniqueKeyTreeMap(stringBuilder.toString()).listFiles();
            if (listFiles == null) {
                LocalLog.e(str2, "eng resource, bin file is empty");
                return;
            }
            for (File name : listFiles) {
                String name2 = name.getName();
                if (name2.startsWith("eng")) {
                    String[] split = name2.split("\\.");
                    if (split.length >= 2) {
                        String str3;
                        StringBuilder stringBuilder2;
                        CharSequence charSequence = split[1];
                        if (TextUtils.equals("wrd", charSequence)) {
                            str3 = "en.word.score";
                        } else if (TextUtils.equals("snt", charSequence)) {
                            str3 = "en.sent.score";
                        } else {
                            stringBuilder2 = new StringBuilder();
                            stringBuilder2.append("en.");
                            stringBuilder2.append(charSequence);
                            stringBuilder2.append(".score");
                            str3 = stringBuilder2.toString();
                        }
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(str);
                        stringBuilder2.append("/eval/bin/");
                        stringBuilder2.append(name2);
                        jSONObject.put(str3, buildJsonObject(stringBuilder2.toString()));
                    } else {
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append("eng resource, arr.length < 2, fileName: ");
                        stringBuilder3.append(name2);
                        LocalLog.e(str2, stringBuilder3.toString());
                    }
                }
            }
        } catch (JSONException e) {
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("addResourcePathForENG exception, msg: ");
            stringBuilder4.append(e.getLocalizedMessage());
            LocalLog.e(str2, stringBuilder4.toString());
            e.printStackTrace();
        }
    }

    private void createCondition(String str) {
        String str2 = ":8080";
        String str3 = "ws://";
        try {
            String str4 = "";
            if (TextUtils.isEmpty(this.mAppKey)) {
                this.mAppKey = str4;
            }
            if (TextUtils.isEmpty(str)) {
                buildEndResult(70020, " init fail, please set userId");
            }
            String str5 = str.equals("deprecatedCreateEngine") ? str4 : str;
            if (isTestAccount()) {
                if (this.mIsEnableWS) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(str3);
                    stringBuilder.append(HttpDNS2.NATIVE_URLS_DEBUG[6]);
                    stringBuilder.append(str2);
                    str = stringBuilder.toString();
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(str3);
                    stringBuilder2.append(HttpDNS2.CONTROL_NATIVE_URLS_DEBUG[0]);
                    stringBuilder2.append(str2);
                    str2 = stringBuilder2.toString();
                    if (this.mIsControlDevice) {
                        str = str2;
                    }
                    newEngine(false, str);
                } else {
                    newEngine(false, this.mIsControlDevice ? this.mControlTestServerAPI : this.mTestServerAPI);
                }
                return;
            }
            CoreProvideTypeEnum coreProvideTypeEnum = this.mCoreProvideTypeEnum;
            if (coreProvideTypeEnum != CoreProvideTypeEnum.AUTO) {
                if (coreProvideTypeEnum != CoreProvideTypeEnum.CLOUD) {
                    newEngine(false, this.mIsControlDevice ? this.mControlServerAPI : this.mServerAPI);
                }
            }
            HttpDNS2 httpDNS2 = new HttpDNS2(this.mContext, this.mAppKey, str5, "187654", getUid(), this.mWarrantId, this.mIsControlDevice, this.isHttpsDNSRequest);
            this.mHttpDNS = httpDNS2;
            httpDNS2.setHttpDnsListener(this);
            HttpDNS2 httpDNS22 = this.mHttpDNS;
            if (httpDNS22 != null) {
                httpDNS22.getCurrentUsableIp();
            }
        } catch (JSONException unused) {
        }
    }

    public void start() {
        String str = TAG;
        LocalLog.w(str, "start");
        String str2;
        if (!this.mIsEngineInitSuccess) {
            str2 = "Engine is reIniting.";
            LocalLog.w(str, str2);
            buildEndResult(60002, str2);
        } else if (this.mIsRecording) {
            str2 = "Please try again later.";
            LocalLog.w(str, str2);
            buildEndResult(70012, str2);
        } else if (!AuthorityUtils.permissionChecks(this.mContext, "android.permission.RECORD_AUDIO")) {
            str2 = "no record authority";
            LocalLog.w(str, str2);
            buildEndResult(70006, str2);
        } else if (isTipWarrantTimeout(true)) {
            str2 = "warrantId timeout";
            LocalLog.w(str, str2);
            buildEndResult(70017, str2);
        } else {
            if (isTipWarrantTimeout(false)) {
                WarrantIdNeedUpdateCallback warrantIdNeedUpdateCallback = this.mWarrantIdNeedUpdateCallback;
                if (warrantIdNeedUpdateCallback != null) {
                    warrantIdNeedUpdateCallback.onWarrantIdNeedUpdate();
                }
            }
            this.mExecutorService.execute(new Runnable() {
                public void run() {
                    try {
                        BaseSingEngine.this.log_thread("start", Thread.currentThread().getId());
                        BaseSingEngine.this.buildAvdStartJson();
                        BaseSingEngine.this.selectServerTypeWhenAuto();
                        BaseSingEngine baseSingEngine = BaseSingEngine.this;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(" ");
                        stringBuilder.append(BaseSingEngine.this.mStartCfg.toString());
                        baseSingEngine.log(stringBuilder.toString());
                        byte[] bArr = new byte[64];
                        int access$700 = BaseSingEngine.this.SSoundStart(bArr);
                        String trim = new String(bArr).trim();
                        BaseSingEngine.this.notifyEvalTokenId(trim);
                        BaseSingEngine.this.notifyEvalRequestId(trim);
                        if (access$700 == 0) {
                            String access$1000 = BaseSingEngine.this.getRecordFilePathV1(trim);
                            baseSingEngine = BaseSingEngine.this;
                            baseSingEngine.mLastRecordPath = baseSingEngine.getLastRecordFilePath(access$1000);
                            XSAudioRecorder instance = XSAudioRecorder.getInstance();
                            baseSingEngine = BaseSingEngine.this;
                            long j = baseSingEngine.mRecordInterval;
                            boolean z = baseSingEngine.mEvalStability;
                            byte[] access$1200 = baseSingEngine.getMuteByte();
                            baseSingEngine = BaseSingEngine.this;
                            if (instance.start(j, z, access$1200, access$1000, baseSingEngine.mAudioSource, baseSingEngine.getAudioType(), new OnAudioDataCallback() {
                                public void onRecordStop() {
                                    String str = BaseSingEngine.TAG;
                                    LocalLog.w(str, "onRecordStop() called");
                                    LocalLog.e(str, "pcmToWav:   onRecordStop  start  ");
                                    BaseSingEngine.this.stopNative();
                                    LocalLog.e(str, "pcmToWav:   onRecordStop  stop   ");
                                    BaseSingEngine.this.mIsRecording = false;
                                    BaseSingEngine.this.notifyRecordStop();
                                }

                                public void onBeginRecorder() {
                                    LocalLog.w(BaseSingEngine.TAG, "onBeginRecorder: ");
                                    BaseSingEngine.this.notifyBegin();
                                    BaseSingEngine.this.mIsRecording = true;
                                    BaseSingEngine.this.mStartRecordTimeStamp = System.currentTimeMillis();
                                }

                                public void onCancel() {
                                    LocalLog.w(BaseSingEngine.TAG, "onCancel: ");
                                    BaseSingEngine.this.cancelNative();
                                    BaseSingEngine.this.mIsRecording = false;
                                    BaseSingEngine.this.notifyRecordStop();
                                }

                                public void onError(int i, String str) {
                                    StringBuilder stringBuilder = new StringBuilder();
                                    stringBuilder.append("onError 权限错误: ");
                                    stringBuilder.append(str);
                                    LocalLog.w(BaseSingEngine.TAG, stringBuilder.toString());
                                    BaseSingEngine baseSingEngine = BaseSingEngine.this;
                                    if (baseSingEngine.mAudioErrorCallback != null) {
                                        baseSingEngine.mIsRecording = false;
                                        BaseSingEngine.this.mAudioErrorCallback.onAudioError(i);
                                    }
                                }

                                public void onAudioCreate(String str) {
                                    LocalLog.w(BaseSingEngine.TAG, "audio create complete");
                                    AudioCreateCallback audioCreateCallback = BaseSingEngine.this.mAudioCreate;
                                    if (audioCreateCallback != null) {
                                        audioCreateCallback.onAudioCreate(str);
                                    }
                                }

                                public void onCancelQuiet() {
                                    LocalLog.w(BaseSingEngine.TAG, "onCancelQuiet() called");
                                    BaseSingEngine.this.mIsRecording = false;
                                    BaseSingEngine.this.delete();
                                }

                                public void onAudioData(byte[] bArr, int i) {
                                    BaseSingEngine.this.playR(bArr, i);
                                }
                            })) {
                                BaseSingEngine.this.log("StreamAudioRecorder start success");
                            } else {
                                BaseSingEngine.this.buildEndResult(70004, "StreamAudioRecorder start error");
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    private JSONObject getNativeZipResPath2(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("localResourcePath: ");
        stringBuilder.append(str);
        String stringBuilder2 = stringBuilder.toString();
        String str2 = TAG;
        LocalLog.d(str2, stringBuilder2);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("shareType", this.mOffLineEnum.getValue());
            if (!TextUtils.isEmpty(this.authenServer)) {
                jSONObject.put("authenServer", this.authenServer);
            }
            int i = AnonymousClass10.$SwitchMap$com$constraint$OffLineSourceEnum[this.mOffLineEnum.ordinal()];
            if (i == 1) {
                addResourcePathForCHN(jSONObject, str);
                addResourcePathForENG(jSONObject, str);
            } else if (i != 2) {
                addResourcePathForENG(jSONObject, str);
            } else {
                addResourcePathForCHN(jSONObject, str);
            }
        } catch (JSONException e) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("getNativeZipResPath2 exception, msg: ");
            stringBuilder3.append(e.getLocalizedMessage());
            LocalLog.e(str2, stringBuilder3.toString());
            e.printStackTrace();
        }
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append("nativeZipJson: ");
        stringBuilder4.append(jSONObject);
        LocalLog.w(str2, stringBuilder4.toString());
        return jSONObject;
    }

    public JSONObject buildInitJson(String str, String str2) throws JSONException {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("buildInitJson appKey: ");
        stringBuilder.append(str);
        stringBuilder.append("  secretKey: ");
        stringBuilder.append(str2);
        LocalLog.w(TAG, stringBuilder.toString());
        if (str == null || str2 == null) {
            buildEndResult(60000, "please check your appKey,secretKey");
        }
        this.mAppKey = str;
        stringBuilder = new StringBuilder();
        stringBuilder.append(AiUtil.getFilesDir(this.mContext.getApplicationContext()).getPath());
        stringBuilder.append("/crash.txt");
        String stringBuilder2 = stringBuilder.toString();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enable", 1);
        jSONObject.put("output", stringBuilder2);
        JSONObject jSONObject2 = new JSONObject();
        str2 = "logLevel";
        jSONObject2.put("appKey", str).put("secretKey", str2).put("logEnable", this.mLogEnable).put(str2, this.mLogLevel).put("prof", jSONObject);
        return jSONObject2;
    }

    public void delete() {
        LocalLog.w(TAG, "delete");
        this.mIsEngineInitSuccess = false;
        this.mIsRecording = false;
        int ssound_delete = SSound.ssound_delete(this.mEngineState);
        this.mEngineState = 0;
        if (ssound_delete != 0) {
            buildEndResult(70010, "delete error");
        }
        log_thread("ssound_delete", Thread.currentThread().getId());
        HttpDNS2 httpDNS2 = this.mHttpDNS;
        if (httpDNS2 != null) {
            httpDNS2.setHttpDnsListener(null);
        }
        this.mResultListener = null;
        this.mAudioErrorCallback = null;
        this.mSEIpCallback = null;
    }

    protected ResultBody preaseResultJson(String str) {
        ResultBody resultBody;
        String str2 = "error";
        String str3 = "errId";
        String str4 = "";
        int i = -1;
        try {
            JSONObject uniqueKeyTreeMap = new UniqueKeyTreeMap(str);
            if (uniqueKeyTreeMap.has(str3)) {
                i = uniqueKeyTreeMap.optInt(str3);
            }
            if (uniqueKeyTreeMap.has(str2)) {
                str2 = uniqueKeyTreeMap.optString(str2);
                resultBody = new ResultBody();
                resultBody.setApplicationId(str4);
                resultBody.setRecordId(str4);
                resultBody.setCode(i);
                resultBody.setMessage(str2);
                resultBody.setRequestId(str4);
                resultBody.setJson(str);
                return resultBody;
            }
        } catch (Exception unused) {
        }
        str2 = str4;
        resultBody = new ResultBody();
        resultBody.setApplicationId(str4);
        resultBody.setRecordId(str4);
        resultBody.setCode(i);
        resultBody.setMessage(str2);
        resultBody.setRequestId(str4);
        resultBody.setJson(str);
        return resultBody;
    }

    private void selectServerTypeWhenAuto() {
        LocalLog.w(TAG, "selectServerTypeWhenAuto");
        try {
            CoreProvideTypeEnum coreProvideTypeEnum = this.mCoreProvideTypeEnum;
            CoreProvideTypeEnum coreProvideTypeEnum2 = CoreProvideTypeEnum.CLOUD;
            if (coreProvideTypeEnum == coreProvideTypeEnum2) {
                this.mResultTag = coreProvideTypeEnum2.getValue();
                return;
            }
            CoreProvideTypeEnum coreProvideTypeEnum3 = CoreProvideTypeEnum.NATIVE;
            if (coreProvideTypeEnum == coreProvideTypeEnum3) {
                this.mResultTag = coreProvideTypeEnum3.getValue();
                return;
            }
            String str = "coreProvideType";
            if (NetWorkUtil.getInstance().isConnected(this.mContext)) {
                this.mStartCfg.put(str, coreProvideTypeEnum2.getValue());
                this.mResultTag = coreProvideTypeEnum2.getValue();
            } else {
                this.mStartCfg.put(str, coreProvideTypeEnum3.getValue());
                this.mResultTag = coreProvideTypeEnum3.getValue();
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private String getUid() {
        String c = PluginManager.b(this.mContext).c();
        boolean isEmpty = TextUtils.isEmpty(c);
        String str = TAG;
        StringBuilder stringBuilder;
        if (isEmpty) {
            int nextInt = new Random().nextInt(990000) + 10000;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Android2.2.1");
            stringBuilder.append(this.mAppKey);
            stringBuilder.append(System.currentTimeMillis());
            stringBuilder.append(nextInt);
            c = stringBuilder.toString();
            LocalLog.e(str, c);
            c = MD5Utils.getStrMD5(c);
            stringBuilder = new StringBuilder();
            stringBuilder.append("strMD5: ");
            stringBuilder.append(c);
            LogUtil.d(str, stringBuilder.toString());
            PluginManager.b(this.mContext).e(c);
            return c;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("uid: ");
        stringBuilder.append(c);
        LogUtil.d(str, stringBuilder.toString());
        return c;
    }

    private void ssoundFeed(byte[] bArr, int i) {
        if (this.mIsEngineInitSuccess) {
            if (!(bArr == null || bArr.length == 0)) {
                if (i != 0) {
                    notifyRecordingBuffer(bArr, i);
                    if (!this.mIsRecording) {
                        return;
                    }
                    if (SSound.ssound_feed(this.mEngineState, bArr, i) != 0 || this.mINeedStopEngine) {
                        stop();
                    }
                }
            }
            return;
        }
        LocalLog.w(TAG, "engine is delete, stop record");
        if (XSAudioRecorder.getInstance().isRecording()) {
            XSAudioRecorder.getInstance().stopRecord();
        }
    }

    protected void updateWssUrl(String str) {
        this.mINeedStopEngine = true;
        if (this.mIsInitEngineByNetError && this.mIsUseNewEngine) {
            ResultBody preaseResultJson = preaseResultJson(str);
            if (preaseResultJson.getCode() == 16385 || preaseResultJson.getCode() == 16386 || preaseResultJson.getCode() == 16387 || preaseResultJson.getCode() == 16388 || preaseResultJson.getCode() == 16389) {
                HttpDNS2 httpDNS2 = this.mHttpDNS;
                if (httpDNS2 != null) {
                    httpDNS2.updateWssUrlWithTimer();
                    this.mIsEngineInitSuccess = false;
                }
            }
        }
    }

    private void addCloudInitJson(String str) throws JSONException {
        LocalLog.w(TAG, "addCloudInitJson");
        JSONObject jSONObject = new JSONObject();
        String str2 = "serverTimeout";
        String str3 = "enableAsync";
        jSONObject.put("enable", 1).put("server", str).put("connectTimeout", this.mDefaultConnectTimeout).put(str2, this.mDefaultServerTimeout).put(str3, this.enableAsync);
        this.mNewCfg.put("cloud", jSONObject);
    }

    private void buildAvdInitJson() throws JSONException {
        LocalLog.w(TAG, "buildAvdInitJson");
        if (this.mUseVad) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enable", 1);
            jSONObject.put("res", buildAvdPath());
            jSONObject.put("maxBeginSil", this.mFrontVadTime / 30);
            jSONObject.put("rightMargin", this.mBackVadTime / 50);
            this.mNewCfg.put("vad", jSONObject);
        }
    }

    private void buildEngineJson(String str) throws JSONException {
        LocalLog.w(TAG, "buildEngineJson");
        CoreProvideTypeEnum coreProvideTypeEnum = this.mCoreProvideTypeEnum;
        if (coreProvideTypeEnum == CoreProvideTypeEnum.AUTO) {
            addCloudInitJson(str);
            addNativeInitJson();
        } else if (coreProvideTypeEnum == CoreProvideTypeEnum.CLOUD) {
            addCloudInitJson(str);
        } else {
            if (coreProvideTypeEnum == CoreProvideTypeEnum.NATIVE) {
                addNativeInitJson();
            }
        }
    }

    @NonNull
    private String getRecordFilePathV1(@NonNull String str) {
        String str2 = this.mAudioPath;
        StringBuilder stringBuilder = new StringBuilder();
        String str3 = Consts.DOT;
        stringBuilder.append(str3);
        stringBuilder.append(AudioTypeEnum.WAV.getValue());
        if (!str2.endsWith(stringBuilder.toString())) {
            str2 = this.mAudioPath;
            stringBuilder = new StringBuilder();
            stringBuilder.append(str3);
            stringBuilder.append(AudioTypeEnum.MP3.getValue());
            if (!str2.endsWith(stringBuilder.toString())) {
                str2 = this.mAudioPath;
                stringBuilder = new StringBuilder();
                stringBuilder.append(str3);
                stringBuilder.append(AudioTypeEnum.PCM.getValue());
                if (!str2.endsWith(stringBuilder.toString())) {
                    if (!this.mAudioPath.endsWith(".m")) {
                        StringBuilder stringBuilder2;
                        str2 = this.mAudioPath;
                        String str4 = File.separator;
                        if (!str2.endsWith(str4)) {
                            stringBuilder2 = new StringBuilder();
                            stringBuilder2.append(this.mAudioPath);
                            stringBuilder2.append(str4);
                            this.mAudioPath = stringBuilder2.toString();
                        }
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(this.mAudioPath);
                        stringBuilder2.append(str);
                        return stringBuilder2.toString();
                    }
                }
            }
        }
        return this.mAudioPath;
    }

    @Deprecated
    public void setAudioType(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setAudioType: ");
        stringBuilder.append(str);
        LocalLog.w(TAG, stringBuilder.toString());
        if ("pcm".equals(str)) {
            this.mAudioType = AudioTypeEnum.PCM;
        } else if ("wav".equals(str)) {
            this.mAudioType = AudioTypeEnum.WAV;
        } else if ("mp3".equals(str)) {
            this.mAudioType = AudioTypeEnum.MP3;
        } else {
            throw new UniqueKeyTreeMap("audioType is invalid");
        }
    }

    private boolean checkAccountAndEnvironment(String str) {
        if (this.mCoreProvideTypeEnum == CoreProvideTypeEnum.NATIVE) {
            return true;
        }
        String str2 = " The account does not match the environment";
        String str3 = "trial";
        if (TextUtils.isEmpty(this.mAppKey) || isTestAccount()) {
            if (!(TextUtils.isEmpty(this.mAppKey) || !isTestAccount() || str.contains(str3))) {
                buildEndResult(70016, str2);
                return false;
            }
        } else if (str.contains(str3)) {
            buildEndResult(70016, str2);
            return false;
        }
        return true;
    }

    private void newEngine(boolean z, final String str) throws JSONException {
        LocalLog.w(TAG, "newEngine");
        this.mIsUseNewEngine = z;
        SEIpCallback sEIpCallback = this.mSEIpCallback;
        if (sEIpCallback != null) {
            sEIpCallback.onSEIp(str);
        }
        if (!this.mExecutorService.isShutdown() && checkAccountAndEnvironment(str)) {
            this.mExecutorService.execute(new Runnable() {
                public void run() {
                    try {
                        BaseSingEngine.this.log("before buildEngine");
                        BaseSingEngine.this.buildEngineJson(str);
                        BaseSingEngine.this.log("after buildEngine and before buildAvd");
                        BaseSingEngine.this.buildAvdInitJson();
                        BaseSingEngine.this.log("after buildAvd and before ssound_new");
                        BaseSingEngine.this.changeFinalLogLevel();
                        BaseSingEngine baseSingEngine = BaseSingEngine.this;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("NewCfg");
                        stringBuilder.append(BaseSingEngine.this.mNewCfg.toString());
                        baseSingEngine.log(stringBuilder.toString());
                        baseSingEngine = BaseSingEngine.this;
                        baseSingEngine.mEngineState = SSound.ssound_new(baseSingEngine.mNewCfg.toString(), BaseSingEngine.this.mContext);
                        BaseSingEngine.this.log("after ssound_new");
                        baseSingEngine = BaseSingEngine.this;
                        if (baseSingEngine.mEngineState == 0) {
                            baseSingEngine.buildEndResult(60001, " init fail, please check param");
                            return;
                        }
                        baseSingEngine.mStreamAudioPlayer = StreamAudioPlayer.getInstance();
                        baseSingEngine = BaseSingEngine.this;
                        baseSingEngine.mIsEngineInitSuccess = true;
                        baseSingEngine.notifyReady();
                        BaseSingEngine.this.log_thread("ssound_new", Thread.currentThread().getId());
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    private void stopNative() {
        String str = TAG;
        LocalLog.w(str, "stopNative");
        long currentTimeMillis = System.currentTimeMillis();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("stopNative: start   : ");
        stringBuilder.append(currentTimeMillis);
        LocalLog.e(str, stringBuilder.toString());
        int ssound_stop = SSound.ssound_stop(this.mEngineState);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("stopNative:  end    : ");
        stringBuilder2.append(System.currentTimeMillis() - currentTimeMillis);
        LocalLog.e(str, stringBuilder2.toString());
        if (ssound_stop != 0) {
            buildEndResult(70002, "engine stop error");
        }
        log_thread("ssound_stop", Thread.currentThread().getId());
    }

    public void enableRealTimeMode() {
        JSONObject jSONObject = this.mStartCfg;
        if (jSONObject != null) {
            try {
                String str = "request";
                if (jSONObject.has(str)) {
                    jSONObject = this.mStartCfg.getJSONObject(str);
                    str = "feedback";
                    if (jSONObject.has(str)) {
                        jSONObject.remove(str);
                    } else {
                        jSONObject.put(str, 1);
                    }
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    public void httpDNSDataFail() {
        String str = ":8080";
        String str2 = "ws://";
        String str3 = TAG;
        LocalLog.w(str3, "httpDNSDataFail");
        try {
            if (this.mIsEnableWS) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(HttpDNS2.NATIVE_URLS_DEBUG[0]);
                stringBuilder.append(str);
                String stringBuilder2 = stringBuilder.toString();
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append(str2);
                stringBuilder3.append(HttpDNS2.CONTROL_NATIVE_URLS_RELEASE[0]);
                stringBuilder3.append(str);
                str = stringBuilder3.toString();
                if (this.mIsControlDevice) {
                    stringBuilder2 = str;
                }
                newEngine(false, stringBuilder2);
                return;
            }
            newEngine(false, this.mIsControlDevice ? this.mControlServerAPI : this.mServerAPI);
        } catch (JSONException unused) {
            LocalLog.w(str3, "httpDNSDataFail Excption");
        }
    }

    protected void notifyEnd(ResultBody resultBody) {
        if (resultBody.getCode() != 0) {
            LocalLog.e(TAG, String.format("errorCode:%d;\terrorMsg:%s;", new Object[]{Integer.valueOf(resultBody.getCode()), resultBody.getMessage()}));
            autoUploadLog(resultBody.getCode());
        }
        ResultListener resultListener = this.mResultListener;
        if (resultListener != null) {
            resultListener.onEnd(resultBody);
        }
    }

    private int SSoundStart(byte[] bArr) {
        LocalLog.w(TAG, "SSoundStart");
        try {
            this.mINeedStopEngine = false;
            log_thread("ssound_ssound_start_test", Thread.currentThread().getId());
            int ssound_start = SSound.ssound_start(this.mEngineState, this.mStartCfg.toString(), bArr, new ssound_callback() {
                public int run(byte[] bArr, int i, byte[] bArr2, int i2) {
                    BaseSingEngine.this.log_thread("ssound_ssound_start", Thread.currentThread().getId());
                    if (i == SSound.SSOUND_MESSAGE_TYPE_JSON) {
                        String trim = new String(bArr2, 0, i2).trim();
                        if (trim.isEmpty()) {
                            long j = BaseSingEngine.this.mEngineState;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append(" empty result：");
                            stringBuilder.append(trim);
                            SSound.ssound_log(j, stringBuilder.toString());
                        }
                        BaseSingEngine.this.ssoundCallBack(BaseSingEngine.this.getRequestIdByCloud(bArr), trim);
                    } else if (i == SSound.SSOUND_MESSAGE_TYPE_BIN) {
                        OnCompressAudioStreamCallback onCompressAudioStreamCallback;
                        if (bArr2 != null) {
                            if (i2 != 0) {
                                onCompressAudioStreamCallback = BaseSingEngine.this.onCompressAudioStreamCallback;
                                if (onCompressAudioStreamCallback != null) {
                                    onCompressAudioStreamCallback.onCompressAudioStream(bArr2, i2);
                                }
                            }
                        }
                        onCompressAudioStreamCallback = BaseSingEngine.this.onCompressAudioStreamCallback;
                        if (onCompressAudioStreamCallback != null) {
                            onCompressAudioStreamCallback.onCompressAudioStreamEnd();
                        }
                    }
                    return 0;
                }
            }, this.mContext);
            if (ssound_start != 0) {
                stop();
            }
            return ssound_start;
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    private void addMute() {
        if (this.mEvalStability) {
            AudioTypeForEvaEnum audioTypeForEvaEnum = this.mAudioTypeForEva;
            if (audioTypeForEvaEnum == AudioTypeForEvaEnum.WAV || audioTypeForEvaEnum == AudioTypeForEvaEnum.MP3) {
                byte[] muteByte = getMuteByte();
                int length = muteByte.length;
                SSound.ssound_feed(this.mEngineState, muteByte, length);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("writing mute:   ");
                stringBuilder.append(muteByte);
                stringBuilder.append("  ,length: ");
                stringBuilder.append(length);
                LocalLog.w(TAG, stringBuilder.toString());
            }
        }
    }

    private String buildAvdPath() throws JSONException {
        LocalLog.w(TAG, "buildAvdPath");
        if (this.mNeedCheckResource) {
            this.mAvdLocalPath = AiUtil.getFilePathFromAssets(this.mContext, NativeResource.vadResourceName);
        } else if (this.mAvdLocalPath == null) {
            this.mAvdLocalPath = AiUtil.getFilePathFromAssets(this.mContext, NativeResource.vadResourceName);
        }
        return this.mAvdLocalPath;
    }

    private void buildAvdStartJson() {
        LocalLog.w(TAG, "buildAvdStartJson");
        try {
            if (this.mUseVad) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("vadEnable", this.mVadEnable);
                this.mStartCfg.put("vad", jSONObject);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private JSONObject buildNativePath() {
        String str = TAG;
        LocalLog.w(str, "buildNativePath");
        final String makeSureResourcePathNotNull = makeSureResourcePathNotNull();
        String file = this.mZipMD5Manager.unzipResourceFile(getResourceName(), this.mUserNativeZipPath, makeSureResourcePathNotNull, this.mOffLineEnum, new DecErrorCallback() {
            public void decErrorCallback(Exception exception) {
                BaseSingEngine.this.mUserNativeUnZipPath = "";
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("第一次解析zip资源失败 ： error_msg = ");
                stringBuilder.append(exception.toString());
                LocalLog.e(BaseSingEngine.TAG, stringBuilder.toString());
                BaseSingEngine baseSingEngine = BaseSingEngine.this;
                ZipMD5Manager zipMD5Manager = baseSingEngine.mZipMD5Manager;
                String resourceName = baseSingEngine.getResourceName();
                BaseSingEngine baseSingEngine2 = BaseSingEngine.this;
                baseSingEngine.mLocalResourcePath = zipMD5Manager.unzipResourceFile(resourceName, baseSingEngine2.mUserNativeZipPath, makeSureResourcePathNotNull, baseSingEngine2.mOffLineEnum, new DecErrorCallback() {
                    public void decErrorCallback(Exception exception) {
                        String message = exception.getMessage();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("第二次解析zip资源失败 ： error_msg = ");
                        stringBuilder.append(message);
                        stringBuilder.append(" cause = ");
                        stringBuilder.append(exception.getCause());
                        stringBuilder.append(" LocalizedMessag = ");
                        stringBuilder.append(exception.getLocalizedMessage());
                        LocalLog.e(BaseSingEngine.TAG, stringBuilder.toString());
                        BaseSingEngine baseSingEngine = BaseSingEngine.this;
                        if (baseSingEngine.mEngineState != 0) {
                            baseSingEngine.delete();
                        }
                        BaseSingEngine.this.buildEndResult(70014, message);
                    }
                }).toString();
            }
        }).toString();
        this.mLocalResourcePath = file;
        JSONObject nativeZipResPath2 = getNativeZipResPath2(file);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("buildNativePath: ");
        stringBuilder.append(nativeZipResPath2.toString());
        LocalLog.e(str, stringBuilder.toString());
        return nativeZipResPath2;
    }

    private void changeFinalLogLevel() {
        UploadLoggerLightUtils instance = UploadLoggerLightUtils.getInstance();
        if (instance != null) {
            ServiceConfigEntity serviceConfigEntity = instance.getServiceConfigEntity();
            if (serviceConfigEntity != null) {
                GingerSdkBean c = serviceConfigEntity.c();
                if (c != null) {
                    try {
                        this.mNewCfg.put("logLevel", c.b());
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    public void httpDNSDataSuccess(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("httpDNSDataSuccess ip: ");
        stringBuilder.append(str);
        LocalLog.w(TAG, stringBuilder.toString());
        try {
            if (this.mIsEnableWS) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("ws://");
                stringBuilder.append(str);
                stringBuilder.append(":8080");
                str = stringBuilder.toString();
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append("wss://");
                stringBuilder.append(str);
                str = stringBuilder.toString();
            }
            newEngine(true, str);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private String getLastRecordFilePath(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        String str2 = Consts.DOT;
        stringBuilder.append(str2);
        stringBuilder.append(AudioTypeEnum.WAV.getValue());
        if (str.endsWith(stringBuilder.toString())) {
            return str;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(str2);
        stringBuilder.append(AudioTypeEnum.MP3.getValue());
        if (str.endsWith(stringBuilder.toString())) {
            return str;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(str2);
        stringBuilder.append(AudioTypeEnum.PCM.getValue());
        if (str.endsWith(stringBuilder.toString())) {
            return str;
        }
        if (str.endsWith(".m")) {
            return str;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(str2);
        stringBuilder.append(this.mAudioType.getValue());
        return stringBuilder.toString();
    }

    protected void buildEndResult(int i, String str, String str2) {
        ResultBody resultBody = new ResultBody();
        resultBody.setCode(i);
        resultBody.setMessage(str);
        resultBody.setRequestId(str2);
        notifyEnd(resultBody);
    }

    public void disableRealTimeMode() {
        JSONObject jSONObject = this.mStartCfg;
        if (jSONObject != null) {
            String str = "request";
            if (jSONObject.has(str)) {
                Bundle bundle = null;
                try {
                    bundle = this.mStartCfg.getJSONObject(str);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                bundle.remove("feedback");
            }
        }
    }

    public String getResourceName() {
        String str;
        if (TextUtils.isEmpty(this.mZipResourceName)) {
            OffLineSourceEnum offLineSourceEnum = this.mOffLineEnum;
            str = offLineSourceEnum == OffLineSourceEnum.SOURCE_EN ? "resource_en.zip" : offLineSourceEnum == OffLineSourceEnum.SOURCE_CH ? "resource_cn.zip" : "resource.zip";
        } else {
            str = this.mZipResourceName;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("resourceName: ");
        stringBuilder.append(str);
        LocalLog.d(TAG, stringBuilder.toString());
        return str;
    }

    public void playWithInterrupt(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("playWithInterrupt: ");
        stringBuilder.append(str);
        LocalLog.w(TAG, stringBuilder.toString());
        if (str != null) {
            try {
                if (str.contains(".wav") || str.contains(".mp3") || str.contains(".pcm") || str.contains(".m")) {
                    this.mStreamAudioPlayer.playWithInterrupt(str, new AudioPlayCompeletedCallback() {
                        public void onAudioPlayCompeleted() {
                            BaseSingEngine.this.notifyPlayComplected();
                        }
                    });
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void playback() {
        LocalLog.w(TAG, "playback");
        try {
            String str = this.mLastRecordPath;
            if (str == null) {
                return;
            }
            if (str.contains(".wav") || this.mLastRecordPath.contains(".mp3") || this.mLastRecordPath.contains(".pcm") || this.mLastRecordPath.contains(".m")) {
                this.mStreamAudioPlayer.play(this.mLastRecordPath, new AudioPlayCompeletedCallback() {
                    public void onAudioPlayCompeleted() {
                        BaseSingEngine.this.notifyPlayComplected();
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void playback(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("playback: ");
        stringBuilder.append(str);
        LocalLog.w(TAG, stringBuilder.toString());
        if (str != null) {
            try {
                if (str.contains(".wav") || str.contains(".mp3") || str.contains(".pcm") || str.contains(".m")) {
                    this.mStreamAudioPlayer.play(str, new AudioPlayCompeletedCallback() {
                        public void onAudioPlayCompeleted() {
                            BaseSingEngine.this.notifyPlayComplected();
                        }
                    });
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void setAuthInfo(String str, long j) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setAuthInfo: mWarrantId: ");
        stringBuilder.append(str);
        stringBuilder.append("  mAuthTimeout: ");
        stringBuilder.append(j);
        LocalLog.w(TAG, stringBuilder.toString());
        this.mWarrantId = str;
        this.mAuthTimeout = j;
        UploadLoggerLightUtils instance = UploadLoggerLightUtils.getInstance();
        if (instance != null) {
            instance.setWarrantId(str);
        }
    }

    @Deprecated
    public void setServerType(String str) {
        CoreProvideTypeEnum coreProvideTypeEnum = CoreProvideTypeEnum.AUTO;
        if (str.equals(coreProvideTypeEnum.getValue())) {
            this.mCoreProvideTypeEnum = coreProvideTypeEnum;
            return;
        }
        coreProvideTypeEnum = CoreProvideTypeEnum.NATIVE;
        if (str.equals(coreProvideTypeEnum.getValue())) {
            this.mCoreProvideTypeEnum = coreProvideTypeEnum;
        } else {
            this.mCoreProvideTypeEnum = CoreProvideTypeEnum.CLOUD;
        }
    }

    private void autoUploadLog(int i) {
        final UploadLoggerLightUtils instance = UploadLoggerLightUtils.getInstance();
        if (instance != null && instance.isAutoUploadCrash() && !ErrorCode.getErrorCode().contains(Integer.valueOf(i))) {
            uploadLog(this.mContext, this.mAppKey, this.mUserId, new UploadLogListener() {
                public void uploadLogCallback(int i, String str) {
                    if (i == 0) {
                        UploadLoggerLightUtils uploadLoggerLightUtils = instance;
                        r0 = new Object[3];
                        BaseSingEngine baseSingEngine = BaseSingEngine.this;
                        r0[0] = baseSingEngine.mAppKey;
                        r0[1] = baseSingEngine.mUserId;
                        r0[2] = str;
                        uploadLoggerLightUtils.sendTaskIdMsg(String.format("appKey: %s, userId:%s, taskId: %s", r0));
                        return;
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("auto upload crash failed, code: ");
                    stringBuilder.append(i);
                    LocalLog.e(BaseSingEngine.TAG, stringBuilder.toString());
                }
            });
        }
    }

    private void cancelNative() {
        LocalLog.w(TAG, "cancelNative");
        if (SSound.ssound_cancel(this.mEngineState) != 0) {
            buildEndResult(70003, "cancel error");
        }
        log_thread("ssound_cancel", Thread.currentThread().getId());
    }

    private boolean isTipWarrantTimeout(boolean z) {
        z = (System.currentTimeMillis() / 1000) + (z ? this.mAuthTimeOutTime : this.mAuthTipTime) >= this.mAuthTimeout && !TextUtils.isEmpty(this.mWarrantId);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("isTipWarrantTimeout: ");
        stringBuilder.append(z);
        LocalLog.w(TAG, stringBuilder.toString());
        return z;
    }

    private String makeSureResourcePathNotNull() {
        return !TextUtils.isEmpty(this.mUserNativeUnZipPath) ? this.mUserNativeUnZipPath : new File(AiUtil.externalFilesDir(this.mContext), getResourceName().replaceAll("\\.[^.]*$", "")).getPath();
    }

    public void deleteSafe() {
        LocalLog.w(TAG, "deleteSafe");
        if (XSAudioRecorder.getInstance().isRecording()) {
            XSAudioRecorder.getInstance().deleteSafe();
        } else {
            delete();
        }
    }

    protected void initLocalLog(Context context) {
        LocalLog.w(TAG, "initLocalLog");
        LocalLog.setFileName("studio_local_log");
        switchLog(true, false);
        LocalLog.setLogPath(AiUtil.getFilesDir(context.getApplicationContext()).getPath());
    }

    protected void notifyRealTimeEval(JSONObject jSONObject) {
        ResultListener resultListener = this.mResultListener;
        if (resultListener != null && (resultListener instanceof OnRealTimeResultListener)) {
            ((OnRealTimeResultListener) resultListener).onRealTimeEval(jSONObject);
        }
    }

    public void playWithInterrupt() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("playWithInterrupt: ");
        stringBuilder.append(this.mLastRecordPath);
        LocalLog.w(TAG, stringBuilder.toString());
        if (!TextUtils.isEmpty(this.mLastRecordPath)) {
            if (this.mLastRecordPath.contains(".wav") || this.mLastRecordPath.contains(".mp3") || this.mLastRecordPath.contains(".pcm") || this.mLastRecordPath.contains(".m")) {
                playWithInterrupt(this.mLastRecordPath);
            }
        }
    }

    private JSONObject buildJsonObject(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("res", str);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public static boolean clearWavWithDefaultPath(Context context) {
        boolean deleteDirectory = AiUtil.deleteDirectory(getWavDefaultPath(context));
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("clearWavWithDefaultPath，state: ");
        stringBuilder.append(deleteDirectory);
        LocalLog.d(TAG, stringBuilder.toString());
        return deleteDirectory;
    }

    protected void buildEndResult(String str, String str2) {
        ResultBody preaseResultJson = preaseResultJson(str2);
        preaseResultJson.setRequestId(str);
        notifyEnd(preaseResultJson);
    }

    @Deprecated
    public void cancelQuiet() {
        LocalLog.w(TAG, "cancelQuiet");
        if (XSAudioRecorder.getInstance().cancel()) {
            this.mIsRecording = false;
        }
    }

    public void cancelWithCustomAudio() {
        this.mIsRecording = false;
        cancelNative();
        notifyRecordStop();
    }

    protected void notifyResult(JSONObject jSONObject) {
        if (this.mResultListener != null) {
            LocalLog.e(TAG, "notifyResult: ");
            this.mResultListener.onResult(jSONObject);
        }
    }

    public void setOpenVad(boolean z, String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setOpenVad isOpenVAD: ");
        stringBuilder.append(z);
        stringBuilder.append("  resourceName: ");
        stringBuilder.append(str);
        LocalLog.w(TAG, stringBuilder.toString());
        this.mUseVad = z;
        if (z) {
            NativeResource.vadResourceName = str;
        }
    }

    public void stopWithCustomAudio() {
        this.mIsRecording = false;
        stopNative();
        notifyRecordStop();
    }

    private void addNativeInitJson() throws JSONException {
        LocalLog.w(TAG, "addNativeInitJson");
        this.mNewCfg.put("native", buildNativePath());
    }

    private void notifyEvalRequestId(String str) {
        EvalReturnRequestIdCallback evalReturnRequestIdCallback = this.mEvalReturnRequestId;
        if (evalReturnRequestIdCallback != null) {
            evalReturnRequestIdCallback.onGetEvalRequestId(str);
        }
    }

    private void notifyEvalTokenId(String str) {
        EvalReturnTokenIdCallback evalReturnTokenIdCallback = this.mEvalReturnTokenId;
        if (evalReturnTokenIdCallback != null) {
            evalReturnTokenIdCallback.onGetEvalTokenId(str);
        }
    }

    public void cancel() {
        LocalLog.w(TAG, "cancel");
        XSAudioRecorder.getInstance().cancel();
    }

    protected void notifyBackVadTimeOut() {
        ResultListener resultListener = this.mResultListener;
        if (resultListener != null) {
            resultListener.onBackVadTimeOut();
        }
    }

    protected void notifyBegin() {
        ResultListener resultListener = this.mResultListener;
        if (resultListener != null) {
            resultListener.onBegin();
        }
    }

    protected void notifyFrontVadTimeOut() {
        ResultListener resultListener = this.mResultListener;
        if (resultListener != null) {
            resultListener.onFrontVadTimeOut();
        }
    }

    protected void notifyPlayComplected() {
        ResultListener resultListener = this.mResultListener;
        if (resultListener != null) {
            resultListener.onPlayCompeleted();
        }
    }

    protected void notifyReady() {
        ResultListener resultListener = this.mResultListener;
        if (resultListener != null) {
            resultListener.onReady();
        }
    }

    protected void notifyRecordLengthOut() {
        ResultListener resultListener = this.mResultListener;
        if (resultListener != null) {
            resultListener.onRecordLengthOut();
        }
    }

    protected void notifyRecordStop() {
        ResultListener resultListener = this.mResultListener;
        if (resultListener != null) {
            resultListener.onRecordStop();
        }
    }

    protected void notifyRecordingBuffer(byte[] bArr, int i) {
        ResultListener resultListener = this.mResultListener;
        if (resultListener != null) {
            resultListener.onRecordingBuffer(bArr, i);
        }
    }

    protected void notifyUpdateVolume(int i) {
        ResultListener resultListener = this.mResultListener;
        if (resultListener != null) {
            resultListener.onUpdateVolume(i);
        }
    }

    public void setAudioSource(int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setAudioSource: ");
        stringBuilder.append(i);
        LocalLog.w(TAG, stringBuilder.toString());
        this.mAudioSource = i;
    }

    public void setAudioType(AudioTypeEnum audioTypeEnum) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setAudioType: ");
        stringBuilder.append(audioTypeEnum.getValue());
        LocalLog.w(TAG, stringBuilder.toString());
        this.mAudioType = audioTypeEnum;
    }

    public void setAudioTypeForEva(AudioTypeForEvaEnum audioTypeForEvaEnum) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setAudioTypeForEva: ");
        stringBuilder.append(audioTypeForEvaEnum.getValue());
        LocalLog.w(TAG, stringBuilder.toString());
        this.mAudioTypeForEva = audioTypeForEvaEnum;
    }

    public void setAuthenServer(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setAuthenServer: ");
        stringBuilder.append(str);
        LocalLog.w(TAG, stringBuilder.toString());
        this.authenServer = str;
    }

    public void setBackVadTime(long j) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setBackVadTime: ");
        stringBuilder.append(j);
        LocalLog.w(TAG, stringBuilder.toString());
        this.mBackVadTime = j;
    }

    public void setChannel(int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setChannel: ");
        stringBuilder.append(i);
        LocalLog.w(TAG, stringBuilder.toString());
        this.mChannel = i;
    }

    public void setCompress(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setCompress: ");
        stringBuilder.append(str);
        LocalLog.w(TAG, stringBuilder.toString());
        this.mCompress = str;
    }

    public void setConnectTimeout(long j) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setConnectTimeout: ");
        stringBuilder.append(j);
        LocalLog.w(TAG, stringBuilder.toString());
        if (j < 5) {
            j = 5;
        }
        this.mDefaultConnectTimeout = j;
    }

    public void setEnableAsync(int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setEnableAsync: ");
        stringBuilder.append(i);
        LocalLog.w(TAG, stringBuilder.toString());
        this.enableAsync = i;
    }

    public void setEnableContonative(int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setEnableContonative: ");
        stringBuilder.append(i);
        LocalLog.w(TAG, stringBuilder.toString());
        this.enableContonative = i;
    }

    public void setEnableRetry(int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setEnableRetry: ");
        stringBuilder.append(i);
        LocalLog.w(TAG, stringBuilder.toString());
        this.enableRetry = i;
    }

    public void setEnableWS(boolean z) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setEnableWS: ");
        stringBuilder.append(z);
        LocalLog.w(TAG, stringBuilder.toString());
        this.mIsEnableWS = z;
    }

    public void setFrontVadTime(long j) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setFrontVadTime: ");
        stringBuilder.append(j);
        LocalLog.w(TAG, stringBuilder.toString());
        this.mFrontVadTime = j;
    }

    public void setInitEngineByNetError(boolean z) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setInitEngineByNetError: ");
        stringBuilder.append(z);
        LocalLog.w(TAG, stringBuilder.toString());
        this.mIsInitEngineByNetError = z;
    }

    public void setIsControlDevice(boolean z) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setIsControlDevice: ");
        stringBuilder.append(z);
        LocalLog.w(TAG, stringBuilder.toString());
        this.mIsControlDevice = z;
    }

    public void setLocalEvaluationBlankSleepTime(long j) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setLocalEvaluationBlankSleepTime: ");
        stringBuilder.append(j);
        LocalLog.w(TAG, stringBuilder.toString());
        if (j <= 0) {
            j = 0;
        }
        this.mLocalEvalBlankSleepTime = j;
    }

    public void setLogEnable(long j) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setLogEnable: ");
        stringBuilder.append(j);
        LocalLog.w(TAG, stringBuilder.toString());
        this.mLogEnable = j;
    }

    public void setLogLevel(long j) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setLogLevel: ");
        stringBuilder.append(j);
        LocalLog.w(TAG, stringBuilder.toString());
        this.mLogLevel = j;
    }

    public void setNativeZip(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setNativeZip: ");
        stringBuilder.append(str);
        LocalLog.w(TAG, stringBuilder.toString());
        this.mZipResourceName = str;
    }

    public void setNewCfg(JSONObject jSONObject) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setNewCfg: ");
        stringBuilder.append(jSONObject);
        LocalLog.w(TAG, stringBuilder.toString());
        this.mNewCfg = jSONObject;
    }

    public void setOffLineSource(OffLineSourceEnum offLineSourceEnum) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setShareType: ");
        stringBuilder.append(offLineSourceEnum.getValue());
        LocalLog.w(TAG, stringBuilder.toString());
        this.mOffLineEnum = offLineSourceEnum;
    }

    public void setOpenCheckResource(boolean z) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setOpenCheckResource: ");
        stringBuilder.append(z);
        LocalLog.w(TAG, stringBuilder.toString());
        this.mNeedCheckResource = z;
    }

    public void setOpenEvalStability(boolean z) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setOpenEvalStability: ");
        stringBuilder.append(z);
        LocalLog.w(TAG, stringBuilder.toString());
        this.mEvalStability = z;
    }

    public void setRecordInterval(long j) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setRecordInterval: ");
        stringBuilder.append(j);
        LocalLog.w(TAG, stringBuilder.toString());
        this.mRecordInterval = j;
    }

    public void setSampleBytes(int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setSampleBytes: ");
        stringBuilder.append(i);
        LocalLog.w(TAG, stringBuilder.toString());
        this.mSampleBytes = i;
    }

    public void setSampleRate(long j) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setSampleRate: ");
        stringBuilder.append(j);
        LocalLog.w(TAG, stringBuilder.toString());
        this.mSampleRate = j;
    }

    public void setSaveAudio(int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setSaveAudio: ");
        stringBuilder.append(i);
        LocalLog.w(TAG, stringBuilder.toString());
        this.mSaveAudio = i;
    }

    public void setServerAPI(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setServerAPI: ");
        stringBuilder.append(str);
        LocalLog.w(TAG, stringBuilder.toString());
        this.mServerAPI = str;
    }

    public void setServerTimeout(long j) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setServerTimeout: ");
        stringBuilder.append(j);
        LocalLog.w(TAG, stringBuilder.toString());
        this.mDefaultServerTimeout = j;
    }

    public void setServerType(CoreProvideTypeEnum coreProvideTypeEnum) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setServerType: ");
        stringBuilder.append(coreProvideTypeEnum.getValue());
        LocalLog.w(TAG, stringBuilder.toString());
        this.mCoreProvideTypeEnum = coreProvideTypeEnum;
    }

    public void setStartCfg(JSONObject jSONObject) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setStartCfg: ");
        stringBuilder.append(jSONObject);
        LocalLog.w(TAG, stringBuilder.toString());
        this.mStartCfg = jSONObject;
    }

    public void setTestServerAPI(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setTestServerAPI: ");
        stringBuilder.append(str);
        LocalLog.w(TAG, stringBuilder.toString());
        this.mTestServerAPI = str;
    }

    public void setUserNativeUnZipPath(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setUserNativeUnZipPath: ");
        stringBuilder.append(str);
        LocalLog.w(TAG, stringBuilder.toString());
        this.mUserNativeUnZipPath = str;
    }

    public void setUserNativeZipPath(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setUserNativeZipPath: ");
        stringBuilder.append(str);
        LocalLog.w(TAG, stringBuilder.toString());
        this.mUserNativeZipPath = str;
    }

    public void setVadEnable(int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setVadEnable: ");
        stringBuilder.append(i);
        LocalLog.w(TAG, stringBuilder.toString());
        this.mVadEnable = i;
    }

    public void setWavPath(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setWavPath: ");
        stringBuilder.append(str);
        LocalLog.w(TAG, stringBuilder.toString());
        this.mAudioPath = str;
    }

    public void stop() {
        LocalLog.w(TAG, "stop");
        XSAudioRecorder.getInstance().stop();
    }

    public void stopPlayBack() {
        LocalLog.w(TAG, "stopPlayBack");
        this.mStreamAudioPlayer.stopPlay();
    }

    public void switchLog(boolean z, boolean z2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("switchLog, androidLogOn: ");
        stringBuilder.append(z);
        stringBuilder.append(", localLogOn: ");
        stringBuilder.append(z2);
        LocalLog.w(TAG, stringBuilder.toString());
        LocalLog.switchLog(z, z2);
    }

    private int getAudioType() {
        int i = AnonymousClass10.$SwitchMap$com$constraint$AudioTypeEnum[this.mAudioType.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 2;
        } else {
            return 1;
        }
    }

    private byte[] getMuteByte() {
        return MuteUtils.getMuteByte(this.mSampleRate, this.mSampleBytes, this.mChannel);
    }

    private String getRequestIdByCloud(byte[] bArr) {
        return bArr == null ? "empty" : new String(bArr).trim();
    }

    public static String getWavDefaultPath(Context context) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(AiUtil.getFilesDir(context.getApplicationContext()).getPath());
        stringBuilder.append("/record/");
        return stringBuilder.toString();
    }

    private boolean isTestAccount() {
        return this.mAppKey.startsWith("t");
    }

    private void log(String str) {
        LocalLog.e(TAG, str);
    }

    private void log_thread(String str, long j) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("线程ID：");
        stringBuilder.append(j);
        LocalLog.e(str, stringBuilder.toString());
    }

    public static void uploadLog(Context context, String str, String str2, UploadLogListener uploadLogListener) {
        UploadLogUtil.getInstance().uploadLog(context, str, str2, uploadLogListener);
    }

    protected void buildEndResult(int i, String str) {
        buildEndResult(i, str, getRequestIdByCloud(null));
    }

    @Deprecated
    public void createEngine() {
        createCondition("deprecatedCreateEngine");
    }

    public void createEngine(String str) {
        createCondition(str);
    }

    public void disableVolume() {
        this.mVolume = 0;
    }

    public void enableVolume() {
        this.mVolume = 1;
    }

    public String getWavPath() {
        return this.mLastRecordPath;
    }

    public void setAudioCreateCallback(AudioCreateCallback audioCreateCallback) {
        this.mAudioCreate = audioCreateCallback;
    }

    public void setAudioErrorCallback(AudioErrorCallback audioErrorCallback) {
        this.mAudioErrorCallback = audioErrorCallback;
    }

    public void setEvalReturnRequestIdCallback(EvalReturnRequestIdCallback evalReturnRequestIdCallback) {
        this.mEvalReturnRequestId = evalReturnRequestIdCallback;
    }

    @Deprecated
    public void setEvalReturnTokenIdCallback(EvalReturnTokenIdCallback evalReturnTokenIdCallback) {
        this.mEvalReturnTokenId = evalReturnTokenIdCallback;
    }

    public void setHttpsDNSRequest() {
        this.isHttpsDNSRequest = true;
    }

    public void setListener(ResultListener resultListener) {
        this.mResultListener = resultListener;
    }

    public void setOnCompressAudioStreamback(OnCompressAudioStreamCallback onCompressAudioStreamCallback) {
        this.onCompressAudioStreamCallback = onCompressAudioStreamCallback;
    }

    public void setSEIpCallback(SEIpCallback sEIpCallback) {
        this.mSEIpCallback = sEIpCallback;
    }

    public void setWarrantIdNeedUpdateCallback(WarrantIdNeedUpdateCallback warrantIdNeedUpdateCallback) {
        this.mWarrantIdNeedUpdateCallback = warrantIdNeedUpdateCallback;
    }

    public void ssoundFeedWithCustomAudio(byte[] bArr, int i) {
        playR(bArr, i);
    }

    public String getVersionName() {
        return "2.2.1";
    }

    protected abstract void ssoundCallBack(String str, String str2);
}