package com.xs.impl;

import com.constraint.ResultBody;
import org.json.JSONObject;

public interface ResultListener {
    void onBackVadTimeOut();

    void onBegin();

    void onEnd(ResultBody resultBody);

    void onFrontVadTimeOut();

    void onPlayCompeleted();

    void onReady();

    void onRecordLengthOut();

    void onRecordStop();

    void onRecordingBuffer(byte[] bArr, int i);

    void onResult(JSONObject jSONObject);

    void onUpdateVolume(int i);
}