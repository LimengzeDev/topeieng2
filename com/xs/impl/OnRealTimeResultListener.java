package com.xs.impl;

import org.json.JSONObject;

public interface OnRealTimeResultListener extends ResultListener {
    void onRealTimeEval(JSONObject jSONObject);
}