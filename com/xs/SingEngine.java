package com.xs;

import android.content.Context;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.constraint.CoreProvideTypeEnum;
import com.tt.SSound;
import com.xs.utils.LocalLog;
import org.json.JSONException;
import org.json.JSONObject;

public class SingEngine extends BaseSingEngine {
    protected void ssoundCallBack(String str, String str2) {
        StringBuilder stringBuilder;
        String str3 = "eof";
        String str4 = "MainActivity_Log";
        String str5 = "vad_status";
        long currentTimeMillis = System.currentTimeMillis();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("standard ssoundCallBack: start ");
        stringBuilder2.append(str2);
        stringBuilder2.append("  thread:");
        stringBuilder2.append(Thread.currentThread().getId());
        String str6 = "BaseSingEngine";
        LocalLog.w(str6, stringBuilder2.toString());
        StringBuilder stringBuilder3;
        try {
            JSONObject uniqueKeyTreeMap = new UniqueKeyTreeMap(str2);
            if (uniqueKeyTreeMap.has("errId")) {
                updateWssUrl(str2);
                if (this.mIsRecording) {
                    stop();
                }
                buildEndResult(str, str2);
            } else {
                String str7 = "sound_intensity";
                if (!uniqueKeyTreeMap.has(str5)) {
                    if (!uniqueKeyTreeMap.has(str7)) {
                        String str8 = "success";
                        if (!uniqueKeyTreeMap.has(str3)) {
                            notifyResult(uniqueKeyTreeMap);
                            buildEndResult(0, str8, str);
                            ssound_log(uniqueKeyTreeMap);
                        } else if (uniqueKeyTreeMap.optInt(str3) == 1) {
                            notifyResult(uniqueKeyTreeMap);
                            buildEndResult(0, str8, str);
                            ssound_log(uniqueKeyTreeMap);
                        } else {
                            notifyRealTimeEval(uniqueKeyTreeMap);
                        }
                    }
                }
                int optInt = uniqueKeyTreeMap.optInt(str5);
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append(optInt);
                stringBuilder3.append("");
                LocalLog.e(str5, stringBuilder3.toString());
                notifyUpdateVolume(uniqueKeyTreeMap.optInt(str7));
                if (optInt == 2 && this.mIsRecording) {
                    stop();
                    notifyBackVadTimeOut();
                }
                if (optInt == 3 && this.mIsRecording) {
                    notifyFrontVadTimeOut();
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("vad_status: ");
                stringBuilder.append(uniqueKeyTreeMap.optInt(str5));
                LocalLog.w(str4, stringBuilder.toString());
            }
        } catch (JSONException e) {
            buildEndResult(70001, "server result string error");
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append("result: ");
            stringBuilder3.append(str2);
            LocalLog.w(str4, stringBuilder3.toString());
            long j = this.mEngineState;
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("Error resault can't covert to json: ");
            stringBuilder4.append(str2);
            SSound.ssound_log(j, stringBuilder4.toString());
            e.printStackTrace();
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("standard ssoundCallBack: end   thread:");
        stringBuilder.append(Thread.currentThread().getId());
        stringBuilder.append("  time:  ");
        stringBuilder.append(System.currentTimeMillis() - currentTimeMillis);
        LocalLog.w(str6, stringBuilder.toString());
    }

    private void ssound_log(JSONObject jSONObject) {
        String str = this.mResultTag;
        if (str != null && str.equals(CoreProvideTypeEnum.NATIVE.getValue())) {
            SSound.ssound_log(this.mEngineState, jSONObject.toString());
        }
    }

    private SingEngine(Context context) {
        super(context);
    }

    public static SingEngine newInstance(Context context) {
        return new SingEngine(context);
    }
}