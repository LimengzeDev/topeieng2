package com.qihoo360.mobilesafe.loader.a;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.qihoo360.replugin.helper.LogRelease;

public class DummyActivity extends Activity {
    protected void onCreate(Bundle bundle) {
        LogRelease.d("ws001", "d a o c f m");
        super.onCreate(null);
        setIntent(new Intent());
        try {
            finish();
        } catch (Exception unused) {
        }
    }
}